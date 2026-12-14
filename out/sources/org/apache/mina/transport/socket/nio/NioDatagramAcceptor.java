package org.apache.mina.transport.socket.nio;

import java.io.IOException;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.nio.channels.ClosedSelectorException;
import java.nio.channels.DatagramChannel;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.Semaphore;
import org.apache.mina.core.RuntimeIoException;
import org.apache.mina.core.buffer.IoBuffer;
import org.apache.mina.core.service.AbstractIoAcceptor;
import org.apache.mina.core.service.AbstractIoService;
import org.apache.mina.core.service.IoProcessor;
import org.apache.mina.core.service.TransportMetadata;
import org.apache.mina.core.session.AbstractIoSession;
import org.apache.mina.core.session.ExpiringSessionRecycler;
import org.apache.mina.core.session.IoSession;
import org.apache.mina.core.session.IoSessionConfig;
import org.apache.mina.core.session.IoSessionRecycler;
import org.apache.mina.core.write.WriteRequest;
import org.apache.mina.core.write.WriteRequestQueue;
import org.apache.mina.transport.socket.DatagramAcceptor;
import org.apache.mina.transport.socket.DatagramSessionConfig;
import org.apache.mina.transport.socket.DefaultDatagramSessionConfig;
import org.apache.mina.util.ExceptionMonitor;

/* JADX INFO: loaded from: classes8.dex */
public final class NioDatagramAcceptor extends AbstractIoAcceptor implements DatagramAcceptor, IoProcessor<NioSession> {
    private static final IoSessionRecycler DEFAULT_RECYCLER = new ExpiringSessionRecycler();
    private static final long SELECT_TIMEOUT = 1000;
    private Acceptor acceptor;
    private final Map<SocketAddress, DatagramChannel> boundHandles;
    private final Queue<AbstractIoAcceptor.AcceptorOperationFuture> cancelQueue;
    private final AbstractIoService.ServiceOperationFuture disposalFuture;
    private final Queue<NioSession> flushingSessions;
    private long lastIdleCheckTime;
    private final Semaphore lock;
    private final Queue<AbstractIoAcceptor.AcceptorOperationFuture> registerQueue;
    private volatile boolean selectable;
    private volatile Selector selector;
    private IoSessionRecycler sessionRecycler;

    private class Acceptor implements Runnable {
        private Acceptor() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NioDatagramAcceptor.this.lastIdleCheckTime = System.currentTimeMillis();
            NioDatagramAcceptor.this.lock.release();
            int iRegisterHandles = 0;
            while (NioDatagramAcceptor.this.selectable) {
                try {
                    int iSelect = NioDatagramAcceptor.this.select(1000L);
                    iRegisterHandles += NioDatagramAcceptor.this.registerHandles();
                    if (iRegisterHandles == 0) {
                        try {
                            NioDatagramAcceptor.this.lock.acquire();
                            if (NioDatagramAcceptor.this.registerQueue.isEmpty() && NioDatagramAcceptor.this.cancelQueue.isEmpty()) {
                                NioDatagramAcceptor.this.acceptor = null;
                                NioDatagramAcceptor.this.lock.release();
                                break;
                            }
                            NioDatagramAcceptor.this.lock.release();
                        } catch (Throwable th) {
                            NioDatagramAcceptor.this.lock.release();
                            throw th;
                        }
                    }
                    if (iSelect > 0) {
                        NioDatagramAcceptor nioDatagramAcceptor = NioDatagramAcceptor.this;
                        nioDatagramAcceptor.processReadySessions(nioDatagramAcceptor.selectedHandles());
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    NioDatagramAcceptor.this.flushSessions(jCurrentTimeMillis);
                    iRegisterHandles -= NioDatagramAcceptor.this.unregisterHandles();
                    NioDatagramAcceptor.this.notifyIdleSessions(jCurrentTimeMillis);
                } catch (ClosedSelectorException e7) {
                    ExceptionMonitor.getInstance().exceptionCaught(e7);
                } catch (Exception e8) {
                    ExceptionMonitor.getInstance().exceptionCaught(e8);
                    try {
                        Thread.sleep(1000L);
                    } catch (InterruptedException unused) {
                    }
                }
            }
            if (NioDatagramAcceptor.this.selectable && NioDatagramAcceptor.this.isDisposing()) {
                NioDatagramAcceptor.this.selectable = false;
                try {
                    try {
                        NioDatagramAcceptor.this.destroy();
                    } catch (Exception e9) {
                        ExceptionMonitor.getInstance().exceptionCaught(e9);
                    }
                } finally {
                    NioDatagramAcceptor.this.disposalFuture.setValue(Boolean.TRUE);
                }
            }
        }
    }

    public NioDatagramAcceptor() {
        this(new DefaultDatagramSessionConfig(), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void flushSessions(long j7) {
        while (true) {
            NioSession nioSessionPoll = this.flushingSessions.poll();
            if (nioSessionPoll == null) {
                return;
            }
            nioSessionPoll.unscheduledForFlush();
            try {
                if (flush(nioSessionPoll, j7) && !nioSessionPoll.getWriteRequestQueue().isEmpty(nioSessionPoll) && !nioSessionPoll.isScheduledForFlush()) {
                    scheduleFlush(nioSessionPoll);
                }
            } catch (Exception e7) {
                nioSessionPoll.getFilterChain().fireExceptionCaught(e7);
            }
        }
    }

    private IoSession newSessionWithoutLock(SocketAddress socketAddress, SocketAddress socketAddress2) throws Exception {
        DatagramChannel datagramChannel = this.boundHandles.get(socketAddress2);
        if (datagramChannel == null) {
            throw new IllegalArgumentException("Unknown local address: " + socketAddress2);
        }
        synchronized (this.sessionRecycler) {
            try {
                IoSession ioSessionRecycle = this.sessionRecycler.recycle(socketAddress);
                if (ioSessionRecycle != null) {
                    return ioSessionRecycle;
                }
                NioSession nioSessionNewSession = newSession(this, datagramChannel, socketAddress);
                getSessionRecycler().put(nioSessionNewSession);
                initSession(nioSessionNewSession, null, null);
                try {
                    getFilterChainBuilder().buildFilterChain(nioSessionNewSession.getFilterChain());
                    getListeners().fireSessionCreated(nioSessionNewSession);
                } catch (Exception e7) {
                    ExceptionMonitor.getInstance().exceptionCaught(e7);
                }
                return nioSessionNewSession;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyIdleSessions(long j7) {
        if (j7 - this.lastIdleCheckTime >= 1000) {
            this.lastIdleCheckTime = j7;
            AbstractIoSession.notifyIdleness(getListeners().getManagedSessions().values().iterator(), j7);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processReadySessions(Set<SelectionKey> set) {
        Iterator<SelectionKey> it = set.iterator();
        while (it.hasNext()) {
            SelectionKey next = it.next();
            DatagramChannel datagramChannel = (DatagramChannel) next.channel();
            it.remove();
            try {
                if (next.isValid() && next.isReadable()) {
                    readHandle(datagramChannel);
                }
                if (next.isValid() && next.isWritable()) {
                    Iterator<IoSession> it2 = getManagedSessions().values().iterator();
                    while (it2.hasNext()) {
                        scheduleFlush((NioSession) it2.next());
                    }
                }
            } catch (Exception e7) {
                ExceptionMonitor.getInstance().exceptionCaught(e7);
            }
        }
    }

    private void readHandle(DatagramChannel datagramChannel) throws Exception {
        IoBuffer ioBufferAllocate = IoBuffer.allocate(getSessionConfig().getReadBufferSize());
        SocketAddress socketAddressReceive = receive(datagramChannel, ioBufferAllocate);
        if (socketAddressReceive != null) {
            IoSession ioSessionNewSessionWithoutLock = newSessionWithoutLock(socketAddressReceive, localAddress(datagramChannel));
            ioBufferAllocate.flip();
            ioSessionNewSessionWithoutLock.getFilterChain().fireMessageReceived(ioBufferAllocate);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int registerHandles() {
        while (true) {
            AbstractIoAcceptor.AcceptorOperationFuture acceptorOperationFuturePoll = this.registerQueue.poll();
            if (acceptorOperationFuturePoll == null) {
                return 0;
            }
            HashMap map = new HashMap();
            try {
                Iterator<SocketAddress> it = acceptorOperationFuturePoll.getLocalAddresses().iterator();
                while (it.hasNext()) {
                    DatagramChannel datagramChannelOpen = open(it.next());
                    map.put(localAddress(datagramChannelOpen), datagramChannelOpen);
                }
                this.boundHandles.putAll(map);
                getListeners().fireServiceActivated();
                acceptorOperationFuturePoll.setDone();
                int size = map.size();
                if (acceptorOperationFuturePoll.getException() != null) {
                    Iterator it2 = map.values().iterator();
                    while (it2.hasNext()) {
                        try {
                            close((DatagramChannel) it2.next());
                        } catch (Exception e7) {
                            ExceptionMonitor.getInstance().exceptionCaught(e7);
                        }
                    }
                    wakeup();
                }
                return size;
            } catch (Exception e8) {
                try {
                    acceptorOperationFuturePoll.setException(e8);
                    if (acceptorOperationFuturePoll.getException() != null) {
                        Iterator it3 = map.values().iterator();
                        while (it3.hasNext()) {
                            try {
                                close((DatagramChannel) it3.next());
                            } catch (Exception e9) {
                                ExceptionMonitor.getInstance().exceptionCaught(e9);
                            }
                        }
                        wakeup();
                    }
                } catch (Throwable th) {
                    if (acceptorOperationFuturePoll.getException() != null) {
                        Iterator it4 = map.values().iterator();
                        while (it4.hasNext()) {
                            try {
                                close((DatagramChannel) it4.next());
                            } catch (Exception e10) {
                                ExceptionMonitor.getInstance().exceptionCaught(e10);
                            }
                        }
                        wakeup();
                    }
                    throw th;
                }
            }
        }
    }

    private boolean scheduleFlush(NioSession nioSession) {
        if (!nioSession.setScheduledForFlush(true)) {
            return false;
        }
        this.flushingSessions.add(nioSession);
        return true;
    }

    private void startupAcceptor() throws InterruptedException {
        if (!this.selectable) {
            this.registerQueue.clear();
            this.cancelQueue.clear();
            this.flushingSessions.clear();
        }
        this.lock.acquire();
        if (this.acceptor != null) {
            this.lock.release();
            return;
        }
        Acceptor acceptor = new Acceptor();
        this.acceptor = acceptor;
        executeWorker(acceptor);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int unregisterHandles() {
        int i7 = 0;
        while (true) {
            AbstractIoAcceptor.AcceptorOperationFuture acceptorOperationFuturePoll = this.cancelQueue.poll();
            if (acceptorOperationFuturePoll == null) {
                return i7;
            }
            Iterator<SocketAddress> it = acceptorOperationFuturePoll.getLocalAddresses().iterator();
            while (it.hasNext()) {
                DatagramChannel datagramChannelRemove = this.boundHandles.remove(it.next());
                if (datagramChannelRemove != null) {
                    try {
                        close(datagramChannelRemove);
                        wakeup();
                    } catch (Exception e7) {
                        ExceptionMonitor.getInstance().exceptionCaught(e7);
                    }
                    i7++;
                }
            }
            acceptorOperationFuturePoll.setDone();
        }
    }

    @Override // org.apache.mina.core.service.IoProcessor
    public void add(NioSession nioSession) {
    }

    @Override // org.apache.mina.core.service.AbstractIoAcceptor
    protected final Set<SocketAddress> bindInternal(List<? extends SocketAddress> list) throws Exception {
        AbstractIoAcceptor.AcceptorOperationFuture acceptorOperationFuture = new AbstractIoAcceptor.AcceptorOperationFuture(list);
        this.registerQueue.add(acceptorOperationFuture);
        startupAcceptor();
        try {
            this.lock.acquire();
            Thread.sleep(10L);
            wakeup();
            this.lock.release();
            acceptorOperationFuture.awaitUninterruptibly();
            if (acceptorOperationFuture.getException() != null) {
                throw acceptorOperationFuture.getException();
            }
            HashSet hashSet = new HashSet();
            Iterator<DatagramChannel> it = this.boundHandles.values().iterator();
            while (it.hasNext()) {
                hashSet.add(localAddress(it.next()));
            }
            return hashSet;
        } catch (Throwable th) {
            this.lock.release();
            throw th;
        }
    }

    protected void close(DatagramChannel datagramChannel) throws Exception {
        SelectionKey selectionKeyKeyFor = datagramChannel.keyFor(this.selector);
        if (selectionKeyKeyFor != null) {
            selectionKeyKeyFor.cancel();
        }
        datagramChannel.disconnect();
        datagramChannel.close();
    }

    protected void destroy() throws Exception {
        if (this.selector != null) {
            this.selector.close();
        }
    }

    @Override // org.apache.mina.core.service.AbstractIoService
    protected void dispose0() throws Exception {
        unbind();
        startupAcceptor();
        wakeup();
    }

    @Override // org.apache.mina.transport.socket.DatagramAcceptor
    public final IoSessionRecycler getSessionRecycler() {
        return this.sessionRecycler;
    }

    @Override // org.apache.mina.core.service.IoService
    public TransportMetadata getTransportMetadata() {
        return NioDatagramSession.METADATA;
    }

    protected void init() throws Exception {
        this.selector = Selector.open();
    }

    protected boolean isReadable(DatagramChannel datagramChannel) {
        SelectionKey selectionKeyKeyFor = datagramChannel.keyFor(this.selector);
        if (selectionKeyKeyFor == null || !selectionKeyKeyFor.isValid()) {
            return false;
        }
        return selectionKeyKeyFor.isReadable();
    }

    protected boolean isWritable(DatagramChannel datagramChannel) {
        SelectionKey selectionKeyKeyFor = datagramChannel.keyFor(this.selector);
        if (selectionKeyKeyFor == null || !selectionKeyKeyFor.isValid()) {
            return false;
        }
        return selectionKeyKeyFor.isWritable();
    }

    protected SocketAddress localAddress(DatagramChannel datagramChannel) throws Exception {
        InetSocketAddress inetSocketAddress = (InetSocketAddress) datagramChannel.socket().getLocalSocketAddress();
        InetAddress address = inetSocketAddress.getAddress();
        if (address instanceof Inet6Address) {
            Inet6Address inet6Address = (Inet6Address) address;
            if (inet6Address.isIPv4CompatibleAddress()) {
                byte[] bArr = new byte[4];
                System.arraycopy(inet6Address.getAddress(), 12, bArr, 0, 4);
                return new InetSocketAddress(InetAddress.getByAddress(bArr), inetSocketAddress.getPort());
            }
        }
        return inetSocketAddress;
    }

    protected NioSession newSession(IoProcessor<NioSession> ioProcessor, DatagramChannel datagramChannel, SocketAddress socketAddress) {
        SelectionKey selectionKeyKeyFor = datagramChannel.keyFor(this.selector);
        if (selectionKeyKeyFor == null || !selectionKeyKeyFor.isValid()) {
            return null;
        }
        NioDatagramSession nioDatagramSession = new NioDatagramSession(this, datagramChannel, ioProcessor, socketAddress);
        nioDatagramSession.setSelectionKey(selectionKeyKeyFor);
        return nioDatagramSession;
    }

    protected DatagramChannel open(SocketAddress socketAddress) throws Exception {
        DatagramChannel datagramChannelOpen = DatagramChannel.open();
        try {
            new NioDatagramSessionConfig(datagramChannelOpen).setAll(getSessionConfig());
            datagramChannelOpen.configureBlocking(false);
            try {
                datagramChannelOpen.socket().bind(socketAddress);
                datagramChannelOpen.register(this.selector, 1);
                return datagramChannelOpen;
            } catch (IOException e7) {
                IOException iOException = new IOException("Error while binding on " + socketAddress + "\noriginal message : " + e7.getMessage());
                iOException.initCause(e7.getCause());
                datagramChannelOpen.close();
                throw iOException;
            }
        } catch (Throwable th) {
            close(datagramChannelOpen);
            throw th;
        }
    }

    protected SocketAddress receive(DatagramChannel datagramChannel, IoBuffer ioBuffer) throws Exception {
        return datagramChannel.receive(ioBuffer.buf());
    }

    protected int select() throws Exception {
        return this.selector.select();
    }

    protected Set<SelectionKey> selectedHandles() {
        return this.selector.selectedKeys();
    }

    protected int send(NioSession nioSession, IoBuffer ioBuffer, SocketAddress socketAddress) throws Exception {
        return ((DatagramChannel) nioSession.getChannel()).send(ioBuffer.buf(), socketAddress);
    }

    @Override // org.apache.mina.transport.socket.DatagramAcceptor
    public void setDefaultLocalAddress(InetSocketAddress inetSocketAddress) {
        setDefaultLocalAddress((SocketAddress) inetSocketAddress);
    }

    protected void setInterestedInWrite(NioSession nioSession, boolean z6) throws Exception {
        SelectionKey selectionKey = nioSession.getSelectionKey();
        if (selectionKey == null) {
            return;
        }
        int iInterestOps = selectionKey.interestOps();
        selectionKey.interestOps(z6 ? iInterestOps | 4 : iInterestOps & (-5));
    }

    @Override // org.apache.mina.transport.socket.DatagramAcceptor
    public final void setSessionRecycler(IoSessionRecycler ioSessionRecycler) {
        synchronized (this.bindLock) {
            try {
                if (isActive()) {
                    throw new IllegalStateException("sessionRecycler can't be set while the acceptor is bound.");
                }
                if (ioSessionRecycler == null) {
                    ioSessionRecycler = DEFAULT_RECYCLER;
                }
                this.sessionRecycler = ioSessionRecycler;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // org.apache.mina.core.service.AbstractIoAcceptor
    protected final void unbind0(List<? extends SocketAddress> list) throws Exception {
        AbstractIoAcceptor.AcceptorOperationFuture acceptorOperationFuture = new AbstractIoAcceptor.AcceptorOperationFuture(list);
        this.cancelQueue.add(acceptorOperationFuture);
        startupAcceptor();
        wakeup();
        acceptorOperationFuture.awaitUninterruptibly();
        if (acceptorOperationFuture.getException() != null) {
            throw acceptorOperationFuture.getException();
        }
    }

    protected void wakeup() {
        this.selector.wakeup();
    }

    public NioDatagramAcceptor(Executor executor) {
        this(new DefaultDatagramSessionConfig(), executor);
    }

    private boolean flush(NioSession nioSession, long j7) throws Exception {
        WriteRequestQueue writeRequestQueue = nioSession.getWriteRequestQueue();
        int maxReadBufferSize = nioSession.getConfig().getMaxReadBufferSize() + (nioSession.getConfig().getMaxReadBufferSize() >>> 1);
        int i7 = 0;
        while (true) {
            try {
                WriteRequest currentWriteRequest = nioSession.getCurrentWriteRequest();
                if (currentWriteRequest == null) {
                    currentWriteRequest = writeRequestQueue.poll(nioSession);
                    if (currentWriteRequest == null) {
                        setInterestedInWrite(nioSession, false);
                        nioSession.increaseWrittenBytes(i7, j7);
                        return true;
                    }
                    nioSession.setCurrentWriteRequest(currentWriteRequest);
                }
                IoBuffer ioBuffer = (IoBuffer) currentWriteRequest.getMessage();
                if (ioBuffer.remaining() != 0) {
                    SocketAddress destination = currentWriteRequest.getDestination();
                    if (destination == null) {
                        destination = nioSession.getRemoteAddress();
                    }
                    int iSend = send(nioSession, ioBuffer, destination);
                    if (iSend != 0 && i7 < maxReadBufferSize) {
                        setInterestedInWrite(nioSession, false);
                        nioSession.setCurrentWriteRequest(null);
                        i7 += iSend;
                        ioBuffer.reset();
                        nioSession.getFilterChain().fireMessageSent(currentWriteRequest);
                    }
                    setInterestedInWrite(nioSession, true);
                    nioSession.increaseWrittenBytes(i7, j7);
                    return false;
                }
                nioSession.setCurrentWriteRequest(null);
                ioBuffer.reset();
                nioSession.getFilterChain().fireMessageSent(currentWriteRequest);
            } catch (Throwable th) {
                nioSession.increaseWrittenBytes(i7, j7);
                throw th;
            }
        }
    }

    @Override // org.apache.mina.core.service.AbstractIoAcceptor, org.apache.mina.core.service.IoAcceptor
    public InetSocketAddress getDefaultLocalAddress() {
        return (InetSocketAddress) super.getDefaultLocalAddress();
    }

    @Override // org.apache.mina.core.service.AbstractIoAcceptor, org.apache.mina.core.service.IoAcceptor
    public InetSocketAddress getLocalAddress() {
        return (InetSocketAddress) super.getLocalAddress();
    }

    @Override // org.apache.mina.core.service.IoService
    public DatagramSessionConfig getSessionConfig() {
        return (DatagramSessionConfig) this.sessionConfig;
    }

    @Override // org.apache.mina.core.service.IoProcessor
    public void remove(NioSession nioSession) {
        getSessionRecycler().remove(nioSession);
        getListeners().fireSessionDestroyed(nioSession);
    }

    protected int select(long j7) throws Exception {
        return this.selector.select(j7);
    }

    @Override // org.apache.mina.core.service.IoProcessor
    public void updateTrafficControl(NioSession nioSession) {
        throw new UnsupportedOperationException();
    }

    @Override // org.apache.mina.core.service.IoProcessor
    public void write(NioSession nioSession, WriteRequest writeRequest) throws Throwable {
        long jCurrentTimeMillis = System.currentTimeMillis();
        nioSession.getWriteRequestQueue();
        int maxReadBufferSize = nioSession.getConfig().getMaxReadBufferSize() + (nioSession.getConfig().getMaxReadBufferSize() >>> 1);
        IoBuffer ioBuffer = (IoBuffer) writeRequest.getMessage();
        if (ioBuffer.remaining() == 0) {
            nioSession.setCurrentWriteRequest(null);
            ioBuffer.reset();
            nioSession.getFilterChain().fireMessageSent(writeRequest);
            return;
        }
        while (true) {
            int i7 = 0;
            try {
                try {
                    IoBuffer ioBuffer2 = (IoBuffer) writeRequest.getMessage();
                    if (ioBuffer2.remaining() == 0) {
                        nioSession.setCurrentWriteRequest(null);
                        ioBuffer2.reset();
                        nioSession.getFilterChain().fireMessageSent(writeRequest);
                    } else {
                        SocketAddress destination = writeRequest.getDestination();
                        if (destination == null) {
                            destination = nioSession.getRemoteAddress();
                        }
                        int iSend = send(nioSession, ioBuffer2, destination);
                        if (iSend != 0 && maxReadBufferSize > 0) {
                            setInterestedInWrite(nioSession, false);
                            nioSession.setCurrentWriteRequest(null);
                            try {
                                ioBuffer2.reset();
                                nioSession.getFilterChain().fireMessageSent(writeRequest);
                                nioSession.increaseWrittenBytes(iSend, jCurrentTimeMillis);
                                return;
                            } catch (Exception e7) {
                                e = e7;
                                i7 = iSend;
                                nioSession.getFilterChain().fireExceptionCaught(e);
                                nioSession.increaseWrittenBytes(i7, jCurrentTimeMillis);
                                return;
                            } catch (Throwable th) {
                                th = th;
                                i7 = iSend;
                                nioSession.increaseWrittenBytes(i7, jCurrentTimeMillis);
                                throw th;
                            }
                        }
                        setInterestedInWrite(nioSession, true);
                        nioSession.getWriteRequestQueue().offer(nioSession, writeRequest);
                        scheduleFlush(nioSession);
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception e8) {
                e = e8;
            }
        }
    }

    private NioDatagramAcceptor(IoSessionConfig ioSessionConfig, Executor executor) {
        super(ioSessionConfig, executor);
        this.lock = new Semaphore(1);
        this.registerQueue = new ConcurrentLinkedQueue();
        this.cancelQueue = new ConcurrentLinkedQueue();
        this.flushingSessions = new ConcurrentLinkedQueue();
        this.boundHandles = Collections.synchronizedMap(new HashMap());
        this.sessionRecycler = DEFAULT_RECYCLER;
        this.disposalFuture = new AbstractIoService.ServiceOperationFuture();
        try {
            try {
                init();
                this.selectable = true;
                if (this.selectable) {
                    return;
                }
                try {
                    destroy();
                } catch (Exception e7) {
                    ExceptionMonitor.getInstance().exceptionCaught(e7);
                }
            } catch (Throwable th) {
                if (!this.selectable) {
                    try {
                        destroy();
                    } catch (Exception e8) {
                        ExceptionMonitor.getInstance().exceptionCaught(e8);
                    }
                }
                throw th;
            }
        } catch (RuntimeException e9) {
            throw e9;
        } catch (Exception e10) {
            throw new RuntimeIoException("Failed to initialize.", e10);
        }
    }

    @Override // org.apache.mina.core.service.IoAcceptor
    public final IoSession newSession(SocketAddress socketAddress, SocketAddress socketAddress2) {
        IoSession ioSessionNewSessionWithoutLock;
        if (isDisposing()) {
            throw new IllegalStateException("The Acceptor is being disposed.");
        }
        if (socketAddress != null) {
            synchronized (this.bindLock) {
                try {
                    if (isActive()) {
                        try {
                            try {
                                ioSessionNewSessionWithoutLock = newSessionWithoutLock(socketAddress, socketAddress2);
                            } catch (Error e7) {
                                throw e7;
                            }
                        } catch (RuntimeException e8) {
                            throw e8;
                        } catch (Exception e9) {
                            throw new RuntimeIoException("Failed to create a session.", e9);
                        }
                    } else {
                        throw new IllegalStateException("Can't create a session from a unbound service.");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return ioSessionNewSessionWithoutLock;
        }
        throw new IllegalArgumentException("remoteAddress");
    }

    @Override // org.apache.mina.core.service.IoProcessor
    public void flush(NioSession nioSession) {
        if (scheduleFlush(nioSession)) {
            wakeup();
        }
    }
}

package org.apache.mina.core.polling;

import androidx.lifecycle.e;
import i6.a;
import i6.b;
import java.io.IOException;
import java.net.PortUnreachableException;
import java.nio.channels.ClosedSelectorException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.apache.mina.core.buffer.IoBuffer;
import org.apache.mina.core.file.FileRegion;
import org.apache.mina.core.future.DefaultIoFuture;
import org.apache.mina.core.service.AbstractIoService;
import org.apache.mina.core.service.IoProcessor;
import org.apache.mina.core.session.AbstractIoSession;
import org.apache.mina.core.session.IoSessionConfig;
import org.apache.mina.core.session.SessionState;
import org.apache.mina.core.write.WriteRequest;
import org.apache.mina.core.write.WriteRequestQueue;
import org.apache.mina.core.write.WriteToClosedSessionException;
import org.apache.mina.transport.socket.AbstractDatagramSessionConfig;
import org.apache.mina.util.ExceptionMonitor;
import org.apache.mina.util.NamePreservingRunnable;

/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractPollingIoProcessor<S extends AbstractIoSession> implements IoProcessor<S> {
    private static final long SELECT_TIMEOUT = 1000;
    private volatile boolean disposed;
    private volatile boolean disposing;
    private final Executor executor;
    private long lastIdleCheckTime;
    private final String threadName;
    private static final a LOG = b.i(IoProcessor.class);
    private static final ConcurrentHashMap<Class<?>, AtomicInteger> threadIds = new ConcurrentHashMap<>();
    private final Queue<S> newSessions = new ConcurrentLinkedQueue();
    private final Queue<S> removingSessions = new ConcurrentLinkedQueue();
    private final Queue<S> flushingSessions = new ConcurrentLinkedQueue();
    private final Queue<S> trafficControllingSessions = new ConcurrentLinkedQueue();
    private final AtomicReference<AbstractPollingIoProcessor<S>.Processor> processorRef = new AtomicReference<>();
    private final Object disposalLock = new Object();
    private final DefaultIoFuture disposalFuture = new DefaultIoFuture(null);
    protected AtomicBoolean wakeupCalled = new AtomicBoolean(false);

    /* JADX INFO: renamed from: org.apache.mina.core.polling.AbstractPollingIoProcessor$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$apache$mina$core$session$SessionState;

        static {
            int[] iArr = new int[SessionState.values().length];
            $SwitchMap$org$apache$mina$core$session$SessionState = iArr;
            try {
                iArr[SessionState.OPENED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$apache$mina$core$session$SessionState[SessionState.CLOSING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$org$apache$mina$core$session$SessionState[SessionState.OPENING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private class Processor implements Runnable {
        static final /* synthetic */ boolean $assertionsDisabled = false;

        private Processor() {
        }

        /* JADX WARN: Code duplicated, block: B:30:0x00b5 A[Catch: Exception -> 0x0043, ClosedSelectorException -> 0x0046, TryCatch #6 {ClosedSelectorException -> 0x0046, Exception -> 0x0043, blocks: (B:4:0x0010, B:9:0x0031, B:11:0x0039, B:20:0x006c, B:22:0x007a, B:23:0x007f, B:25:0x0096, B:27:0x00ac, B:30:0x00b5, B:33:0x00c2, B:35:0x00ca, B:36:0x00d1, B:38:0x00d7, B:40:0x00e3, B:42:0x00ee, B:17:0x004b, B:19:0x006a), top: B:76:0x0010 }] */
        /* JADX WARN: Code duplicated, block: B:79:0x00c1 A[SYNTHETIC] */
        @Override // java.lang.Runnable
        public void run() {
            AbstractPollingIoProcessor.this.lastIdleCheckTime = System.currentTimeMillis();
            int i7 = 10;
            int iRemoveSessions = 0;
            while (true) {
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    int iSelect = AbstractPollingIoProcessor.this.select(1000L);
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    if (AbstractPollingIoProcessor.this.wakeupCalled.getAndSet(false) || iSelect != 0 || jCurrentTimeMillis2 >= 100) {
                        i7 = 10;
                    } else if (AbstractPollingIoProcessor.this.isBrokenConnection()) {
                        AbstractPollingIoProcessor.LOG.w("Broken connection");
                    } else if (i7 == 0) {
                        AbstractPollingIoProcessor.LOG.w("Create a new selector. Selected is 0, delta = " + jCurrentTimeMillis2);
                        AbstractPollingIoProcessor.this.registerNewSelector();
                        i7 = 10;
                    } else {
                        i7--;
                    }
                    int iHandleNewSessions = iRemoveSessions + AbstractPollingIoProcessor.this.handleNewSessions();
                    AbstractPollingIoProcessor.this.updateTrafficMask();
                    if (iSelect > 0) {
                        AbstractPollingIoProcessor.this.process();
                    }
                    long jCurrentTimeMillis3 = System.currentTimeMillis();
                    AbstractPollingIoProcessor.this.flush(jCurrentTimeMillis3);
                    iRemoveSessions = iHandleNewSessions - AbstractPollingIoProcessor.this.removeSessions();
                    AbstractPollingIoProcessor.this.notifyIdleSessions(jCurrentTimeMillis3);
                    if (iRemoveSessions == 0) {
                        AbstractPollingIoProcessor.this.processorRef.set(null);
                        if (!AbstractPollingIoProcessor.this.newSessions.isEmpty()) {
                            if (!e.a(AbstractPollingIoProcessor.this.processorRef, null, this)) {
                                break;
                            }
                        } else if (!AbstractPollingIoProcessor.this.isSelectorEmpty()) {
                            if (!e.a(AbstractPollingIoProcessor.this.processorRef, null, this)) {
                                break;
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    if (AbstractPollingIoProcessor.this.isDisposing()) {
                        Iterator<S> itAllSessions = AbstractPollingIoProcessor.this.allSessions();
                        boolean z6 = false;
                        while (itAllSessions.hasNext()) {
                            S next = itAllSessions.next();
                            if (next.isActive()) {
                                AbstractPollingIoProcessor.this.scheduleRemove(next);
                                z6 = true;
                            }
                        }
                        if (z6) {
                            AbstractPollingIoProcessor.this.wakeup();
                        }
                    }
                } catch (ClosedSelectorException e7) {
                    ExceptionMonitor.getInstance().exceptionCaught(e7);
                } catch (Exception e8) {
                    ExceptionMonitor.getInstance().exceptionCaught(e8);
                    try {
                        Thread.sleep(1000L);
                    } catch (InterruptedException e9) {
                        ExceptionMonitor.getInstance().exceptionCaught(e9);
                    }
                }
            }
            try {
                try {
                    synchronized (AbstractPollingIoProcessor.this.disposalLock) {
                        try {
                            if (AbstractPollingIoProcessor.this.disposing) {
                                AbstractPollingIoProcessor.this.doDispose();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } catch (Exception e10) {
                    ExceptionMonitor.getInstance().exceptionCaught(e10);
                }
                AbstractPollingIoProcessor.this.disposalFuture.setValue(Boolean.TRUE);
            } catch (Throwable th2) {
                AbstractPollingIoProcessor.this.disposalFuture.setValue(Boolean.TRUE);
                throw th2;
            }
        }

        /* synthetic */ Processor(AbstractPollingIoProcessor abstractPollingIoProcessor, AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    protected AbstractPollingIoProcessor(Executor executor) {
        if (executor == null) {
            throw new IllegalArgumentException("executor");
        }
        this.threadName = nextThreadName();
        this.executor = executor;
    }

    private boolean addNow(S s6) {
        try {
            init(s6);
            s6.getService().getFilterChainBuilder().buildFilterChain(s6.getFilterChain());
            ((AbstractIoService) s6.getService()).getListeners().fireSessionCreated(s6);
            return true;
        } catch (Exception e7) {
            ExceptionMonitor.getInstance().exceptionCaught(e7);
            try {
                destroy(s6);
            } catch (Exception e8) {
                ExceptionMonitor.getInstance().exceptionCaught(e8);
            }
            return false;
        }
    }

    private void clearWriteRequestQueue(S s6) {
        WriteRequestQueue writeRequestQueue = s6.getWriteRequestQueue();
        ArrayList<WriteRequest> arrayList = new ArrayList();
        WriteRequest writeRequestPoll = writeRequestQueue.poll(s6);
        if (writeRequestPoll != null) {
            Object message = writeRequestPoll.getMessage();
            if (message instanceof IoBuffer) {
                IoBuffer ioBuffer = (IoBuffer) message;
                if (ioBuffer.hasRemaining()) {
                    ioBuffer.reset();
                    arrayList.add(writeRequestPoll);
                } else {
                    s6.getFilterChain().fireMessageSent(writeRequestPoll);
                }
            } else {
                arrayList.add(writeRequestPoll);
            }
            while (true) {
                WriteRequest writeRequestPoll2 = writeRequestQueue.poll(s6);
                if (writeRequestPoll2 == null) {
                    break;
                } else {
                    arrayList.add(writeRequestPoll2);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        WriteToClosedSessionException writeToClosedSessionException = new WriteToClosedSessionException(arrayList);
        for (WriteRequest writeRequest : arrayList) {
            s6.decreaseScheduledBytesAndMessages(writeRequest);
            writeRequest.getFuture().setException(writeToClosedSessionException);
        }
        s6.getFilterChain().fireExceptionCaught(writeToClosedSessionException);
    }

    private void fireMessageSent(S s6, WriteRequest writeRequest) {
        s6.setCurrentWriteRequest(null);
        s6.getFilterChain().fireMessageSent(writeRequest);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0052 A[Catch: Exception -> 0x0071, TryCatch #1 {Exception -> 0x0071, blocks: (B:17:0x004a, B:19:0x0052, B:21:0x0063, B:23:0x006c, B:36:0x009e, B:38:0x00a6, B:44:0x00b3, B:46:0x00b7, B:40:0x00ab, B:42:0x00ae, B:27:0x0075, B:29:0x007a, B:31:0x008a, B:33:0x0097, B:50:0x00c4, B:51:0x00e7), top: B:58:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0075 A[Catch: Exception -> 0x0071, TryCatch #1 {Exception -> 0x0071, blocks: (B:17:0x004a, B:19:0x0052, B:21:0x0063, B:23:0x006c, B:36:0x009e, B:38:0x00a6, B:44:0x00b3, B:46:0x00b7, B:40:0x00ab, B:42:0x00ae, B:27:0x0075, B:29:0x007a, B:31:0x008a, B:33:0x0097, B:50:0x00c4, B:51:0x00e7), top: B:58:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:29:0x007a A[Catch: Exception -> 0x0071, TryCatch #1 {Exception -> 0x0071, blocks: (B:17:0x004a, B:19:0x0052, B:21:0x0063, B:23:0x006c, B:36:0x009e, B:38:0x00a6, B:44:0x00b3, B:46:0x00b7, B:40:0x00ab, B:42:0x00ae, B:27:0x0075, B:29:0x007a, B:31:0x008a, B:33:0x0097, B:50:0x00c4, B:51:0x00e7), top: B:58:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:36:0x009e A[Catch: Exception -> 0x0071, TryCatch #1 {Exception -> 0x0071, blocks: (B:17:0x004a, B:19:0x0052, B:21:0x0063, B:23:0x006c, B:36:0x009e, B:38:0x00a6, B:44:0x00b3, B:46:0x00b7, B:40:0x00ab, B:42:0x00ae, B:27:0x0075, B:29:0x007a, B:31:0x008a, B:33:0x0097, B:50:0x00c4, B:51:0x00e7), top: B:58:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00ab A[Catch: Exception -> 0x0071, TryCatch #1 {Exception -> 0x0071, blocks: (B:17:0x004a, B:19:0x0052, B:21:0x0063, B:23:0x006c, B:36:0x009e, B:38:0x00a6, B:44:0x00b3, B:46:0x00b7, B:40:0x00ab, B:42:0x00ae, B:27:0x0075, B:29:0x007a, B:31:0x008a, B:33:0x0097, B:50:0x00c4, B:51:0x00e7), top: B:58:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00b7 A[Catch: Exception -> 0x0071, TryCatch #1 {Exception -> 0x0071, blocks: (B:17:0x004a, B:19:0x0052, B:21:0x0063, B:23:0x006c, B:36:0x009e, B:38:0x00a6, B:44:0x00b3, B:46:0x00b7, B:40:0x00ab, B:42:0x00ae, B:27:0x0075, B:29:0x007a, B:31:0x008a, B:33:0x0097, B:50:0x00c4, B:51:0x00e7), top: B:58:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:61:0x00c4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x00a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x00ae A[SYNTHETIC] */
    private boolean flushNow(S s6, long j7) {
        WriteRequest writeRequest;
        Object message;
        Object obj;
        int iWriteFile;
        if (!s6.isConnected()) {
            scheduleRemove(s6);
            return false;
        }
        boolean zHasFragmentation = s6.getTransportMetadata().hasFragmentation();
        WriteRequestQueue writeRequestQueue = s6.getWriteRequestQueue();
        int maxReadBufferSize = s6.getConfig().getMaxReadBufferSize() + (s6.getConfig().getMaxReadBufferSize() >>> 1);
        WriteRequest currentWriteRequest = null;
        try {
            setInterestedInWrite(s6, false);
            int i7 = 0;
            do {
                currentWriteRequest = s6.getCurrentWriteRequest();
                if (currentWriteRequest != null) {
                    writeRequest = currentWriteRequest;
                    try {
                        message = writeRequest.getMessage();
                        if (message instanceof IoBuffer) {
                            obj = message;
                            iWriteFile = writeBuffer(s6, writeRequest, zHasFragmentation, maxReadBufferSize - i7, j7);
                            if (iWriteFile > 0 && ((IoBuffer) obj).hasRemaining()) {
                                setInterestedInWrite(s6, true);
                                return false;
                            }
                        } else {
                            obj = message;
                            if (obj instanceof FileRegion) {
                                throw new IllegalStateException("Don't know how to handle message of type '" + obj.getClass().getName() + "'.  Are you missing a protocol encoder?");
                            }
                            iWriteFile = writeFile(s6, writeRequest, zHasFragmentation, maxReadBufferSize - i7, j7);
                            if (iWriteFile > 0 && ((FileRegion) obj).getRemainingBytes() > 0) {
                                setInterestedInWrite(s6, true);
                                return false;
                            }
                        }
                        if (iWriteFile == 0) {
                            i7 += iWriteFile;
                            if (i7 >= maxReadBufferSize) {
                                scheduleFlush(s6);
                                return false;
                            }
                        } else if (!writeRequest.equals(AbstractIoSession.MESSAGE_SENT_REQUEST)) {
                            setInterestedInWrite(s6, true);
                            return false;
                        }
                        if (obj instanceof IoBuffer) {
                            ((IoBuffer) obj).free();
                        }
                    } catch (Exception e7) {
                        e = e7;
                        currentWriteRequest = writeRequest;
                        if (currentWriteRequest != null) {
                            currentWriteRequest.getFuture().setException(e);
                        }
                        s6.getFilterChain().fireExceptionCaught(e);
                        return false;
                    }
                } else {
                    currentWriteRequest = writeRequestQueue.poll(s6);
                    if (currentWriteRequest == null) {
                        break;
                    }
                    s6.setCurrentWriteRequest(currentWriteRequest);
                    writeRequest = currentWriteRequest;
                    message = writeRequest.getMessage();
                    if (message instanceof IoBuffer) {
                        obj = message;
                        iWriteFile = writeBuffer(s6, writeRequest, zHasFragmentation, maxReadBufferSize - i7, j7);
                        if (iWriteFile > 0) {
                            setInterestedInWrite(s6, true);
                            return false;
                        }
                    } else {
                        obj = message;
                        if (obj instanceof FileRegion) {
                            throw new IllegalStateException("Don't know how to handle message of type '" + obj.getClass().getName() + "'.  Are you missing a protocol encoder?");
                        }
                        iWriteFile = writeFile(s6, writeRequest, zHasFragmentation, maxReadBufferSize - i7, j7);
                        if (iWriteFile > 0) {
                            setInterestedInWrite(s6, true);
                            return false;
                        }
                    }
                    if (iWriteFile == 0) {
                        i7 += iWriteFile;
                        if (i7 >= maxReadBufferSize) {
                            scheduleFlush(s6);
                            return false;
                        }
                    } else if (!writeRequest.equals(AbstractIoSession.MESSAGE_SENT_REQUEST)) {
                        setInterestedInWrite(s6, true);
                        return false;
                    }
                    if (obj instanceof IoBuffer) {
                        ((IoBuffer) obj).free();
                    }
                }
            } while (i7 < maxReadBufferSize);
            return true;
        } catch (Exception e8) {
            e = e8;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int handleNewSessions() {
        S sPoll = this.newSessions.poll();
        int i7 = 0;
        while (sPoll != null) {
            if (addNow(sPoll)) {
                i7++;
            }
            sPoll = this.newSessions.poll();
        }
        return i7;
    }

    private String nextThreadName() {
        Class<?> cls = getClass();
        AtomicInteger atomicIntegerPutIfAbsent = threadIds.putIfAbsent(cls, new AtomicInteger(1));
        return cls.getSimpleName() + '-' + (atomicIntegerPutIfAbsent != null ? atomicIntegerPutIfAbsent.incrementAndGet() : 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyIdleSessions(long j7) throws Exception {
        if (j7 - this.lastIdleCheckTime >= 1000) {
            this.lastIdleCheckTime = j7;
            AbstractIoSession.notifyIdleness(allSessions(), j7);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void process() throws Exception {
        Iterator<S> itSelectedSessions = selectedSessions();
        while (itSelectedSessions.hasNext()) {
            process(itSelectedSessions.next());
            itSelectedSessions.remove();
        }
    }

    private void read(S s6) {
        int i7;
        IoSessionConfig config = s6.getConfig();
        IoBuffer ioBufferAllocate = IoBuffer.allocate(config.getReadBufferSize());
        boolean zHasFragmentation = s6.getTransportMetadata().hasFragmentation();
        int i8 = 0;
        try {
            try {
                if (zHasFragmentation) {
                    do {
                        i7 = read(s6, ioBufferAllocate);
                        if (i7 <= 0) {
                            break;
                        } else {
                            i8 += i7;
                        }
                    } while (ioBufferAllocate.hasRemaining());
                } else {
                    i7 = read(s6, ioBufferAllocate);
                    if (i7 > 0) {
                        i8 = i7;
                    }
                }
                ioBufferAllocate.flip();
                if (i8 > 0) {
                    s6.getFilterChain().fireMessageReceived(ioBufferAllocate);
                    if (zHasFragmentation) {
                        if ((i8 << 1) < config.getReadBufferSize()) {
                            s6.decreaseReadBufferSize();
                        } else if (i8 == config.getReadBufferSize()) {
                            s6.increaseReadBufferSize();
                        }
                    }
                }
                if (i7 < 0) {
                    s6.getFilterChain().fireInputClosed();
                }
            } catch (Throwable th) {
                ioBufferAllocate.flip();
                throw th;
            }
        } catch (Exception e7) {
            if ((e7 instanceof IOException) && (!(e7 instanceof PortUnreachableException) || !AbstractDatagramSessionConfig.class.isAssignableFrom(config.getClass()) || ((AbstractDatagramSessionConfig) config).isCloseOnPortUnreachable())) {
                scheduleRemove(s6);
            }
            s6.getFilterChain().fireExceptionCaught(e7);
        }
    }

    private boolean removeNow(S s6) {
        clearWriteRequestQueue(s6);
        try {
            destroy(s6);
            try {
                return true;
            } catch (Exception e7) {
                return true;
            }
        } catch (Exception e8) {
            s6.getFilterChain().fireExceptionCaught(e8);
            try {
                return false;
            } catch (Exception e9) {
                return false;
            }
        } finally {
            try {
                clearWriteRequestQueue(s6);
                ((AbstractIoService) s6.getService()).getListeners().fireSessionDestroyed(s6);
            } catch (Exception e10) {
                s6.getFilterChain().fireExceptionCaught(e10);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:12:0x002b  */
    public int removeSessions() {
        S sPoll = this.removingSessions.poll();
        int i7 = 0;
        while (sPoll != null) {
            SessionState state = getState(sPoll);
            int i8 = AnonymousClass1.$SwitchMap$org$apache$mina$core$session$SessionState[state.ordinal()];
            if (i8 != 1) {
                if (i8 == 2) {
                    i7++;
                } else {
                    if (i8 != 3) {
                        throw new IllegalStateException(String.valueOf(state));
                    }
                    this.newSessions.remove(sPoll);
                    if (removeNow(sPoll)) {
                        i7++;
                    }
                }
            } else if (removeNow(sPoll)) {
                i7++;
            }
            sPoll = this.removingSessions.poll();
        }
        return i7;
    }

    private void scheduleFlush(S s6) {
        if (s6.setScheduledForFlush(true)) {
            this.flushingSessions.add(s6);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void scheduleRemove(S s6) {
        if (this.removingSessions.contains(s6)) {
            return;
        }
        this.removingSessions.add(s6);
    }

    private void startupProcessor() {
        if (this.processorRef.get() == null) {
            Processor processor = new Processor(this, null);
            if (e.a(this.processorRef, null, processor)) {
                this.executor.execute(new NamePreservingRunnable(processor, this.threadName));
            }
        }
        wakeup();
    }

    private int writeBuffer(S s6, WriteRequest writeRequest, boolean z6, int i7, long j7) throws Exception {
        IoBuffer ioBuffer = (IoBuffer) writeRequest.getMessage();
        int iWrite = 0;
        if (ioBuffer.hasRemaining()) {
            try {
                iWrite = write(s6, ioBuffer, z6 ? Math.min(ioBuffer.remaining(), i7) : ioBuffer.remaining());
            } catch (IOException unused) {
                ioBuffer.free();
                s6.closeNow();
                removeNow(s6);
                return 0;
            }
        }
        s6.increaseWrittenBytes(iWrite, j7);
        if (!ioBuffer.hasRemaining() || (!z6 && iWrite != 0)) {
            if (writeRequest.getOriginalRequest().getMessage() instanceof IoBuffer) {
                IoBuffer ioBuffer2 = (IoBuffer) writeRequest.getOriginalRequest().getMessage();
                int iPosition = ioBuffer2.position();
                ioBuffer2.reset();
                fireMessageSent(s6, writeRequest);
                ioBuffer2.position(iPosition);
            } else {
                fireMessageSent(s6, writeRequest);
            }
        }
        return iWrite;
    }

    private int writeFile(S s6, WriteRequest writeRequest, boolean z6, int i7, long j7) throws Exception {
        int iTransferFile;
        FileRegion fileRegion = (FileRegion) writeRequest.getMessage();
        if (fileRegion.getRemainingBytes() > 0) {
            iTransferFile = transferFile(s6, fileRegion, (int) (z6 ? Math.min(fileRegion.getRemainingBytes(), i7) : Math.min(2147483647L, fileRegion.getRemainingBytes())));
            fileRegion.update(iTransferFile);
        } else {
            iTransferFile = 0;
        }
        s6.increaseWrittenBytes(iTransferFile, j7);
        if (fileRegion.getRemainingBytes() <= 0 || (!z6 && iTransferFile != 0)) {
            fireMessageSent(s6, writeRequest);
        }
        return iTransferFile;
    }

    protected abstract Iterator<S> allSessions();

    protected abstract void destroy(S s6) throws Exception;

    @Override // org.apache.mina.core.service.IoProcessor
    public final void dispose() {
        if (this.disposed || this.disposing) {
            return;
        }
        synchronized (this.disposalLock) {
            this.disposing = true;
            startupProcessor();
        }
        this.disposalFuture.awaitUninterruptibly();
        this.disposed = true;
    }

    protected abstract void doDispose() throws Exception;

    protected abstract SessionState getState(S s6);

    protected abstract void init(S s6) throws Exception;

    protected abstract boolean isBrokenConnection() throws IOException;

    @Override // org.apache.mina.core.service.IoProcessor
    public final boolean isDisposed() {
        return this.disposed;
    }

    @Override // org.apache.mina.core.service.IoProcessor
    public final boolean isDisposing() {
        return this.disposing;
    }

    protected abstract boolean isInterestedInRead(S s6);

    protected abstract boolean isInterestedInWrite(S s6);

    protected abstract boolean isReadable(S s6);

    protected abstract boolean isSelectorEmpty();

    protected abstract boolean isWritable(S s6);

    protected abstract int read(S s6, IoBuffer ioBuffer) throws Exception;

    protected abstract void registerNewSelector() throws IOException;

    protected abstract int select() throws Exception;

    protected abstract int select(long j7) throws Exception;

    protected abstract Iterator<S> selectedSessions();

    protected abstract void setInterestedInRead(S s6, boolean z6) throws Exception;

    protected abstract void setInterestedInWrite(S s6, boolean z6) throws Exception;

    protected abstract int transferFile(S s6, FileRegion fileRegion, int i7) throws Exception;

    public final void updateTrafficMask(S s6) {
        this.trafficControllingSessions.add(s6);
        wakeup();
    }

    protected abstract void wakeup();

    protected abstract int write(S s6, IoBuffer ioBuffer, int i7) throws IOException;

    @Override // org.apache.mina.core.service.IoProcessor
    public final void add(S s6) {
        if (this.disposed || this.disposing) {
            throw new IllegalStateException("Already disposed.");
        }
        this.newSessions.add(s6);
        startupProcessor();
    }

    @Override // org.apache.mina.core.service.IoProcessor
    public final void flush(S s6) {
        if (s6.setScheduledForFlush(true)) {
            this.flushingSessions.add(s6);
            wakeup();
        }
    }

    @Override // org.apache.mina.core.service.IoProcessor
    public final void remove(S s6) {
        scheduleRemove(s6);
        startupProcessor();
    }

    @Override // org.apache.mina.core.service.IoProcessor
    public void updateTrafficControl(S s6) {
        boolean z6 = false;
        try {
            setInterestedInRead(s6, !s6.isReadSuspended());
        } catch (Exception e7) {
            s6.getFilterChain().fireExceptionCaught(e7);
        }
        try {
            if (!s6.getWriteRequestQueue().isEmpty(s6) && !s6.isWriteSuspended()) {
                z6 = true;
            }
            setInterestedInWrite(s6, z6);
        } catch (Exception e8) {
            s6.getFilterChain().fireExceptionCaught(e8);
        }
    }

    @Override // org.apache.mina.core.service.IoProcessor
    public void write(S s6, WriteRequest writeRequest) {
        s6.getWriteRequestQueue().offer(s6, writeRequest);
        if (s6.isWriteSuspended()) {
            return;
        }
        flush((AbstractIoSession) s6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateTrafficMask() {
        for (int size = this.trafficControllingSessions.size(); size > 0; size--) {
            S sPoll = this.trafficControllingSessions.poll();
            if (sPoll == null) {
                return;
            }
            SessionState state = getState(sPoll);
            int i7 = AnonymousClass1.$SwitchMap$org$apache$mina$core$session$SessionState[state.ordinal()];
            if (i7 == 1) {
                updateTrafficControl((AbstractIoSession) sPoll);
            } else if (i7 == 2) {
                continue;
            } else if (i7 == 3) {
                this.trafficControllingSessions.add(sPoll);
            } else {
                throw new IllegalStateException(String.valueOf(state));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void flush(long j7) {
        if (this.flushingSessions.isEmpty()) {
            return;
        }
        do {
            S sPoll = this.flushingSessions.poll();
            if (sPoll == null) {
                return;
            }
            sPoll.unscheduledForFlush();
            SessionState state = getState(sPoll);
            int i7 = AnonymousClass1.$SwitchMap$org$apache$mina$core$session$SessionState[state.ordinal()];
            if (i7 == 1) {
                try {
                    if (flushNow(sPoll, j7) && !sPoll.getWriteRequestQueue().isEmpty(sPoll) && !sPoll.isScheduledForFlush()) {
                        scheduleFlush(sPoll);
                    }
                } catch (Exception e7) {
                    scheduleRemove(sPoll);
                    sPoll.closeNow();
                    sPoll.getFilterChain().fireExceptionCaught(e7);
                }
            } else if (i7 != 2) {
                if (i7 == 3) {
                    scheduleFlush(sPoll);
                    return;
                }
                throw new IllegalStateException(String.valueOf(state));
            }
        } while (!this.flushingSessions.isEmpty());
    }

    private void process(S s6) {
        if (isReadable(s6) && !s6.isReadSuspended()) {
            read(s6);
        }
        if (isWritable(s6) && !s6.isWriteSuspended() && s6.setScheduledForFlush(true)) {
            this.flushingSessions.add(s6);
        }
    }
}

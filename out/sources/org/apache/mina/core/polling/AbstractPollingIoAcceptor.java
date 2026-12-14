package org.apache.mina.core.polling;

import androidx.lifecycle.e;
import java.net.SocketAddress;
import java.nio.channels.ClosedSelectorException;
import java.nio.channels.spi.SelectorProvider;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicReference;
import org.apache.mina.core.RuntimeIoException;
import org.apache.mina.core.service.AbstractIoAcceptor;
import org.apache.mina.core.service.AbstractIoService;
import org.apache.mina.core.service.IoProcessor;
import org.apache.mina.core.service.SimpleIoProcessorPool;
import org.apache.mina.core.session.AbstractIoSession;
import org.apache.mina.core.session.IoSession;
import org.apache.mina.core.session.IoSessionConfig;
import org.apache.mina.transport.socket.SocketSessionConfig;
import org.apache.mina.util.ExceptionMonitor;

/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractPollingIoAcceptor<S extends AbstractIoSession, H> extends AbstractIoAcceptor {
    private AtomicReference<AbstractPollingIoAcceptor<S, H>.Acceptor> acceptorRef;
    protected int backlog;
    private final Map<SocketAddress, H> boundHandles;
    private final Queue<AbstractIoAcceptor.AcceptorOperationFuture> cancelQueue;
    private final boolean createdProcessor;
    private final AbstractIoService.ServiceOperationFuture disposalFuture;
    private final Semaphore lock;
    private final IoProcessor<S> processor;
    private final Queue<AbstractIoAcceptor.AcceptorOperationFuture> registerQueue;
    protected boolean reuseAddress;
    private volatile boolean selectable;

    private class Acceptor implements Runnable {
        static final /* synthetic */ boolean $assertionsDisabled = false;

        private Acceptor() {
        }

        private void processHandles(Iterator<H> it) throws Exception {
            while (it.hasNext()) {
                H next = it.next();
                it.remove();
                AbstractPollingIoAcceptor abstractPollingIoAcceptor = AbstractPollingIoAcceptor.this;
                AbstractIoSession abstractIoSessionAccept = abstractPollingIoAcceptor.accept(abstractPollingIoAcceptor.processor, next);
                if (abstractIoSessionAccept != null) {
                    AbstractPollingIoAcceptor.this.initSession(abstractIoSessionAccept, null, null);
                    abstractIoSessionAccept.getProcessor().add(abstractIoSessionAccept);
                }
            }
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0049 A[Catch: Exception -> 0x0045, ClosedSelectorException -> 0x0047, TryCatch #10 {ClosedSelectorException -> 0x0047, Exception -> 0x0045, blocks: (B:5:0x0013, B:7:0x0022, B:9:0x0038, B:16:0x0049, B:20:0x0058, B:21:0x0061), top: B:91:0x0013 }] */
        /* JADX WARN: Code duplicated, block: B:95:0x0055 A[SYNTHETIC] */
        @Override // java.lang.Runnable
        public void run() {
            AbstractPollingIoAcceptor.this.lock.release();
            int iRegisterHandles = 0;
            while (AbstractPollingIoAcceptor.this.selectable) {
                try {
                    iRegisterHandles += AbstractPollingIoAcceptor.this.registerHandles();
                    int iSelect = AbstractPollingIoAcceptor.this.select();
                    if (iRegisterHandles == 0) {
                        AbstractPollingIoAcceptor.this.acceptorRef.set(null);
                        if (!AbstractPollingIoAcceptor.this.registerQueue.isEmpty()) {
                            if (!e.a(AbstractPollingIoAcceptor.this.acceptorRef, null, this)) {
                                break;
                            }
                        } else if (!AbstractPollingIoAcceptor.this.cancelQueue.isEmpty()) {
                            if (!e.a(AbstractPollingIoAcceptor.this.acceptorRef, null, this)) {
                                break;
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    if (iSelect > 0) {
                        processHandles(AbstractPollingIoAcceptor.this.selectedHandles());
                    }
                    iRegisterHandles -= AbstractPollingIoAcceptor.this.unregisterHandles();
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
            if (!AbstractPollingIoAcceptor.this.selectable || !AbstractPollingIoAcceptor.this.isDisposing()) {
                return;
            }
            AbstractPollingIoAcceptor.this.selectable = false;
            try {
                if (AbstractPollingIoAcceptor.this.createdProcessor) {
                    AbstractPollingIoAcceptor.this.processor.dispose();
                }
                try {
                    try {
                        synchronized (((AbstractIoService) AbstractPollingIoAcceptor.this).disposalLock) {
                            try {
                                if (AbstractPollingIoAcceptor.this.isDisposing()) {
                                    AbstractPollingIoAcceptor.this.destroy();
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    } finally {
                        AbstractPollingIoAcceptor.this.disposalFuture.setDone();
                    }
                } catch (Exception e10) {
                    ExceptionMonitor.getInstance().exceptionCaught(e10);
                }
            } catch (Throwable th2) {
                try {
                    try {
                        synchronized (((AbstractIoService) AbstractPollingIoAcceptor.this).disposalLock) {
                            try {
                                if (AbstractPollingIoAcceptor.this.isDisposing()) {
                                    AbstractPollingIoAcceptor.this.destroy();
                                }
                                throw th2;
                            } catch (Throwable th3) {
                                throw th3;
                            }
                        }
                    } catch (Exception e11) {
                        ExceptionMonitor.getInstance().exceptionCaught(e11);
                    }
                } finally {
                    AbstractPollingIoAcceptor.this.disposalFuture.setDone();
                }
            }
        }
    }

    protected AbstractPollingIoAcceptor(IoSessionConfig ioSessionConfig, Class<? extends IoProcessor<S>> cls) {
        this(ioSessionConfig, null, new SimpleIoProcessorPool(cls), true, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public int registerHandles() {
        while (true) {
            AbstractIoAcceptor.AcceptorOperationFuture acceptorOperationFuturePoll = this.registerQueue.poll();
            if (acceptorOperationFuturePoll == null) {
                return 0;
            }
            ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
            try {
                Iterator<SocketAddress> it = acceptorOperationFuturePoll.getLocalAddresses().iterator();
                while (it.hasNext()) {
                    Object objOpen = open(it.next());
                    concurrentHashMap.put(localAddress(objOpen), objOpen);
                }
                this.boundHandles.putAll(concurrentHashMap);
                acceptorOperationFuturePoll.setDone();
                int size = concurrentHashMap.size();
                if (acceptorOperationFuturePoll.getException() != null) {
                    Iterator it2 = concurrentHashMap.values().iterator();
                    while (it2.hasNext()) {
                        try {
                            close(it2.next());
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
                        Iterator it3 = concurrentHashMap.values().iterator();
                        while (it3.hasNext()) {
                            try {
                                close(it3.next());
                            } catch (Exception e9) {
                                ExceptionMonitor.getInstance().exceptionCaught(e9);
                            }
                        }
                        wakeup();
                    }
                } catch (Throwable th) {
                    if (acceptorOperationFuturePoll.getException() != null) {
                        Iterator it4 = concurrentHashMap.values().iterator();
                        while (it4.hasNext()) {
                            try {
                                close(it4.next());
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

    private void startupAcceptor() throws InterruptedException {
        if (!this.selectable) {
            this.registerQueue.clear();
            this.cancelQueue.clear();
        }
        if (this.acceptorRef.get() == null) {
            this.lock.acquire();
            Acceptor acceptor = new Acceptor();
            if (e.a(this.acceptorRef, null, acceptor)) {
                executeWorker(acceptor);
            } else {
                this.lock.release();
            }
        }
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
                H hRemove = this.boundHandles.remove(it.next());
                if (hRemove != null) {
                    try {
                        close(hRemove);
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

    protected abstract S accept(IoProcessor<S> ioProcessor, H h7) throws Exception;

    @Override // org.apache.mina.core.service.AbstractIoAcceptor
    protected final Set<SocketAddress> bindInternal(List<? extends SocketAddress> list) throws Exception {
        AbstractIoAcceptor.AcceptorOperationFuture acceptorOperationFuture = new AbstractIoAcceptor.AcceptorOperationFuture(list);
        this.registerQueue.add(acceptorOperationFuture);
        startupAcceptor();
        try {
            this.lock.acquire();
            wakeup();
            this.lock.release();
            acceptorOperationFuture.awaitUninterruptibly();
            if (acceptorOperationFuture.getException() != null) {
                throw acceptorOperationFuture.getException();
            }
            HashSet hashSet = new HashSet();
            Iterator<H> it = this.boundHandles.values().iterator();
            while (it.hasNext()) {
                hashSet.add(localAddress(it.next()));
            }
            return hashSet;
        } catch (Throwable th) {
            this.lock.release();
            throw th;
        }
    }

    protected abstract void close(H h7) throws Exception;

    protected abstract void destroy() throws Exception;

    @Override // org.apache.mina.core.service.AbstractIoService
    protected void dispose0() throws Exception {
        unbind();
        startupAcceptor();
        wakeup();
    }

    public int getBacklog() {
        return this.backlog;
    }

    protected abstract void init() throws Exception;

    protected abstract void init(SelectorProvider selectorProvider) throws Exception;

    public boolean isReuseAddress() {
        return this.reuseAddress;
    }

    protected abstract SocketAddress localAddress(H h7) throws Exception;

    @Override // org.apache.mina.core.service.IoAcceptor
    public final IoSession newSession(SocketAddress socketAddress, SocketAddress socketAddress2) {
        throw new UnsupportedOperationException();
    }

    protected abstract H open(SocketAddress socketAddress) throws Exception;

    protected abstract int select() throws Exception;

    protected abstract Iterator<H> selectedHandles();

    public void setBacklog(int i7) {
        synchronized (this.bindLock) {
            try {
                if (isActive()) {
                    throw new IllegalStateException("backlog can't be set while the acceptor is bound.");
                }
                this.backlog = i7;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void setReuseAddress(boolean z6) {
        synchronized (this.bindLock) {
            try {
                if (isActive()) {
                    throw new IllegalStateException("backlog can't be set while the acceptor is bound.");
                }
                this.reuseAddress = z6;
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

    protected abstract void wakeup();

    protected AbstractPollingIoAcceptor(IoSessionConfig ioSessionConfig, Class<? extends IoProcessor<S>> cls, int i7) {
        this(ioSessionConfig, null, new SimpleIoProcessorPool(cls, i7), true, null);
    }

    @Override // org.apache.mina.core.service.IoService
    public SocketSessionConfig getSessionConfig() {
        return (SocketSessionConfig) this.sessionConfig;
    }

    protected AbstractPollingIoAcceptor(IoSessionConfig ioSessionConfig, Class<? extends IoProcessor<S>> cls, int i7, SelectorProvider selectorProvider) {
        this(ioSessionConfig, null, new SimpleIoProcessorPool(cls, i7, selectorProvider), true, selectorProvider);
    }

    protected AbstractPollingIoAcceptor(IoSessionConfig ioSessionConfig, IoProcessor<S> ioProcessor) {
        this(ioSessionConfig, null, ioProcessor, false, null);
    }

    protected AbstractPollingIoAcceptor(IoSessionConfig ioSessionConfig, Executor executor, IoProcessor<S> ioProcessor) {
        this(ioSessionConfig, executor, ioProcessor, false, null);
    }

    private AbstractPollingIoAcceptor(IoSessionConfig ioSessionConfig, Executor executor, IoProcessor<S> ioProcessor, boolean z6, SelectorProvider selectorProvider) {
        super(ioSessionConfig, executor);
        this.lock = new Semaphore(1);
        this.registerQueue = new ConcurrentLinkedQueue();
        this.cancelQueue = new ConcurrentLinkedQueue();
        this.boundHandles = Collections.synchronizedMap(new HashMap());
        this.disposalFuture = new AbstractIoService.ServiceOperationFuture();
        this.acceptorRef = new AtomicReference<>();
        this.reuseAddress = false;
        this.backlog = 50;
        if (ioProcessor != null) {
            this.processor = ioProcessor;
            this.createdProcessor = z6;
            try {
                try {
                    try {
                        init(selectorProvider);
                        this.selectable = true;
                        if (this.selectable) {
                            return;
                        }
                        try {
                            destroy();
                            return;
                        } catch (Exception e7) {
                            ExceptionMonitor.getInstance().exceptionCaught(e7);
                            return;
                        }
                    } catch (Exception e8) {
                        throw new RuntimeIoException("Failed to initialize.", e8);
                    }
                } catch (RuntimeException e9) {
                    throw e9;
                }
            } catch (Throwable th) {
                if (!this.selectable) {
                    try {
                        destroy();
                    } catch (Exception e10) {
                        ExceptionMonitor.getInstance().exceptionCaught(e10);
                    }
                }
                throw th;
            }
        }
        throw new IllegalArgumentException("processor");
    }
}

package org.apache.mina.core.polling;

import androidx.lifecycle.e;
import java.net.ConnectException;
import java.net.SocketAddress;
import java.nio.channels.ClosedSelectorException;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import org.apache.mina.core.RuntimeIoException;
import org.apache.mina.core.future.ConnectFuture;
import org.apache.mina.core.future.DefaultConnectFuture;
import org.apache.mina.core.service.AbstractIoConnector;
import org.apache.mina.core.service.AbstractIoService;
import org.apache.mina.core.service.IoProcessor;
import org.apache.mina.core.service.SimpleIoProcessorPool;
import org.apache.mina.core.session.AbstractIoSession;
import org.apache.mina.core.session.IoSessionConfig;
import org.apache.mina.core.session.IoSessionInitializer;
import org.apache.mina.util.ExceptionMonitor;

/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractPollingIoConnector<T extends AbstractIoSession, H> extends AbstractIoConnector {
    private final Queue<AbstractPollingIoConnector<T, H>.ConnectionRequest> cancelQueue;
    private final Queue<AbstractPollingIoConnector<T, H>.ConnectionRequest> connectQueue;
    private final AtomicReference<AbstractPollingIoConnector<T, H>.Connector> connectorRef;
    private final boolean createdProcessor;
    private final AbstractIoService.ServiceOperationFuture disposalFuture;
    private final IoProcessor<T> processor;
    private volatile boolean selectable;

    public final class ConnectionRequest extends DefaultConnectFuture {
        private final long deadline;
        private final H handle;
        private final IoSessionInitializer<? extends ConnectFuture> sessionInitializer;

        public ConnectionRequest(H h7, IoSessionInitializer<? extends ConnectFuture> ioSessionInitializer) {
            this.handle = h7;
            long connectTimeoutMillis = AbstractPollingIoConnector.this.getConnectTimeoutMillis();
            if (connectTimeoutMillis <= 0) {
                this.deadline = Long.MAX_VALUE;
            } else {
                this.deadline = System.currentTimeMillis() + connectTimeoutMillis;
            }
            this.sessionInitializer = ioSessionInitializer;
        }

        @Override // org.apache.mina.core.future.DefaultConnectFuture, org.apache.mina.core.future.ConnectFuture
        public boolean cancel() {
            if (isDone() || !super.cancel()) {
                return true;
            }
            AbstractPollingIoConnector.this.cancelQueue.add(this);
            AbstractPollingIoConnector.this.startupWorker();
            AbstractPollingIoConnector.this.wakeup();
            return true;
        }

        public long getDeadline() {
            return this.deadline;
        }

        public H getHandle() {
            return this.handle;
        }

        public IoSessionInitializer<? extends ConnectFuture> getSessionInitializer() {
            return this.sessionInitializer;
        }
    }

    private class Connector implements Runnable {
        static final /* synthetic */ boolean $assertionsDisabled = false;

        private Connector() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int iRegisterNew = 0;
            while (AbstractPollingIoConnector.this.selectable) {
                try {
                    int iSelect = AbstractPollingIoConnector.this.select((int) Math.min(AbstractPollingIoConnector.this.getConnectTimeoutMillis(), 1000L));
                    iRegisterNew += AbstractPollingIoConnector.this.registerNew();
                    if (iRegisterNew == 0) {
                        AbstractPollingIoConnector.this.connectorRef.set(null);
                        if (!AbstractPollingIoConnector.this.connectQueue.isEmpty()) {
                            if (!e.a(AbstractPollingIoConnector.this.connectorRef, null, this)) {
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    if (iSelect > 0) {
                        AbstractPollingIoConnector abstractPollingIoConnector = AbstractPollingIoConnector.this;
                        iRegisterNew -= abstractPollingIoConnector.processConnections(abstractPollingIoConnector.selectedHandles());
                    }
                    AbstractPollingIoConnector abstractPollingIoConnector2 = AbstractPollingIoConnector.this;
                    abstractPollingIoConnector2.processTimedOutSessions(abstractPollingIoConnector2.allHandles());
                    iRegisterNew -= AbstractPollingIoConnector.this.cancelKeys();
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
            if (!AbstractPollingIoConnector.this.selectable || !AbstractPollingIoConnector.this.isDisposing()) {
                return;
            }
            AbstractPollingIoConnector.this.selectable = false;
            try {
                if (AbstractPollingIoConnector.this.createdProcessor) {
                    AbstractPollingIoConnector.this.processor.dispose();
                }
                try {
                    try {
                        synchronized (((AbstractIoService) AbstractPollingIoConnector.this).disposalLock) {
                            try {
                                if (AbstractPollingIoConnector.this.isDisposing()) {
                                    AbstractPollingIoConnector.this.destroy();
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    } finally {
                        AbstractPollingIoConnector.this.disposalFuture.setDone();
                    }
                } catch (Exception e10) {
                    ExceptionMonitor.getInstance().exceptionCaught(e10);
                }
            } catch (Throwable th2) {
                try {
                    try {
                        synchronized (((AbstractIoService) AbstractPollingIoConnector.this).disposalLock) {
                            try {
                                if (AbstractPollingIoConnector.this.isDisposing()) {
                                    AbstractPollingIoConnector.this.destroy();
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
                    AbstractPollingIoConnector.this.disposalFuture.setDone();
                }
            }
        }
    }

    protected AbstractPollingIoConnector(IoSessionConfig ioSessionConfig, Class<? extends IoProcessor<T>> cls) {
        this(ioSessionConfig, null, new SimpleIoProcessorPool(cls), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public int cancelKeys() {
        int i7 = 0;
        while (true) {
            AbstractPollingIoConnector<T, H>.ConnectionRequest connectionRequestPoll = this.cancelQueue.poll();
            if (connectionRequestPoll == null) {
                break;
            }
            try {
                close(((ConnectionRequest) connectionRequestPoll).handle);
            } catch (Exception e7) {
                ExceptionMonitor.getInstance().exceptionCaught(e7);
            }
            i7++;
        }
        if (i7 > 0) {
            wakeup();
        }
        return i7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int processConnections(Iterator<H> it) {
        int i7 = 0;
        while (it.hasNext()) {
            H next = it.next();
            it.remove();
            AbstractPollingIoConnector<T, H>.ConnectionRequest connectionRequest = getConnectionRequest(next);
            if (connectionRequest != null) {
                try {
                    try {
                        if (finishConnect(next)) {
                            AbstractIoSession abstractIoSessionNewSession = newSession(this.processor, next);
                            initSession(abstractIoSessionNewSession, connectionRequest, connectionRequest.getSessionInitializer());
                            abstractIoSessionNewSession.getProcessor().add(abstractIoSessionNewSession);
                            i7++;
                        }
                    } catch (Exception e7) {
                        connectionRequest.setException(e7);
                        this.cancelQueue.offer(connectionRequest);
                    }
                } catch (Throwable th) {
                    this.cancelQueue.offer(connectionRequest);
                    throw th;
                }
            }
        }
        return i7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processTimedOutSessions(Iterator<H> it) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        while (it.hasNext()) {
            AbstractPollingIoConnector<T, H>.ConnectionRequest connectionRequest = getConnectionRequest(it.next());
            if (connectionRequest != null && jCurrentTimeMillis >= ((ConnectionRequest) connectionRequest).deadline) {
                connectionRequest.setException(new ConnectException("Connection timed out."));
                this.cancelQueue.offer(connectionRequest);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public int registerNew() {
        int i7 = 0;
        while (true) {
            AbstractPollingIoConnector<T, H>.ConnectionRequest connectionRequestPoll = this.connectQueue.poll();
            if (connectionRequestPoll == null) {
                return i7;
            }
            Object obj = ((ConnectionRequest) connectionRequestPoll).handle;
            try {
                register(obj, connectionRequestPoll);
                i7++;
            } catch (Exception e7) {
                connectionRequestPoll.setException(e7);
                try {
                    close(obj);
                } catch (Exception e8) {
                    ExceptionMonitor.getInstance().exceptionCaught(e8);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startupWorker() {
        if (!this.selectable) {
            this.connectQueue.clear();
            this.cancelQueue.clear();
        }
        if (this.connectorRef.get() == null) {
            Connector connector = new Connector();
            if (e.a(this.connectorRef, null, connector)) {
                executeWorker(connector);
            }
        }
    }

    protected abstract Iterator<H> allHandles();

    protected abstract void close(H h7) throws Exception;

    protected abstract boolean connect(H h7, SocketAddress socketAddress) throws Exception;

    @Override // org.apache.mina.core.service.AbstractIoConnector
    protected final ConnectFuture connect0(SocketAddress socketAddress, SocketAddress socketAddress2, IoSessionInitializer<? extends ConnectFuture> ioSessionInitializer) {
        H hNewHandle = null;
        try {
            try {
                hNewHandle = newHandle(socketAddress2);
                if (connect(hNewHandle, socketAddress)) {
                    DefaultConnectFuture defaultConnectFuture = new DefaultConnectFuture();
                    AbstractIoSession abstractIoSessionNewSession = newSession(this.processor, hNewHandle);
                    initSession(abstractIoSessionNewSession, defaultConnectFuture, ioSessionInitializer);
                    abstractIoSessionNewSession.getProcessor().add(abstractIoSessionNewSession);
                    return defaultConnectFuture;
                }
                AbstractPollingIoConnector<T, H>.ConnectionRequest connectionRequest = new ConnectionRequest(hNewHandle, ioSessionInitializer);
                this.connectQueue.add(connectionRequest);
                startupWorker();
                wakeup();
                return connectionRequest;
            } catch (Exception e7) {
                ConnectFuture connectFutureNewFailedFuture = DefaultConnectFuture.newFailedFuture(e7);
                if (hNewHandle != null) {
                    try {
                        close(hNewHandle);
                    } catch (Exception e8) {
                        ExceptionMonitor.getInstance().exceptionCaught(e8);
                    }
                }
                return connectFutureNewFailedFuture;
            }
        } catch (Throwable th) {
            if (hNewHandle != null) {
                try {
                    close(hNewHandle);
                } catch (Exception e9) {
                    ExceptionMonitor.getInstance().exceptionCaught(e9);
                }
            }
            throw th;
        }
    }

    protected abstract void destroy() throws Exception;

    @Override // org.apache.mina.core.service.AbstractIoService
    protected final void dispose0() throws Exception {
        startupWorker();
        wakeup();
    }

    protected abstract boolean finishConnect(H h7) throws Exception;

    protected abstract AbstractPollingIoConnector<T, H>.ConnectionRequest getConnectionRequest(H h7);

    protected abstract void init() throws Exception;

    protected abstract H newHandle(SocketAddress socketAddress) throws Exception;

    protected abstract T newSession(IoProcessor<T> ioProcessor, H h7) throws Exception;

    protected abstract void register(H h7, AbstractPollingIoConnector<T, H>.ConnectionRequest connectionRequest) throws Exception;

    protected abstract int select(int i7) throws Exception;

    protected abstract Iterator<H> selectedHandles();

    protected abstract void wakeup();

    protected AbstractPollingIoConnector(IoSessionConfig ioSessionConfig, Class<? extends IoProcessor<T>> cls, int i7) {
        this(ioSessionConfig, null, new SimpleIoProcessorPool(cls, i7), true);
    }

    protected AbstractPollingIoConnector(IoSessionConfig ioSessionConfig, IoProcessor<T> ioProcessor) {
        this(ioSessionConfig, null, ioProcessor, false);
    }

    protected AbstractPollingIoConnector(IoSessionConfig ioSessionConfig, Executor executor, IoProcessor<T> ioProcessor) {
        this(ioSessionConfig, executor, ioProcessor, false);
    }

    private AbstractPollingIoConnector(IoSessionConfig ioSessionConfig, Executor executor, IoProcessor<T> ioProcessor, boolean z6) {
        super(ioSessionConfig, executor);
        this.connectQueue = new ConcurrentLinkedQueue();
        this.cancelQueue = new ConcurrentLinkedQueue();
        this.disposalFuture = new AbstractIoService.ServiceOperationFuture();
        this.connectorRef = new AtomicReference<>();
        if (ioProcessor != null) {
            this.processor = ioProcessor;
            this.createdProcessor = z6;
            try {
                try {
                    init();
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
        throw new IllegalArgumentException("processor");
    }
}

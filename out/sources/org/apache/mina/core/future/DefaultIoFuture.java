package org.apache.mina.core.future;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.umeng.analytics.pro.bc;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.apache.mina.core.polling.AbstractPollingIoProcessor;
import org.apache.mina.core.service.IoProcessor;
import org.apache.mina.core.session.IoSession;
import org.apache.mina.util.ExceptionMonitor;

/* JADX INFO: loaded from: classes8.dex */
public class DefaultIoFuture implements IoFuture {
    private static final long DEAD_LOCK_CHECK_INTERVAL = 5000;
    private IoFutureListener<?> firstListener;
    private final Object lock = this;
    private List<IoFutureListener<?>> otherListeners;
    private boolean ready;
    private Object result;
    private final IoSession session;
    private int waiters;

    public DefaultIoFuture(IoSession ioSession) {
        this.session = ioSession;
    }

    private boolean await0(long j7, boolean z6) throws InterruptedException {
        long jCurrentTimeMillis = System.currentTimeMillis() + j7;
        if (jCurrentTimeMillis < 0) {
            jCurrentTimeMillis = Long.MAX_VALUE;
        }
        synchronized (this.lock) {
            try {
                boolean z7 = this.ready;
                if (!z7 && j7 > 0) {
                    this.waiters++;
                    while (true) {
                        try {
                            try {
                                this.lock.wait(Math.min(j7, 5000L));
                            } catch (InterruptedException e7) {
                                if (z6) {
                                    throw e7;
                                }
                            }
                            if (!this.ready && jCurrentTimeMillis >= System.currentTimeMillis()) {
                                checkDeadLock();
                            }
                            boolean z8 = this.ready;
                            this.waiters--;
                            if (!z8) {
                                checkDeadLock();
                            }
                            return z8;
                        } catch (Throwable th) {
                            this.waiters--;
                            if (!this.ready) {
                                checkDeadLock();
                            }
                            throw th;
                        }
                    }
                }
                return z7;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private void checkDeadLock() {
        if ((this instanceof CloseFuture) || (this instanceof WriteFuture) || (this instanceof ReadFuture) || (this instanceof ConnectFuture)) {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            for (StackTraceElement stackTraceElement : stackTrace) {
                if (AbstractPollingIoProcessor.class.getName().equals(stackTraceElement.getClassName())) {
                    new IllegalStateException(bc.aO).getStackTrace();
                    throw new IllegalStateException("DEAD LOCK: " + IoFuture.class.getSimpleName() + ".await() was invoked from an I/O processor thread.  Please use " + IoFutureListener.class.getSimpleName() + " or configure a proper thread model alternatively.");
                }
            }
            for (StackTraceElement stackTraceElement2 : stackTrace) {
                try {
                    if (IoProcessor.class.isAssignableFrom(DefaultIoFuture.class.getClassLoader().loadClass(stackTraceElement2.getClassName()))) {
                        throw new IllegalStateException("DEAD LOCK: " + IoFuture.class.getSimpleName() + ".await() was invoked from an I/O processor thread.  Please use " + IoFutureListener.class.getSimpleName() + " or configure a proper thread model alternatively.");
                    }
                } catch (ClassNotFoundException unused) {
                }
            }
        }
    }

    private void notifyListener(IoFutureListener ioFutureListener) {
        try {
            ioFutureListener.operationComplete(this);
        } catch (Exception e7) {
            ExceptionMonitor.getInstance().exceptionCaught(e7);
        }
    }

    private void notifyListeners() {
        IoFutureListener<?> ioFutureListener = this.firstListener;
        if (ioFutureListener != null) {
            notifyListener(ioFutureListener);
            this.firstListener = null;
            List<IoFutureListener<?>> list = this.otherListeners;
            if (list != null) {
                Iterator<IoFutureListener<?>> it = list.iterator();
                while (it.hasNext()) {
                    notifyListener(it.next());
                }
                this.otherListeners = null;
            }
        }
    }

    @Override // org.apache.mina.core.future.IoFuture
    public IoFuture addListener(IoFutureListener<?> ioFutureListener) {
        if (ioFutureListener == null) {
            throw new IllegalArgumentException(ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        }
        synchronized (this.lock) {
            try {
                if (this.ready) {
                    notifyListener(ioFutureListener);
                } else if (this.firstListener == null) {
                    this.firstListener = ioFutureListener;
                } else {
                    if (this.otherListeners == null) {
                        this.otherListeners = new ArrayList(1);
                    }
                    this.otherListeners.add(ioFutureListener);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this;
    }

    @Override // org.apache.mina.core.future.IoFuture
    public IoFuture await() throws InterruptedException {
        synchronized (this.lock) {
            while (!this.ready) {
                try {
                    this.waiters++;
                    try {
                        this.lock.wait(5000L);
                        this.waiters--;
                        if (!this.ready) {
                            checkDeadLock();
                        }
                    } catch (Throwable th) {
                        this.waiters--;
                        if (!this.ready) {
                            checkDeadLock();
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this;
    }

    @Override // org.apache.mina.core.future.IoFuture
    public IoFuture awaitUninterruptibly() {
        try {
            await0(Long.MAX_VALUE, false);
        } catch (InterruptedException unused) {
        }
        return this;
    }

    @Override // org.apache.mina.core.future.IoFuture
    public IoSession getSession() {
        return this.session;
    }

    protected Object getValue() {
        Object obj;
        synchronized (this.lock) {
            obj = this.result;
        }
        return obj;
    }

    @Override // org.apache.mina.core.future.IoFuture
    public boolean isDone() {
        boolean z6;
        synchronized (this.lock) {
            z6 = this.ready;
        }
        return z6;
    }

    @Override // org.apache.mina.core.future.IoFuture
    @Deprecated
    public void join() {
        awaitUninterruptibly();
    }

    @Override // org.apache.mina.core.future.IoFuture
    public IoFuture removeListener(IoFutureListener<?> ioFutureListener) {
        if (ioFutureListener == null) {
            throw new IllegalArgumentException(ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        }
        synchronized (this.lock) {
            try {
                if (!this.ready) {
                    if (ioFutureListener == this.firstListener) {
                        List<IoFutureListener<?>> list = this.otherListeners;
                        if (list == null || list.isEmpty()) {
                            this.firstListener = null;
                        } else {
                            this.firstListener = this.otherListeners.remove(0);
                        }
                    } else {
                        List<IoFutureListener<?>> list2 = this.otherListeners;
                        if (list2 != null) {
                            list2.remove(ioFutureListener);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this;
    }

    public boolean setValue(Object obj) {
        synchronized (this.lock) {
            try {
                if (this.ready) {
                    return false;
                }
                this.result = obj;
                this.ready = true;
                if (this.waiters > 0) {
                    this.lock.notifyAll();
                }
                notifyListeners();
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // org.apache.mina.core.future.IoFuture
    public boolean awaitUninterruptibly(long j7, TimeUnit timeUnit) {
        try {
            return await0(timeUnit.toMillis(j7), false);
        } catch (InterruptedException unused) {
            throw new InternalError();
        }
    }

    @Override // org.apache.mina.core.future.IoFuture
    @Deprecated
    public boolean join(long j7) {
        return awaitUninterruptibly(j7);
    }

    @Override // org.apache.mina.core.future.IoFuture
    public boolean awaitUninterruptibly(long j7) {
        try {
            return await0(j7, false);
        } catch (InterruptedException unused) {
            throw new InternalError();
        }
    }

    @Override // org.apache.mina.core.future.IoFuture
    public boolean await(long j7, TimeUnit timeUnit) throws InterruptedException {
        return await0(timeUnit.toMillis(j7), true);
    }

    @Override // org.apache.mina.core.future.IoFuture
    public boolean await(long j7) throws InterruptedException {
        return await0(j7, true);
    }
}

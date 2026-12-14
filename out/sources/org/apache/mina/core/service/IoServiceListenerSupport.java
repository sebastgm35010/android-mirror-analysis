package org.apache.mina.core.service;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import org.apache.mina.core.filterchain.IoFilterChain;
import org.apache.mina.core.future.IoFuture;
import org.apache.mina.core.future.IoFutureListener;
import org.apache.mina.core.session.IoSession;
import org.apache.mina.util.ExceptionMonitor;

/* JADX INFO: loaded from: classes8.dex */
public class IoServiceListenerSupport {
    private final AtomicBoolean activated;
    private volatile long activationTime;
    private AtomicLong cumulativeManagedSessionCount;
    private volatile int largestManagedSessionCount;
    private final List<IoServiceListener> listeners = new CopyOnWriteArrayList();
    private final ConcurrentMap<Long, IoSession> managedSessions;
    private final Map<Long, IoSession> readOnlyManagedSessions;
    private final IoService service;

    private static class LockNotifyingListener implements IoFutureListener<IoFuture> {
        private final Object lock;

        public LockNotifyingListener(Object obj) {
            this.lock = obj;
        }

        @Override // org.apache.mina.core.future.IoFutureListener
        public void operationComplete(IoFuture ioFuture) {
            synchronized (this.lock) {
                this.lock.notifyAll();
            }
        }
    }

    public IoServiceListenerSupport(IoService ioService) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.managedSessions = concurrentHashMap;
        this.readOnlyManagedSessions = Collections.unmodifiableMap(concurrentHashMap);
        this.activated = new AtomicBoolean();
        this.largestManagedSessionCount = 0;
        this.cumulativeManagedSessionCount = new AtomicLong(0L);
        if (ioService == null) {
            throw new IllegalArgumentException("service");
        }
        this.service = ioService;
    }

    private void disconnectSessions() {
        IoService ioService = this.service;
        if ((ioService instanceof IoAcceptor) && ((IoAcceptor) ioService).isCloseOnDeactivation()) {
            Object obj = new Object();
            LockNotifyingListener lockNotifyingListener = new LockNotifyingListener(obj);
            Iterator<IoSession> it = this.managedSessions.values().iterator();
            while (it.hasNext()) {
                it.next().closeNow().addListener((IoFutureListener<?>) lockNotifyingListener);
            }
            try {
                synchronized (obj) {
                    while (!this.managedSessions.isEmpty()) {
                        try {
                            obj.wait(500L);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            } catch (InterruptedException unused) {
            }
        }
    }

    public void add(IoServiceListener ioServiceListener) {
        if (ioServiceListener != null) {
            this.listeners.add(ioServiceListener);
        }
    }

    public void fireServiceActivated() {
        if (this.activated.compareAndSet(false, true)) {
            this.activationTime = System.currentTimeMillis();
            Iterator<IoServiceListener> it = this.listeners.iterator();
            while (it.hasNext()) {
                try {
                    it.next().serviceActivated(this.service);
                } catch (Exception e7) {
                    ExceptionMonitor.getInstance().exceptionCaught(e7);
                }
            }
        }
    }

    public void fireServiceDeactivated() {
        if (this.activated.compareAndSet(true, false)) {
            try {
                Iterator<IoServiceListener> it = this.listeners.iterator();
                while (it.hasNext()) {
                    try {
                        it.next().serviceDeactivated(this.service);
                    } catch (Exception e7) {
                        ExceptionMonitor.getInstance().exceptionCaught(e7);
                    }
                }
                disconnectSessions();
            } catch (Throwable th) {
                disconnectSessions();
                throw th;
            }
        }
    }

    public void fireSessionCreated(IoSession ioSession) {
        boolean zIsEmpty;
        if (ioSession.getService() instanceof IoConnector) {
            synchronized (this.managedSessions) {
                zIsEmpty = this.managedSessions.isEmpty();
            }
        } else {
            zIsEmpty = false;
        }
        if (this.managedSessions.putIfAbsent(Long.valueOf(ioSession.getId()), ioSession) != null) {
            return;
        }
        if (zIsEmpty) {
            fireServiceActivated();
        }
        IoFilterChain filterChain = ioSession.getFilterChain();
        filterChain.fireSessionCreated();
        filterChain.fireSessionOpened();
        int size = this.managedSessions.size();
        if (size > this.largestManagedSessionCount) {
            this.largestManagedSessionCount = size;
        }
        this.cumulativeManagedSessionCount.incrementAndGet();
        Iterator<IoServiceListener> it = this.listeners.iterator();
        while (it.hasNext()) {
            try {
                it.next().sessionCreated(ioSession);
            } catch (Exception e7) {
                ExceptionMonitor.getInstance().exceptionCaught(e7);
            }
        }
    }

    public void fireSessionDestroyed(IoSession ioSession) {
        boolean zIsEmpty;
        if (this.managedSessions.remove(Long.valueOf(ioSession.getId())) == null) {
            return;
        }
        ioSession.getFilterChain().fireSessionClosed();
        try {
            Iterator<IoServiceListener> it = this.listeners.iterator();
            while (it.hasNext()) {
                try {
                    it.next().sessionDestroyed(ioSession);
                } catch (Exception e7) {
                    ExceptionMonitor.getInstance().exceptionCaught(e7);
                }
            }
            if (ioSession.getService() instanceof IoConnector) {
                synchronized (this.managedSessions) {
                    zIsEmpty = this.managedSessions.isEmpty();
                }
                if (zIsEmpty) {
                    fireServiceDeactivated();
                }
            }
        } catch (Throwable th) {
            if (ioSession.getService() instanceof IoConnector) {
                synchronized (this.managedSessions) {
                    if (this.managedSessions.isEmpty()) {
                        fireServiceDeactivated();
                    }
                }
            }
            throw th;
        }
    }

    public long getActivationTime() {
        return this.activationTime;
    }

    public long getCumulativeManagedSessionCount() {
        return this.cumulativeManagedSessionCount.get();
    }

    public int getLargestManagedSessionCount() {
        return this.largestManagedSessionCount;
    }

    public int getManagedSessionCount() {
        return this.managedSessions.size();
    }

    public Map<Long, IoSession> getManagedSessions() {
        return this.readOnlyManagedSessions;
    }

    public boolean isActive() {
        return this.activated.get();
    }

    public void remove(IoServiceListener ioServiceListener) {
        if (ioServiceListener != null) {
            this.listeners.remove(ioServiceListener);
        }
    }
}

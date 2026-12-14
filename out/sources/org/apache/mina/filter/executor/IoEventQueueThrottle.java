package org.apache.mina.filter.executor;

import i6.a;
import i6.b;
import java.util.concurrent.atomic.AtomicInteger;
import org.apache.mina.core.session.IoEvent;

/* JADX INFO: loaded from: classes8.dex */
public class IoEventQueueThrottle implements IoEventQueueHandler {
    private static final a LOGGER = b.i(IoEventQueueThrottle.class);
    private final AtomicInteger counter;
    private final IoEventSizeEstimator eventSizeEstimator;
    private final Object lock;
    private volatile int threshold;
    private int waiters;

    public IoEventQueueThrottle() {
        this(new DefaultIoEventSizeEstimator(), 65536);
    }

    private int estimateSize(IoEvent ioEvent) {
        int iEstimateSize = getEventSizeEstimator().estimateSize(ioEvent);
        if (iEstimateSize >= 0) {
            return iEstimateSize;
        }
        throw new IllegalStateException(IoEventSizeEstimator.class.getSimpleName() + " returned a negative value (" + iEstimateSize + "): " + ioEvent);
    }

    private void logState() {
        a aVar = LOGGER;
        if (aVar.q()) {
            aVar.debug(Thread.currentThread().getName() + " state: " + this.counter.get() + " / " + getThreshold());
        }
    }

    @Override // org.apache.mina.filter.executor.IoEventQueueHandler
    public boolean accept(Object obj, IoEvent ioEvent) {
        return true;
    }

    protected void block() {
        int i7;
        a aVar = LOGGER;
        if (aVar.q()) {
            aVar.debug(Thread.currentThread().getName() + " blocked: " + this.counter.get() + " >= " + this.threshold);
        }
        synchronized (this.lock) {
            while (this.counter.get() >= this.threshold) {
                try {
                    this.waiters++;
                    try {
                        this.lock.wait();
                        i7 = this.waiters;
                    } catch (InterruptedException unused) {
                        i7 = this.waiters;
                    } finally {
                        this.waiters--;
                    }
                    int i8 = i7 - 1;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        a aVar2 = LOGGER;
        if (aVar2.q()) {
            aVar2.debug(Thread.currentThread().getName() + " unblocked: " + this.counter.get() + " < " + this.threshold);
        }
    }

    public int getCounter() {
        return this.counter.get();
    }

    public IoEventSizeEstimator getEventSizeEstimator() {
        return this.eventSizeEstimator;
    }

    public int getThreshold() {
        return this.threshold;
    }

    @Override // org.apache.mina.filter.executor.IoEventQueueHandler
    public void offered(Object obj, IoEvent ioEvent) {
        int iAddAndGet = this.counter.addAndGet(estimateSize(ioEvent));
        logState();
        if (iAddAndGet >= this.threshold) {
            block();
        }
    }

    @Override // org.apache.mina.filter.executor.IoEventQueueHandler
    public void polled(Object obj, IoEvent ioEvent) {
        int iAddAndGet = this.counter.addAndGet(-estimateSize(ioEvent));
        logState();
        if (iAddAndGet < this.threshold) {
            unblock();
        }
    }

    public void setThreshold(int i7) {
        if (i7 > 0) {
            this.threshold = i7;
            return;
        }
        throw new IllegalArgumentException("threshold: " + i7);
    }

    protected void unblock() {
        synchronized (this.lock) {
            try {
                if (this.waiters > 0) {
                    this.lock.notifyAll();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public IoEventQueueThrottle(int i7) {
        this(new DefaultIoEventSizeEstimator(), i7);
    }

    public IoEventQueueThrottle(IoEventSizeEstimator ioEventSizeEstimator, int i7) {
        this.lock = new Object();
        this.counter = new AtomicInteger();
        if (ioEventSizeEstimator != null) {
            this.eventSizeEstimator = ioEventSizeEstimator;
            setThreshold(i7);
            return;
        }
        throw new IllegalArgumentException("eventSizeEstimator");
    }
}

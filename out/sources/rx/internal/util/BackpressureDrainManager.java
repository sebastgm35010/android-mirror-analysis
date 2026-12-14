package rx.internal.util;

import java.util.concurrent.atomic.AtomicLong;
import rx.Producer;

/* JADX INFO: loaded from: classes8.dex */
public final class BackpressureDrainManager extends AtomicLong implements Producer {
    private static final long serialVersionUID = 2826241102729529449L;
    final BackpressureQueueCallback actual;
    boolean emitting;
    Throwable exception;
    volatile boolean terminated;

    public interface BackpressureQueueCallback {
        boolean accept(Object obj);

        void complete(Throwable th);

        Object peek();

        Object poll();
    }

    public BackpressureDrainManager(BackpressureQueueCallback backpressureQueueCallback) {
        this.actual = backpressureQueueCallback;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0037 A[Catch: all -> 0x0034, TRY_ENTER, TryCatch #1 {all -> 0x0034, blocks: (B:12:0x0015, B:30:0x003d, B:18:0x0022, B:28:0x0037, B:63:0x007f), top: B:80:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x007f A[Catch: all -> 0x0034, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0034, blocks: (B:12:0x0015, B:30:0x003d, B:18:0x0022, B:28:0x0037, B:63:0x007f), top: B:80:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0086 A[LOOP:1: B:14:0x0018->B:66:0x0086, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:87:0x0085 A[SYNTHETIC] */
    public void drain() throws Throwable {
        Object objPoll;
        synchronized (this) {
            try {
                if (this.emitting) {
                    return;
                }
                boolean z6 = true;
                this.emitting = true;
                boolean z7 = this.terminated;
                long j7 = get();
                try {
                    BackpressureQueueCallback backpressureQueueCallback = this.actual;
                    while (true) {
                        int i7 = 0;
                        while (true) {
                            try {
                                if (j7 <= 0 && !z7) {
                                    break;
                                }
                                if (!z7) {
                                    objPoll = backpressureQueueCallback.poll();
                                    if (objPoll != null) {
                                        break;
                                    }
                                    if (backpressureQueueCallback.accept(objPoll)) {
                                        return;
                                    }
                                    j7--;
                                    i7++;
                                } else if (backpressureQueueCallback.peek() != null) {
                                    if (j7 == 0) {
                                        break;
                                    }
                                    objPoll = backpressureQueueCallback.poll();
                                    if (objPoll != null) {
                                        break;
                                    }
                                    if (backpressureQueueCallback.accept(objPoll)) {
                                        return;
                                    }
                                    j7--;
                                    i7++;
                                } else {
                                    backpressureQueueCallback.complete(this.exception);
                                    return;
                                }
                            } catch (Throwable th) {
                                th = th;
                                if (!z6) {
                                    synchronized (this) {
                                        this.emitting = false;
                                    }
                                }
                                throw th;
                            }
                        }
                        try {
                            synchronized (this) {
                                try {
                                    z7 = this.terminated;
                                    boolean z8 = backpressureQueueCallback.peek() != null;
                                    if (get() != Long.MAX_VALUE) {
                                        long jAddAndGet = addAndGet(-i7);
                                        if ((jAddAndGet != 0 && z8) || (z7 && !z8)) {
                                            j7 = jAddAndGet;
                                        }
                                        this.emitting = false;
                                        return;
                                    }
                                    if (!z8 && !z7) {
                                        this.emitting = false;
                                        return;
                                    }
                                    j7 = Long.MAX_VALUE;
                                } catch (Throwable th2) {
                                    th = th2;
                                    throw th;
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    z6 = false;
                }
            } catch (Throwable th5) {
                throw th5;
            }
        }
    }

    public boolean isTerminated() {
        return this.terminated;
    }

    @Override // rx.Producer
    public void request(long j7) throws Throwable {
        boolean z6;
        long j8;
        if (j7 == 0) {
            return;
        }
        while (true) {
            long j9 = get();
            boolean z7 = true;
            z6 = j9 == 0;
            if (j9 == Long.MAX_VALUE) {
                break;
            }
            if (j7 == Long.MAX_VALUE) {
                j8 = j7;
            } else {
                j8 = j9 <= Long.MAX_VALUE - j7 ? j9 + j7 : Long.MAX_VALUE;
                z7 = z6;
            }
            if (compareAndSet(j9, j8)) {
                z6 = z7;
                break;
            }
        }
        if (z6) {
            drain();
        }
    }

    public void terminate() {
        this.terminated = true;
    }

    public void terminateAndDrain() throws Throwable {
        this.terminated = true;
        drain();
    }

    public void terminate(Throwable th) {
        if (this.terminated) {
            return;
        }
        this.exception = th;
        this.terminated = true;
    }

    public void terminateAndDrain(Throwable th) throws Throwable {
        if (this.terminated) {
            return;
        }
        this.exception = th;
        this.terminated = true;
        drain();
    }
}

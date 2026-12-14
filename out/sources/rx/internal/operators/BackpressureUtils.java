package rx.internal.operators;

import java.util.Queue;
import java.util.concurrent.atomic.AtomicLong;
import rx.Subscriber;
import rx.functions.Func1;
import rx.internal.util.UtilityFunctions;

/* JADX INFO: loaded from: classes8.dex */
public final class BackpressureUtils {
    static final long COMPLETED_MASK = Long.MIN_VALUE;
    static final long REQUESTED_MASK = Long.MAX_VALUE;

    private BackpressureUtils() {
        throw new IllegalStateException("No instances!");
    }

    public static long addCap(long j7, long j8) {
        long j9 = j7 + j8;
        if (j9 < 0) {
            return Long.MAX_VALUE;
        }
        return j9;
    }

    public static long getAndAddRequest(AtomicLong atomicLong, long j7) {
        long j8;
        do {
            j8 = atomicLong.get();
        } while (!atomicLong.compareAndSet(j8, addCap(j8, j7)));
        return j8;
    }

    public static long multiplyCap(long j7, long j8) {
        long j9 = j7 * j8;
        if (((j7 | j8) >>> 31) == 0 || j8 == 0 || j9 / j8 == j7) {
            return j9;
        }
        return Long.MAX_VALUE;
    }

    public static <T> void postCompleteDone(AtomicLong atomicLong, Queue<T> queue, Subscriber<? super T> subscriber) {
        postCompleteDone(atomicLong, queue, subscriber, UtilityFunctions.identity());
    }

    static <T, R> void postCompleteDrain(AtomicLong atomicLong, Queue<T> queue, Subscriber<? super R> subscriber, Func1<? super T, ? extends R> func1) {
        long jAddAndGet = atomicLong.get();
        if (jAddAndGet == Long.MAX_VALUE) {
            while (!subscriber.isUnsubscribed()) {
                Object objPoll = queue.poll();
                if (objPoll == null) {
                    subscriber.onCompleted();
                    return;
                }
                subscriber.onNext(func1.call(objPoll));
            }
            return;
        }
        do {
            long j7 = Long.MIN_VALUE;
            while (true) {
                if (j7 == jAddAndGet) {
                    if (j7 == jAddAndGet) {
                        if (subscriber.isUnsubscribed()) {
                            return;
                        }
                        if (queue.isEmpty()) {
                            subscriber.onCompleted();
                            return;
                        }
                    }
                    jAddAndGet = atomicLong.get();
                    if (jAddAndGet == j7) {
                        break;
                    }
                } else {
                    if (subscriber.isUnsubscribed()) {
                        return;
                    }
                    Object objPoll2 = queue.poll();
                    if (objPoll2 == null) {
                        subscriber.onCompleted();
                        return;
                    } else {
                        subscriber.onNext(func1.call(objPoll2));
                        j7++;
                    }
                }
            }
            jAddAndGet = atomicLong.addAndGet(-(j7 & Long.MAX_VALUE));
        } while (jAddAndGet != Long.MIN_VALUE);
    }

    public static <T> boolean postCompleteRequest(AtomicLong atomicLong, long j7, Queue<T> queue, Subscriber<? super T> subscriber) {
        return postCompleteRequest(atomicLong, j7, queue, subscriber, UtilityFunctions.identity());
    }

    public static long produced(AtomicLong atomicLong, long j7) {
        long j8;
        long j9;
        do {
            j8 = atomicLong.get();
            if (j8 == Long.MAX_VALUE) {
                return Long.MAX_VALUE;
            }
            j9 = j8 - j7;
            if (j9 < 0) {
                throw new IllegalStateException("More produced than requested: " + j9);
            }
        } while (!atomicLong.compareAndSet(j8, j9));
        return j9;
    }

    public static boolean validate(long j7) {
        if (j7 >= 0) {
            return j7 != 0;
        }
        throw new IllegalArgumentException("n >= 0 required but it was " + j7);
    }

    public static <T, R> void postCompleteDone(AtomicLong atomicLong, Queue<T> queue, Subscriber<? super R> subscriber, Func1<? super T, ? extends R> func1) {
        long j7;
        do {
            j7 = atomicLong.get();
            if ((j7 & Long.MIN_VALUE) != 0) {
                return;
            }
        } while (!atomicLong.compareAndSet(j7, Long.MIN_VALUE | j7));
        if (j7 != 0) {
            postCompleteDrain(atomicLong, queue, subscriber, func1);
        }
    }

    public static <T, R> boolean postCompleteRequest(AtomicLong atomicLong, long j7, Queue<T> queue, Subscriber<? super R> subscriber, Func1<? super T, ? extends R> func1) {
        long j8;
        long j9;
        if (j7 < 0) {
            throw new IllegalArgumentException("n >= 0 required but it was " + j7);
        }
        if (j7 == 0) {
            return (atomicLong.get() & Long.MIN_VALUE) == 0;
        }
        do {
            j8 = atomicLong.get();
            j9 = j8 & Long.MIN_VALUE;
        } while (!atomicLong.compareAndSet(j8, addCap(Long.MAX_VALUE & j8, j7) | j9));
        if (j8 != Long.MIN_VALUE) {
            return j9 == 0;
        }
        postCompleteDrain(atomicLong, queue, subscriber, func1);
        return false;
    }
}

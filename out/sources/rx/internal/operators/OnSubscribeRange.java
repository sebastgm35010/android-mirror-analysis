package rx.internal.operators;

import java.util.concurrent.atomic.AtomicLong;
import rx.Observable;
import rx.Producer;
import rx.Subscriber;

/* JADX INFO: loaded from: classes8.dex */
public final class OnSubscribeRange implements Observable.OnSubscribe<Integer> {
    private final int endIndex;
    private final int startIndex;

    static final class RangeProducer extends AtomicLong implements Producer {
        private static final long serialVersionUID = 4114392207069098388L;
        private final Subscriber<? super Integer> childSubscriber;
        private long currentIndex;
        private final int endOfRange;

        RangeProducer(Subscriber<? super Integer> subscriber, int i7, int i8) {
            this.childSubscriber = subscriber;
            this.currentIndex = i7;
            this.endOfRange = i8;
        }

        void fastPath() {
            long j7 = ((long) this.endOfRange) + 1;
            Subscriber<? super Integer> subscriber = this.childSubscriber;
            for (long j8 = this.currentIndex; j8 != j7; j8++) {
                if (subscriber.isUnsubscribed()) {
                    return;
                }
                subscriber.onNext(Integer.valueOf((int) j8));
            }
            if (subscriber.isUnsubscribed()) {
                return;
            }
            subscriber.onCompleted();
        }

        @Override // rx.Producer
        public void request(long j7) {
            if (get() == Long.MAX_VALUE) {
                return;
            }
            if (j7 == Long.MAX_VALUE && compareAndSet(0L, Long.MAX_VALUE)) {
                fastPath();
            } else {
                if (j7 <= 0 || BackpressureUtils.getAndAddRequest(this, j7) != 0) {
                    return;
                }
                slowPath(j7);
            }
        }

        void slowPath(long j7) {
            long j8 = ((long) this.endOfRange) + 1;
            long j9 = this.currentIndex;
            Subscriber<? super Integer> subscriber = this.childSubscriber;
            do {
                long j10 = 0;
                while (true) {
                    if (j10 == j7 || j9 == j8) {
                        if (subscriber.isUnsubscribed()) {
                            return;
                        }
                        if (j9 == j8) {
                            subscriber.onCompleted();
                            return;
                        } else {
                            j7 = get();
                            if (j7 == j10) {
                                break;
                            }
                        }
                    } else {
                        if (subscriber.isUnsubscribed()) {
                            return;
                        }
                        subscriber.onNext(Integer.valueOf((int) j9));
                        j9++;
                        j10++;
                    }
                }
                this.currentIndex = j9;
                j7 = addAndGet(-j10);
            } while (j7 != 0);
        }
    }

    public OnSubscribeRange(int i7, int i8) {
        this.startIndex = i7;
        this.endIndex = i8;
    }

    @Override // rx.functions.Action1
    public void call(Subscriber<? super Integer> subscriber) {
        subscriber.setProducer(new RangeProducer(subscriber, this.startIndex, this.endIndex));
    }
}

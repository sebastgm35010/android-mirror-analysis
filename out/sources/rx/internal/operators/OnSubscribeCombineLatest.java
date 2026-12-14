package rx.internal.operators;

import androidx.lifecycle.e;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import rx.Observable;
import rx.Producer;
import rx.Subscriber;
import rx.Subscription;
import rx.exceptions.CompositeException;
import rx.functions.FuncN;
import rx.internal.util.RxRingBuffer;
import rx.internal.util.atomic.SpscLinkedArrayQueue;
import rx.plugins.RxJavaHooks;

/* JADX INFO: loaded from: classes8.dex */
public final class OnSubscribeCombineLatest<T, R> implements Observable.OnSubscribe<R> {
    final int bufferSize;
    final FuncN<? extends R> combiner;
    final boolean delayError;
    final Observable<? extends T>[] sources;
    final Iterable<? extends Observable<? extends T>> sourcesIterable;

    static final class CombinerSubscriber<T, R> extends Subscriber<T> {
        boolean done;
        final int index;
        final LatestCoordinator<T, R> parent;

        public CombinerSubscriber(LatestCoordinator<T, R> latestCoordinator, int i7) {
            this.parent = latestCoordinator;
            this.index = i7;
            request(latestCoordinator.bufferSize);
        }

        @Override // rx.Observer
        public void onCompleted() {
            if (this.done) {
                return;
            }
            this.done = true;
            this.parent.combine(null, this.index);
        }

        @Override // rx.Observer
        public void onError(Throwable th) {
            if (this.done) {
                RxJavaHooks.onError(th);
                return;
            }
            this.parent.onError(th);
            this.done = true;
            this.parent.combine(null, this.index);
        }

        @Override // rx.Observer
        public void onNext(T t6) {
            if (this.done) {
                return;
            }
            this.parent.combine(NotificationLite.next(t6), this.index);
        }

        public void requestMore(long j7) {
            request(j7);
        }
    }

    static final class LatestCoordinator<T, R> extends AtomicInteger implements Producer, Subscription {
        static final Object MISSING = new Object();
        private static final long serialVersionUID = 8567835998786448817L;
        int active;
        final Subscriber<? super R> actual;
        final int bufferSize;
        volatile boolean cancelled;
        final FuncN<? extends R> combiner;
        int complete;
        final boolean delayError;
        volatile boolean done;
        final AtomicReference<Throwable> error;
        final Object[] latest;
        final SpscLinkedArrayQueue<Object> queue;
        final AtomicLong requested;
        final CombinerSubscriber<T, R>[] subscribers;

        public LatestCoordinator(Subscriber<? super R> subscriber, FuncN<? extends R> funcN, int i7, int i8, boolean z6) {
            this.actual = subscriber;
            this.combiner = funcN;
            this.bufferSize = i8;
            this.delayError = z6;
            Object[] objArr = new Object[i7];
            this.latest = objArr;
            Arrays.fill(objArr, MISSING);
            this.subscribers = new CombinerSubscriber[i7];
            this.queue = new SpscLinkedArrayQueue<>(i8);
            this.requested = new AtomicLong();
            this.error = new AtomicReference<>();
        }

        void cancel(Queue<?> queue) {
            queue.clear();
            for (CombinerSubscriber<T, R> combinerSubscriber : this.subscribers) {
                combinerSubscriber.unsubscribe();
            }
        }

        boolean checkTerminated(boolean z6, boolean z7, Subscriber<?> subscriber, Queue<?> queue, boolean z8) {
            if (this.cancelled) {
                cancel(queue);
                return true;
            }
            if (!z6) {
                return false;
            }
            if (z8) {
                if (!z7) {
                    return false;
                }
                Throwable th = this.error.get();
                if (th != null) {
                    subscriber.onError(th);
                } else {
                    subscriber.onCompleted();
                }
                return true;
            }
            Throwable th2 = this.error.get();
            if (th2 != null) {
                cancel(queue);
                subscriber.onError(th2);
                return true;
            }
            if (!z7) {
                return false;
            }
            subscriber.onCompleted();
            return true;
        }

        void combine(Object obj, int i7) {
            boolean z6;
            CombinerSubscriber<T, R> combinerSubscriber = this.subscribers[i7];
            synchronized (this) {
                try {
                    Object[] objArr = this.latest;
                    int length = objArr.length;
                    Object obj2 = objArr[i7];
                    int i8 = this.active;
                    Object obj3 = MISSING;
                    if (obj2 == obj3) {
                        i8++;
                        this.active = i8;
                    }
                    int i9 = this.complete;
                    if (obj == null) {
                        i9++;
                        this.complete = i9;
                    } else {
                        objArr[i7] = NotificationLite.getValue(obj);
                    }
                    z6 = i8 == length;
                    if (i9 == length || (obj == null && obj2 == obj3)) {
                        this.done = true;
                    } else if (obj != null && z6) {
                        this.queue.offer(combinerSubscriber, this.latest.clone());
                    } else if (obj == null && this.error.get() != null && (obj2 == obj3 || !this.delayError)) {
                        this.done = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (z6 || obj == null) {
                drain();
            } else {
                combinerSubscriber.requestMore(1L);
            }
        }

        void drain() {
            long j7;
            if (getAndIncrement() != 0) {
                return;
            }
            SpscLinkedArrayQueue<Object> spscLinkedArrayQueue = this.queue;
            Subscriber<? super R> subscriber = this.actual;
            boolean z6 = this.delayError;
            AtomicLong atomicLong = this.requested;
            int iAddAndGet = 1;
            while (!checkTerminated(this.done, spscLinkedArrayQueue.isEmpty(), subscriber, spscLinkedArrayQueue, z6)) {
                long j8 = atomicLong.get();
                long j9 = 0;
                while (true) {
                    if (j9 == j8) {
                        j7 = j9;
                        break;
                    }
                    boolean z7 = this.done;
                    CombinerSubscriber combinerSubscriber = (CombinerSubscriber) spscLinkedArrayQueue.peek();
                    boolean z8 = combinerSubscriber == null;
                    long j10 = j9;
                    if (checkTerminated(z7, z8, subscriber, spscLinkedArrayQueue, z6)) {
                        return;
                    }
                    if (z8) {
                        j7 = j10;
                        break;
                    }
                    spscLinkedArrayQueue.poll();
                    Object[] objArr = (Object[]) spscLinkedArrayQueue.poll();
                    if (objArr == null) {
                        this.cancelled = true;
                        cancel(spscLinkedArrayQueue);
                        subscriber.onError(new IllegalStateException("Broken queue?! Sender received but not the array."));
                        return;
                    }
                    try {
                        subscriber.onNext(this.combiner.call(objArr));
                        combinerSubscriber.requestMore(1L);
                        j9 = j10 + 1;
                    } catch (Throwable th) {
                        this.cancelled = true;
                        cancel(spscLinkedArrayQueue);
                        subscriber.onError(th);
                        return;
                    }
                }
                if (j7 != 0 && j8 != Long.MAX_VALUE) {
                    BackpressureUtils.produced(atomicLong, j7);
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        @Override // rx.Subscription
        public boolean isUnsubscribed() {
            return this.cancelled;
        }

        void onError(Throwable th) {
            Throwable th2;
            Throwable compositeException;
            AtomicReference<Throwable> atomicReference = this.error;
            do {
                th2 = atomicReference.get();
                if (th2 == null) {
                    compositeException = th;
                } else if (th2 instanceof CompositeException) {
                    ArrayList arrayList = new ArrayList(((CompositeException) th2).getExceptions());
                    arrayList.add(th);
                    compositeException = new CompositeException(arrayList);
                } else {
                    compositeException = new CompositeException(Arrays.asList(th2, th));
                }
            } while (!e.a(atomicReference, th2, compositeException));
        }

        @Override // rx.Producer
        public void request(long j7) {
            if (j7 < 0) {
                throw new IllegalArgumentException("n >= required but it was " + j7);
            }
            if (j7 != 0) {
                BackpressureUtils.getAndAddRequest(this.requested, j7);
                drain();
            }
        }

        public void subscribe(Observable<? extends T>[] observableArr) {
            CombinerSubscriber<T, R>[] combinerSubscriberArr = this.subscribers;
            int length = combinerSubscriberArr.length;
            for (int i7 = 0; i7 < length; i7++) {
                combinerSubscriberArr[i7] = new CombinerSubscriber<>(this, i7);
            }
            lazySet(0);
            this.actual.add(this);
            this.actual.setProducer(this);
            for (int i8 = 0; i8 < length && !this.cancelled; i8++) {
                observableArr[i8].subscribe((Subscriber<? super Object>) combinerSubscriberArr[i8]);
            }
        }

        @Override // rx.Subscription
        public void unsubscribe() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            if (getAndIncrement() == 0) {
                cancel(this.queue);
            }
        }
    }

    public OnSubscribeCombineLatest(Iterable<? extends Observable<? extends T>> iterable, FuncN<? extends R> funcN) {
        this(null, iterable, funcN, RxRingBuffer.SIZE, false);
    }

    public OnSubscribeCombineLatest(Observable<? extends T>[] observableArr, Iterable<? extends Observable<? extends T>> iterable, FuncN<? extends R> funcN, int i7, boolean z6) {
        this.sources = observableArr;
        this.sourcesIterable = iterable;
        this.combiner = funcN;
        this.bufferSize = i7;
        this.delayError = z6;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004a  */
    /* JADX WARN: Code duplicated, block: B:20:0x004e  */
    @Override // rx.functions.Action1
    public void call(Subscriber<? super R> subscriber) {
        int length;
        int i7;
        Observable<? extends T>[] observableArr = this.sources;
        if (observableArr == null) {
            Iterable<? extends Observable<? extends T>> iterable = this.sourcesIterable;
            if (iterable instanceof List) {
                List list = (List) iterable;
                observableArr = (Observable[]) list.toArray(new Observable[list.size()]);
                length = observableArr.length;
            } else {
                Observable<? extends T>[] observableArr2 = new Observable[8];
                int i8 = 0;
                for (Observable<? extends T> observable : iterable) {
                    if (i8 == observableArr2.length) {
                        Observable<? extends T>[] observableArr3 = new Observable[(i8 >> 2) + i8];
                        System.arraycopy(observableArr2, 0, observableArr3, 0, i8);
                        observableArr2 = observableArr3;
                    }
                    observableArr2[i8] = observable;
                    i8++;
                }
                observableArr = observableArr2;
                i7 = i8;
            }
            if (i7 == 0) {
                subscriber.onCompleted();
            } else {
                new LatestCoordinator(subscriber, this.combiner, i7, this.bufferSize, this.delayError).subscribe(observableArr);
            }
        }
        length = observableArr.length;
        i7 = length;
        if (i7 == 0) {
            subscriber.onCompleted();
        } else {
            new LatestCoordinator(subscriber, this.combiner, i7, this.bufferSize, this.delayError).subscribe(observableArr);
        }
    }
}

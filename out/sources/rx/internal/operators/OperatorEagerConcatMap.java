package rx.internal.operators;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import rx.Observable;
import rx.Producer;
import rx.Subscriber;
import rx.Subscription;
import rx.exceptions.Exceptions;
import rx.functions.Action0;
import rx.functions.Func1;
import rx.internal.util.atomic.SpscAtomicArrayQueue;
import rx.internal.util.unsafe.SpscArrayQueue;
import rx.internal.util.unsafe.UnsafeAccess;
import rx.subscriptions.Subscriptions;

/* JADX INFO: loaded from: classes8.dex */
public final class OperatorEagerConcatMap<T, R> implements Observable.Operator<R, T> {
    final int bufferSize;
    final Func1<? super T, ? extends Observable<? extends R>> mapper;
    private final int maxConcurrent;

    static final class EagerInnerSubscriber<T> extends Subscriber<T> {
        volatile boolean done;
        Throwable error;
        final EagerOuterSubscriber<?, T> parent;
        final Queue<Object> queue;

        public EagerInnerSubscriber(EagerOuterSubscriber<?, T> eagerOuterSubscriber, int i7) {
            this.parent = eagerOuterSubscriber;
            this.queue = UnsafeAccess.isUnsafeAvailable() ? new SpscArrayQueue<>(i7) : new SpscAtomicArrayQueue<>(i7);
            request(i7);
        }

        @Override // rx.Observer
        public void onCompleted() {
            this.done = true;
            this.parent.drain();
        }

        @Override // rx.Observer
        public void onError(Throwable th) {
            this.error = th;
            this.done = true;
            this.parent.drain();
        }

        @Override // rx.Observer
        public void onNext(T t6) {
            this.queue.offer(NotificationLite.next(t6));
            this.parent.drain();
        }

        void requestMore(long j7) {
            request(j7);
        }
    }

    static final class EagerOuterProducer extends AtomicLong implements Producer {
        private static final long serialVersionUID = -657299606803478389L;
        final EagerOuterSubscriber<?, ?> parent;

        public EagerOuterProducer(EagerOuterSubscriber<?, ?> eagerOuterSubscriber) {
            this.parent = eagerOuterSubscriber;
        }

        @Override // rx.Producer
        public void request(long j7) {
            if (j7 < 0) {
                throw new IllegalStateException("n >= 0 required but it was " + j7);
            }
            if (j7 > 0) {
                BackpressureUtils.getAndAddRequest(this, j7);
                this.parent.drain();
            }
        }
    }

    static final class EagerOuterSubscriber<T, R> extends Subscriber<T> {
        final Subscriber<? super R> actual;
        final int bufferSize;
        volatile boolean cancelled;
        volatile boolean done;
        Throwable error;
        final Func1<? super T, ? extends Observable<? extends R>> mapper;
        private EagerOuterProducer sharedProducer;
        final Queue<EagerInnerSubscriber<R>> subscribers = new LinkedList();
        final AtomicInteger wip = new AtomicInteger();

        public EagerOuterSubscriber(Func1<? super T, ? extends Observable<? extends R>> func1, int i7, int i8, Subscriber<? super R> subscriber) {
            this.mapper = func1;
            this.bufferSize = i7;
            this.actual = subscriber;
            request(i8 == Integer.MAX_VALUE ? Long.MAX_VALUE : i8);
        }

        void cleanup() {
            ArrayList arrayList;
            synchronized (this.subscribers) {
                arrayList = new ArrayList(this.subscribers);
                this.subscribers.clear();
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((Subscription) it.next()).unsubscribe();
            }
        }

        /* JADX WARN: Code duplicated, block: B:47:0x007e  */
        void drain() {
            EagerInnerSubscriber<R> eagerInnerSubscriberPeek;
            int i7;
            if (this.wip.getAndIncrement() != 0) {
                return;
            }
            EagerOuterProducer eagerOuterProducer = this.sharedProducer;
            Subscriber<? super R> subscriber = this.actual;
            int iAddAndGet = 1;
            while (!this.cancelled) {
                boolean z6 = this.done;
                synchronized (this.subscribers) {
                    eagerInnerSubscriberPeek = this.subscribers.peek();
                }
                boolean z7 = false;
                boolean z8 = eagerInnerSubscriberPeek == null;
                if (z6) {
                    Throwable th = this.error;
                    if (th != null) {
                        cleanup();
                        subscriber.onError(th);
                        return;
                    } else if (z8) {
                        subscriber.onCompleted();
                        return;
                    }
                }
                if (z8) {
                    i7 = iAddAndGet;
                } else {
                    long j7 = eagerOuterProducer.get();
                    Queue<Object> queue = eagerInnerSubscriberPeek.queue;
                    long j8 = 0;
                    while (true) {
                        boolean z9 = eagerInnerSubscriberPeek.done;
                        Object objPeek = queue.peek();
                        i7 = iAddAndGet;
                        boolean z10 = objPeek == null;
                        if (!z9) {
                            if (!z10 || j7 == j8) {
                                break;
                            }
                            queue.poll();
                            try {
                                subscriber.onNext((Object) NotificationLite.getValue(objPeek));
                                j8++;
                                iAddAndGet = i7;
                            } catch (Throwable th2) {
                                Exceptions.throwOrReport(th2, subscriber, objPeek);
                                return;
                            }
                        } else {
                            Throwable th3 = eagerInnerSubscriberPeek.error;
                            if (th3 != null) {
                                cleanup();
                                subscriber.onError(th3);
                                return;
                            }
                            if (z10) {
                                synchronized (this.subscribers) {
                                    this.subscribers.poll();
                                }
                                eagerInnerSubscriberPeek.unsubscribe();
                                request(1L);
                                z7 = true;
                                break;
                            }
                            if (!z10) {
                                break;
                            }
                            queue.poll();
                            subscriber.onNext((Object) NotificationLite.getValue(objPeek));
                            j8++;
                            iAddAndGet = i7;
                        }
                    }
                    if (j8 != 0) {
                        if (j7 != Long.MAX_VALUE) {
                            BackpressureUtils.produced(eagerOuterProducer, j8);
                        }
                        if (!z7) {
                            eagerInnerSubscriberPeek.requestMore(j8);
                        }
                    }
                    if (z7) {
                        iAddAndGet = i7;
                    }
                }
                iAddAndGet = this.wip.addAndGet(-i7);
                if (iAddAndGet == 0) {
                    return;
                }
            }
            cleanup();
        }

        void init() {
            this.sharedProducer = new EagerOuterProducer(this);
            add(Subscriptions.create(new Action0() { // from class: rx.internal.operators.OperatorEagerConcatMap.EagerOuterSubscriber.1
                @Override // rx.functions.Action0
                public void call() {
                    EagerOuterSubscriber.this.cancelled = true;
                    if (EagerOuterSubscriber.this.wip.getAndIncrement() == 0) {
                        EagerOuterSubscriber.this.cleanup();
                    }
                }
            }));
            this.actual.add(this);
            this.actual.setProducer(this.sharedProducer);
        }

        @Override // rx.Observer
        public void onCompleted() {
            this.done = true;
            drain();
        }

        @Override // rx.Observer
        public void onError(Throwable th) {
            this.error = th;
            this.done = true;
            drain();
        }

        @Override // rx.Observer
        public void onNext(T t6) {
            try {
                Observable<? extends R> observableCall = this.mapper.call(t6);
                if (this.cancelled) {
                    return;
                }
                EagerInnerSubscriber<R> eagerInnerSubscriber = new EagerInnerSubscriber<>(this, this.bufferSize);
                synchronized (this.subscribers) {
                    try {
                        if (this.cancelled) {
                            return;
                        }
                        this.subscribers.add(eagerInnerSubscriber);
                        if (this.cancelled) {
                            return;
                        }
                        observableCall.unsafeSubscribe(eagerInnerSubscriber);
                        drain();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                Exceptions.throwOrReport(th2, this.actual, t6);
            }
        }
    }

    public OperatorEagerConcatMap(Func1<? super T, ? extends Observable<? extends R>> func1, int i7, int i8) {
        this.mapper = func1;
        this.bufferSize = i7;
        this.maxConcurrent = i8;
    }

    @Override // rx.functions.Func1
    public Subscriber<? super T> call(Subscriber<? super R> subscriber) {
        EagerOuterSubscriber eagerOuterSubscriber = new EagerOuterSubscriber(this.mapper, this.bufferSize, this.maxConcurrent, subscriber);
        eagerOuterSubscriber.init();
        return eagerOuterSubscriber;
    }
}

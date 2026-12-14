package rx.subjects;

import a2.d;
import androidx.lifecycle.e;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import rx.Observable;
import rx.Observer;
import rx.Producer;
import rx.Subscriber;
import rx.Subscription;
import rx.exceptions.Exceptions;
import rx.exceptions.OnErrorThrowable;
import rx.functions.Action0;
import rx.internal.operators.BackpressureUtils;
import rx.internal.operators.NotificationLite;
import rx.internal.util.atomic.SpscLinkedAtomicQueue;
import rx.internal.util.atomic.SpscUnboundedAtomicArrayQueue;
import rx.internal.util.unsafe.SpscLinkedQueue;
import rx.internal.util.unsafe.SpscUnboundedArrayQueue;
import rx.internal.util.unsafe.UnsafeAccess;

/* JADX INFO: loaded from: classes8.dex */
public final class UnicastSubject<T> extends Subject<T, T> {
    final State<T> state;

    static final class State<T> extends AtomicLong implements Producer, Observer<T>, Observable.OnSubscribe<T>, Subscription {
        private static final long serialVersionUID = -9044104859202255786L;
        volatile boolean caughtUp;
        final boolean delayError;
        volatile boolean done;
        boolean emitting;
        Throwable error;
        boolean missed;
        final Queue<Object> queue;
        final AtomicReference<Subscriber<? super T>> subscriber = new AtomicReference<>();
        final AtomicReference<Action0> terminateOnce;

        public State(int i7, boolean z6, Action0 action0) {
            Queue<Object> spscLinkedQueue;
            this.terminateOnce = action0 != null ? new AtomicReference<>(action0) : null;
            this.delayError = z6;
            if (i7 > 1) {
                spscLinkedQueue = UnsafeAccess.isUnsafeAvailable() ? new SpscUnboundedArrayQueue<>(i7) : new SpscUnboundedAtomicArrayQueue<>(i7);
            } else {
                spscLinkedQueue = UnsafeAccess.isUnsafeAvailable() ? new SpscLinkedQueue<>() : new SpscLinkedAtomicQueue<>();
            }
            this.queue = spscLinkedQueue;
        }

        boolean checkTerminated(boolean z6, boolean z7, boolean z8, Subscriber<? super T> subscriber) {
            if (subscriber.isUnsubscribed()) {
                this.queue.clear();
                return true;
            }
            if (!z6) {
                return false;
            }
            Throwable th = this.error;
            if (th != null && !z8) {
                this.queue.clear();
                subscriber.onError(th);
                return true;
            }
            if (!z7) {
                return false;
            }
            if (th != null) {
                subscriber.onError(th);
            } else {
                subscriber.onCompleted();
            }
            return true;
        }

        void doTerminate() {
            Action0 action0;
            AtomicReference<Action0> atomicReference = this.terminateOnce;
            if (atomicReference == null || (action0 = atomicReference.get()) == null || !e.a(atomicReference, action0, null)) {
                return;
            }
            action0.call();
        }

        @Override // rx.Subscription
        public boolean isUnsubscribed() {
            return this.done;
        }

        @Override // rx.Observer
        public void onCompleted() {
            boolean z6;
            if (this.done) {
                return;
            }
            doTerminate();
            this.done = true;
            if (!this.caughtUp) {
                synchronized (this) {
                    z6 = true ^ this.caughtUp;
                }
                if (z6) {
                    replay();
                    return;
                }
            }
            this.subscriber.get().onCompleted();
        }

        @Override // rx.Observer
        public void onError(Throwable th) {
            boolean z6;
            if (this.done) {
                return;
            }
            doTerminate();
            this.error = th;
            this.done = true;
            if (!this.caughtUp) {
                synchronized (this) {
                    z6 = true ^ this.caughtUp;
                }
                if (z6) {
                    replay();
                    return;
                }
            }
            this.subscriber.get().onError(th);
        }

        @Override // rx.Observer
        public void onNext(T t6) {
            boolean z6;
            if (this.done) {
                return;
            }
            if (!this.caughtUp) {
                synchronized (this) {
                    try {
                        if (this.caughtUp) {
                            z6 = false;
                        } else {
                            this.queue.offer(NotificationLite.next(t6));
                            z6 = true;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (z6) {
                    replay();
                    return;
                }
            }
            Subscriber<? super T> subscriber = this.subscriber.get();
            try {
                subscriber.onNext(t6);
            } catch (Throwable th2) {
                Exceptions.throwOrReport(th2, subscriber, t6);
            }
        }

        void replay() {
            boolean z6;
            synchronized (this) {
                try {
                    if (this.emitting) {
                        this.missed = true;
                        return;
                    }
                    this.emitting = true;
                    Queue<Object> queue = this.queue;
                    boolean z7 = this.delayError;
                    while (true) {
                        Subscriber<? super T> subscriber = this.subscriber.get();
                        if (subscriber == null) {
                            z6 = false;
                        } else {
                            if (checkTerminated(this.done, queue.isEmpty(), z7, subscriber)) {
                                return;
                            }
                            long j7 = get();
                            z6 = j7 == Long.MAX_VALUE;
                            long j8 = 0;
                            while (j7 != 0) {
                                boolean z8 = this.done;
                                Object objPoll = queue.poll();
                                boolean z9 = objPoll == null;
                                if (checkTerminated(z8, z9, z7, subscriber)) {
                                    return;
                                }
                                if (z9) {
                                    break;
                                }
                                d dVar = (Object) NotificationLite.getValue(objPoll);
                                try {
                                    subscriber.onNext(dVar);
                                    j7--;
                                    j8++;
                                } catch (Throwable th) {
                                    queue.clear();
                                    Exceptions.throwIfFatal(th);
                                    subscriber.onError(OnErrorThrowable.addValueAsLastCause(th, dVar));
                                    return;
                                }
                            }
                            if (!z6 && j8 != 0) {
                                addAndGet(-j8);
                            }
                        }
                        synchronized (this) {
                            try {
                                if (!this.missed) {
                                    if (z6 && queue.isEmpty()) {
                                        this.caughtUp = true;
                                    }
                                    this.emitting = false;
                                    return;
                                }
                                this.missed = false;
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }

        @Override // rx.Producer
        public void request(long j7) {
            if (j7 < 0) {
                throw new IllegalArgumentException("n >= 0 required");
            }
            if (j7 > 0) {
                BackpressureUtils.getAndAddRequest(this, j7);
                replay();
            } else if (this.done) {
                replay();
            }
        }

        @Override // rx.Subscription
        public void unsubscribe() {
            doTerminate();
            this.done = true;
            synchronized (this) {
                try {
                    if (this.emitting) {
                        return;
                    }
                    this.emitting = true;
                    this.queue.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // rx.functions.Action1
        public void call(Subscriber<? super T> subscriber) {
            if (!e.a(this.subscriber, null, subscriber)) {
                subscriber.onError(new IllegalStateException("Only a single subscriber is allowed"));
            } else {
                subscriber.add(this);
                subscriber.setProducer(this);
            }
        }
    }

    private UnicastSubject(State<T> state) {
        super(state);
        this.state = state;
    }

    public static <T> UnicastSubject<T> create() {
        return create(16);
    }

    @Override // rx.subjects.Subject
    public boolean hasObservers() {
        return this.state.subscriber.get() != null;
    }

    @Override // rx.Observer
    public void onCompleted() {
        this.state.onCompleted();
    }

    @Override // rx.Observer
    public void onError(Throwable th) {
        this.state.onError(th);
    }

    @Override // rx.Observer
    public void onNext(T t6) {
        this.state.onNext(t6);
    }

    public static <T> UnicastSubject<T> create(int i7) {
        return new UnicastSubject<>(new State(i7, false, null));
    }

    public static <T> UnicastSubject<T> create(boolean z6) {
        return new UnicastSubject<>(new State(16, z6, null));
    }

    public static <T> UnicastSubject<T> create(int i7, Action0 action0) {
        return new UnicastSubject<>(new State(i7, false, action0));
    }

    public static <T> UnicastSubject<T> create(int i7, Action0 action0, boolean z6) {
        return new UnicastSubject<>(new State(i7, z6, action0));
    }
}

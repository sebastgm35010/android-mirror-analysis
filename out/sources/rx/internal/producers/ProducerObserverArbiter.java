package rx.internal.producers;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import rx.Observer;
import rx.Producer;
import rx.Subscriber;
import rx.exceptions.Exceptions;
import rx.internal.operators.BackpressureUtils;

/* JADX INFO: loaded from: classes8.dex */
public final class ProducerObserverArbiter<T> implements Producer, Observer<T> {
    static final Producer NULL_PRODUCER = new Producer() { // from class: rx.internal.producers.ProducerObserverArbiter.1
        @Override // rx.Producer
        public void request(long j7) {
        }
    };
    final Subscriber<? super T> child;
    Producer currentProducer;
    boolean emitting;
    volatile boolean hasError;
    Producer missedProducer;
    long missedRequested;
    Object missedTerminal;
    List<T> queue;
    long requested;

    public ProducerObserverArbiter(Subscriber<? super T> subscriber) {
        this.child = subscriber;
    }

    void emitLoop() {
        long j7;
        Producer producer;
        Object obj;
        List<T> list;
        boolean z6;
        boolean z7;
        long size;
        Subscriber<? super T> subscriber = this.child;
        Producer producer2 = null;
        long jAddCap = 0;
        while (true) {
            synchronized (this) {
                try {
                    j7 = this.missedRequested;
                    producer = this.missedProducer;
                    obj = this.missedTerminal;
                    list = this.queue;
                    z6 = true;
                    if (j7 == 0 && producer == null && list == null && obj == null) {
                        this.emitting = false;
                        z7 = true;
                    } else {
                        this.missedRequested = 0L;
                        this.missedProducer = null;
                        this.queue = null;
                        this.missedTerminal = null;
                        z7 = false;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (z7) {
                if (jAddCap == 0 || producer2 == null) {
                    return;
                }
                producer2.request(jAddCap);
                return;
            }
            if (list != null && !list.isEmpty()) {
                z6 = false;
            }
            if (obj != null) {
                if (obj != Boolean.TRUE) {
                    subscriber.onError((Throwable) obj);
                    return;
                } else if (z6) {
                    subscriber.onCompleted();
                    return;
                }
            }
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        T next = it.next();
                        if (subscriber.isUnsubscribed()) {
                            return;
                        }
                        if (this.hasError) {
                            continue;
                        } else {
                            try {
                                subscriber.onNext(next);
                            } catch (Throwable th2) {
                                Exceptions.throwOrReport(th2, subscriber, next);
                                return;
                            }
                        }
                    } else {
                        size = list.size();
                    }
                }
            } else {
                size = 0;
            }
            long j8 = this.requested;
            if (j8 != Long.MAX_VALUE) {
                if (j7 != 0) {
                    j8 += j7;
                    if (j8 < 0) {
                        j8 = Long.MAX_VALUE;
                    }
                }
                if (size != 0 && j8 != Long.MAX_VALUE) {
                    j8 -= size;
                    if (j8 < 0) {
                        throw new IllegalStateException("More produced than requested");
                    }
                }
                this.requested = j8;
            }
            if (producer == null) {
                producer = this.currentProducer;
                if (producer != null && j7 != 0) {
                    jAddCap = BackpressureUtils.addCap(jAddCap, j7);
                    producer2 = producer;
                }
            } else if (producer == NULL_PRODUCER) {
                this.currentProducer = null;
            } else {
                this.currentProducer = producer;
                if (j8 != 0) {
                    jAddCap = BackpressureUtils.addCap(jAddCap, j8);
                    producer2 = producer;
                }
            }
        }
    }

    @Override // rx.Observer
    public void onCompleted() {
        synchronized (this) {
            try {
                if (this.emitting) {
                    this.missedTerminal = Boolean.TRUE;
                } else {
                    this.emitting = true;
                    this.child.onCompleted();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // rx.Observer
    public void onError(Throwable th) {
        boolean z6;
        synchronized (this) {
            try {
                if (this.emitting) {
                    this.missedTerminal = th;
                    z6 = false;
                } else {
                    this.emitting = true;
                    z6 = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z6) {
            this.child.onError(th);
        } else {
            this.hasError = true;
        }
    }

    @Override // rx.Observer
    public void onNext(T t6) {
        synchronized (this) {
            try {
                if (this.emitting) {
                    List arrayList = this.queue;
                    if (arrayList == null) {
                        arrayList = new ArrayList(4);
                        this.queue = arrayList;
                    }
                    arrayList.add(t6);
                    return;
                }
                this.emitting = true;
                try {
                    this.child.onNext(t6);
                    long j7 = this.requested;
                    if (j7 != Long.MAX_VALUE) {
                        this.requested = j7 - 1;
                    }
                    emitLoop();
                } catch (Throwable th) {
                    synchronized (this) {
                        this.emitting = false;
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // rx.Producer
    public void request(long j7) {
        if (j7 < 0) {
            throw new IllegalArgumentException("n >= 0 required");
        }
        if (j7 == 0) {
            return;
        }
        synchronized (this) {
            try {
                if (this.emitting) {
                    this.missedRequested += j7;
                    return;
                }
                this.emitting = true;
                Producer producer = this.currentProducer;
                try {
                    long j8 = this.requested + j7;
                    if (j8 < 0) {
                        j8 = Long.MAX_VALUE;
                    }
                    this.requested = j8;
                    emitLoop();
                    if (producer != null) {
                        producer.request(j7);
                    }
                } catch (Throwable th) {
                    synchronized (this) {
                        this.emitting = false;
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void setProducer(Producer producer) {
        synchronized (this) {
            try {
                if (this.emitting) {
                    if (producer == null) {
                        producer = NULL_PRODUCER;
                    }
                    this.missedProducer = producer;
                    return;
                }
                this.emitting = true;
                this.currentProducer = producer;
                long j7 = this.requested;
                try {
                    emitLoop();
                    if (producer == null || j7 == 0) {
                        return;
                    }
                    producer.request(j7);
                } catch (Throwable th) {
                    synchronized (this) {
                        this.emitting = false;
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}

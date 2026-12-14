package rx.observers;

import rx.Observer;
import rx.exceptions.Exceptions;
import rx.exceptions.OnErrorThrowable;
import rx.internal.operators.NotificationLite;

/* JADX INFO: loaded from: classes8.dex */
public class SerializedObserver<T> implements Observer<T> {
    private final Observer<? super T> actual;
    private boolean emitting;
    private FastList queue;
    private volatile boolean terminated;

    static final class FastList {
        Object[] array;
        int size;

        FastList() {
        }

        public void add(Object obj) {
            int i7 = this.size;
            Object[] objArr = this.array;
            if (objArr == null) {
                objArr = new Object[16];
                this.array = objArr;
            } else if (i7 == objArr.length) {
                Object[] objArr2 = new Object[(i7 >> 2) + i7];
                System.arraycopy(objArr, 0, objArr2, 0, i7);
                this.array = objArr2;
                objArr = objArr2;
            }
            objArr[i7] = obj;
            this.size = i7 + 1;
        }
    }

    public SerializedObserver(Observer<? super T> observer) {
        this.actual = observer;
    }

    @Override // rx.Observer
    public void onCompleted() {
        if (this.terminated) {
            return;
        }
        synchronized (this) {
            try {
                if (this.terminated) {
                    return;
                }
                this.terminated = true;
                if (!this.emitting) {
                    this.emitting = true;
                    this.actual.onCompleted();
                    return;
                }
                FastList fastList = this.queue;
                if (fastList == null) {
                    fastList = new FastList();
                    this.queue = fastList;
                }
                fastList.add(NotificationLite.completed());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // rx.Observer
    public void onError(Throwable th) {
        Exceptions.throwIfFatal(th);
        if (this.terminated) {
            return;
        }
        synchronized (this) {
            try {
                if (this.terminated) {
                    return;
                }
                this.terminated = true;
                if (!this.emitting) {
                    this.emitting = true;
                    this.actual.onError(th);
                    return;
                }
                FastList fastList = this.queue;
                if (fastList == null) {
                    fastList = new FastList();
                    this.queue = fastList;
                }
                fastList.add(NotificationLite.error(th));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // rx.Observer
    public void onNext(T t6) {
        if (this.terminated) {
            return;
        }
        synchronized (this) {
            try {
                if (this.terminated) {
                    return;
                }
                if (this.emitting) {
                    FastList fastList = this.queue;
                    if (fastList == null) {
                        fastList = new FastList();
                        this.queue = fastList;
                    }
                    fastList.add(NotificationLite.next(t6));
                    return;
                }
                this.emitting = true;
                try {
                    this.actual.onNext(t6);
                    while (true) {
                        synchronized (this) {
                            try {
                                FastList fastList2 = this.queue;
                                if (fastList2 == null) {
                                    this.emitting = false;
                                    return;
                                }
                                this.queue = null;
                                for (Object obj : fastList2.array) {
                                    if (obj == null) {
                                        break;
                                    }
                                    try {
                                        if (NotificationLite.accept(this.actual, obj)) {
                                            this.terminated = true;
                                            return;
                                        }
                                    } catch (Throwable th) {
                                        this.terminated = true;
                                        Exceptions.throwIfFatal(th);
                                        this.actual.onError(OnErrorThrowable.addValueAsLastCause(th, t6));
                                        return;
                                    }
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                } catch (Throwable th3) {
                    this.terminated = true;
                    Exceptions.throwOrReport(th3, this.actual, t6);
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }
}

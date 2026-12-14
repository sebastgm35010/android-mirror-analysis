package rx.observers;

import rx.Observer;
import rx.Subscriber;

/* JADX INFO: loaded from: classes8.dex */
public class SerializedSubscriber<T> extends Subscriber<T> {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Observer<T> f60138s;

    public SerializedSubscriber(Subscriber<? super T> subscriber) {
        this(subscriber, true);
    }

    @Override // rx.Observer
    public void onCompleted() {
        this.f60138s.onCompleted();
    }

    @Override // rx.Observer
    public void onError(Throwable th) {
        this.f60138s.onError(th);
    }

    @Override // rx.Observer
    public void onNext(T t6) {
        this.f60138s.onNext(t6);
    }

    public SerializedSubscriber(Subscriber<? super T> subscriber, boolean z6) {
        super(subscriber, z6);
        this.f60138s = new SerializedObserver(subscriber);
    }
}

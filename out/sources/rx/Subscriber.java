package rx;

import rx.internal.util.SubscriptionList;

/* JADX INFO: loaded from: classes8.dex */
public abstract class Subscriber<T> implements Observer<T>, Subscription {
    private static final long NOT_SET = Long.MIN_VALUE;
    private Producer producer;
    private long requested;
    private final Subscriber<?> subscriber;
    private final SubscriptionList subscriptions;

    protected Subscriber() {
        this(null, false);
    }

    private void addToRequested(long j7) {
        long j8 = this.requested;
        if (j8 == Long.MIN_VALUE) {
            this.requested = j7;
            return;
        }
        long j9 = j8 + j7;
        if (j9 < 0) {
            this.requested = Long.MAX_VALUE;
        } else {
            this.requested = j9;
        }
    }

    public final void add(Subscription subscription) {
        this.subscriptions.add(subscription);
    }

    @Override // rx.Subscription
    public final boolean isUnsubscribed() {
        return this.subscriptions.isUnsubscribed();
    }

    public void onStart() {
    }

    protected final void request(long j7) {
        if (j7 < 0) {
            throw new IllegalArgumentException("number requested cannot be negative: " + j7);
        }
        synchronized (this) {
            Producer producer = this.producer;
            if (producer != null) {
                producer.request(j7);
            } else {
                addToRequested(j7);
            }
        }
    }

    public void setProducer(Producer producer) {
        long j7;
        Subscriber<?> subscriber;
        boolean z6;
        synchronized (this) {
            j7 = this.requested;
            this.producer = producer;
            subscriber = this.subscriber;
            z6 = subscriber != null && j7 == Long.MIN_VALUE;
        }
        if (z6) {
            subscriber.setProducer(producer);
        } else if (j7 == Long.MIN_VALUE) {
            producer.request(Long.MAX_VALUE);
        } else {
            producer.request(j7);
        }
    }

    @Override // rx.Subscription
    public final void unsubscribe() {
        this.subscriptions.unsubscribe();
    }

    protected Subscriber(Subscriber<?> subscriber) {
        this(subscriber, true);
    }

    protected Subscriber(Subscriber<?> subscriber, boolean z6) {
        this.requested = Long.MIN_VALUE;
        this.subscriber = subscriber;
        this.subscriptions = (!z6 || subscriber == null) ? new SubscriptionList() : subscriber.subscriptions;
    }
}

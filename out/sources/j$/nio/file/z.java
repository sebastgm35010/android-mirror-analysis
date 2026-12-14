package j$.nio.file;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class z implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Consumer f48136b;

    public /* synthetic */ z(Consumer consumer, int i7) {
        this.f48135a = i7;
        this.f48136b = consumer;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i7 = this.f48135a;
        Consumer consumer = this.f48136b;
        switch (i7) {
            case 0:
                consumer.accept(AbstractC0878l.b(obj));
                break;
            default:
                consumer.accept(AbstractC0878l.b(obj));
                break;
        }
    }
}

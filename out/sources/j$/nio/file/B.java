package j$.nio.file;

import java.util.Iterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final class B implements Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Iterable f48050a;

    public B(Iterable iterable) {
        this.f48050a = iterable;
    }

    @Override // java.lang.Iterable
    public final void forEach(Consumer consumer) {
        this.f48050a.forEach(new z(consumer, 1));
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C(this.f48050a.iterator());
    }
}

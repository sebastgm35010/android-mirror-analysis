package j$.nio.file;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class C implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Iterator f48051a;

    public C(Iterator it) {
        this.f48051a = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f48051a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return AbstractC0878l.b(this.f48051a.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f48051a.remove();
    }
}

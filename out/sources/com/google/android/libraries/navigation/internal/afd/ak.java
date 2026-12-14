package com.google.android.libraries.navigation.internal.afd;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ak extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f20115b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected int f20116c;

    protected ak(int i7) {
        this.f20115b = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.afd.b, com.google.android.libraries.navigation.internal.afd.aj
    public void b(ag agVar) {
        while (true) {
            int i7 = this.f20115b;
            if (i7 >= j()) {
                return;
            }
            this.f20115b = i7 + 1;
            this.f20116c = i7;
            agVar.d(k(i7));
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afd.aj
    public short d() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i7 = this.f20115b;
        this.f20115b = i7 + 1;
        this.f20116c = i7;
        return k(i7);
    }

    @Override // com.google.android.libraries.navigation.internal.afd.b, java.util.PrimitiveIterator
    public /* bridge */ /* synthetic */ void forEachRemaining(Object obj) {
        b((ag) obj);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f20115b < j();
    }

    protected abstract int j();

    protected abstract short k(int i7);

    protected abstract void m(int i7);

    @Override // java.util.Iterator
    public final void remove() {
        int i7 = this.f20116c;
        if (i7 == -1) {
            throw new IllegalStateException();
        }
        m(i7);
        int i8 = this.f20116c;
        int i9 = this.f20115b;
        if (i8 < i9) {
            this.f20115b = i9 - 1;
        }
        this.f20116c = -1;
    }
}

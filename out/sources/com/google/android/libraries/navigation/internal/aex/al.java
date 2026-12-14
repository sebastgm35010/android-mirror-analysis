package com.google.android.libraries.navigation.internal.aex;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class al extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f18895b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected int f18896c;

    protected al(int i7) {
        this.f18895b = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.aex.b, com.google.android.libraries.navigation.internal.aex.ak
    public void b(ah ahVar) {
        while (true) {
            int i7 = this.f18895b;
            if (i7 >= k()) {
                return;
            }
            this.f18895b = i7 + 1;
            this.f18896c = i7;
            ahVar.c(j(i7));
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aex.ak
    public byte c() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i7 = this.f18895b;
        this.f18895b = i7 + 1;
        this.f18896c = i7;
        return j(i7);
    }

    @Override // com.google.android.libraries.navigation.internal.aex.b, java.util.PrimitiveIterator
    public /* bridge */ /* synthetic */ void forEachRemaining(Object obj) {
        b((ah) obj);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f18895b < k();
    }

    protected abstract byte j(int i7);

    protected abstract int k();

    protected abstract void m(int i7);

    @Override // java.util.Iterator
    public final void remove() {
        int i7 = this.f18896c;
        if (i7 == -1) {
            throw new IllegalStateException();
        }
        m(i7);
        int i8 = this.f18896c;
        int i9 = this.f18895b;
        if (i8 < i9) {
            this.f18895b = i9 - 1;
        }
        this.f18896c = -1;
    }
}

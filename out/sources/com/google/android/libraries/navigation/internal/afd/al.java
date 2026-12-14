package com.google.android.libraries.navigation.internal.afd;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class al extends ak implements ao {
    protected al(int i7) {
        super(i7);
    }

    @Override // com.google.android.libraries.navigation.internal.afd.b, com.google.android.libraries.navigation.internal.afd.aj, com.google.android.libraries.navigation.internal.afd.ao
    public final /* synthetic */ Short a() {
        return ai.a(this);
    }

    @Override // java.util.ListIterator
    public final /* bridge */ /* synthetic */ void add(Object obj) {
        f((Short) obj);
    }

    @Override // com.google.android.libraries.navigation.internal.afd.ao
    public final /* synthetic */ Short c() {
        return q.a(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afd.r
    public short e() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i7 = this.f20115b - 1;
        this.f20115b = i7;
        this.f20116c = i7;
        return k(i7);
    }

    @Override // com.google.android.libraries.navigation.internal.afd.ao
    public final /* synthetic */ void f(Short sh) {
        an.d(this, sh);
    }

    @Override // com.google.android.libraries.navigation.internal.afd.ao
    public final void g(short s6) {
        int i7 = this.f20115b;
        this.f20115b = i7 + 1;
        l(i7, s6);
        this.f20116c = -1;
    }

    @Override // com.google.android.libraries.navigation.internal.afd.ao
    public final /* synthetic */ void h(Short sh) {
        an.f(this, sh);
    }

    @Override // java.util.ListIterator, com.google.android.libraries.navigation.internal.aew.b
    public final boolean hasPrevious() {
        return this.f20115b > 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afd.ao
    public final void i(short s6) {
        int i7 = this.f20116c;
        if (i7 == -1) {
            throw new IllegalStateException();
        }
        n(i7, s6);
    }

    protected abstract void l(int i7, short s6);

    protected abstract void n(int i7, short s6);

    @Override // com.google.android.libraries.navigation.internal.afd.b, java.util.Iterator, java.util.ListIterator
    public final /* bridge */ /* synthetic */ Object next() {
        return a();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f20115b;
    }

    @Override // java.util.ListIterator, com.google.android.libraries.navigation.internal.aew.b
    public final /* bridge */ /* synthetic */ Object previous() {
        return c();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f20115b - 1;
    }

    @Override // java.util.ListIterator
    public final /* bridge */ /* synthetic */ void set(Object obj) {
        h((Short) obj);
    }
}

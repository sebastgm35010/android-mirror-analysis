package com.google.android.libraries.navigation.internal.afa;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ej extends ei implements et {
    protected ej(int i7) {
        super(i7);
    }

    public int a() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i7 = this.f19217b - 1;
        this.f19217b = i7;
        this.f19218c = i7;
        return g(i7);
    }

    @Override // java.util.ListIterator
    public final /* bridge */ /* synthetic */ void add(Object obj) {
        d((Integer) obj);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.et
    public final /* synthetic */ Integer b() {
        return dj.a(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.et
    public final void c(int i7) {
        int i8 = this.f19217b;
        this.f19217b = i8 + 1;
        i(i8, i7);
        this.f19218c = -1;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.et
    public final /* synthetic */ void d(Integer num) {
        es.c(this, num);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.et
    public final void e(int i7) {
        int i8 = this.f19218c;
        if (i8 == -1) {
            throw new IllegalStateException();
        }
        k(i8, i7);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.et
    public final /* synthetic */ void f(Integer num) {
        es.e(this, num);
    }

    @Override // java.util.ListIterator, com.google.android.libraries.navigation.internal.aew.b
    public final boolean hasPrevious() {
        return this.f19217b > 0;
    }

    protected abstract void i(int i7, int i8);

    protected abstract void k(int i7, int i8);

    @Override // com.google.android.libraries.navigation.internal.afa.i, java.util.PrimitiveIterator.OfInt, java.util.Iterator, java.util.ListIterator
    public final /* bridge */ /* synthetic */ Object next() {
        return next();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f19217b;
    }

    @Override // java.util.ListIterator, com.google.android.libraries.navigation.internal.aew.b
    public final /* bridge */ /* synthetic */ Object previous() {
        return b();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f19217b - 1;
    }

    @Override // java.util.ListIterator
    public final /* bridge */ /* synthetic */ void set(Object obj) {
        f((Integer) obj);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.i, com.google.android.libraries.navigation.internal.afa.eh, java.util.PrimitiveIterator.OfInt, java.util.Iterator
    public final /* synthetic */ Integer next() {
        return eg.a(this);
    }
}

package com.google.android.libraries.navigation.internal.afb;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class gu extends gt implements ha {
    protected gu(int i7) {
        super(i7);
    }

    public long a() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i7 = this.f19561b - 1;
        this.f19561b = i7;
        this.f19562c = i7;
        return h(i7);
    }

    @Override // java.util.ListIterator
    public final /* bridge */ /* synthetic */ void add(Object obj) {
        d((Long) obj);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.ha
    public final /* synthetic */ Long b() {
        return ga.a(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.ha
    public final void c(long j7) {
        int i7 = this.f19561b;
        this.f19561b = i7 + 1;
        i(i7, j7);
        this.f19562c = -1;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.ha
    public final /* synthetic */ void d(Long l6) {
        gz.c(this, l6);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.ha
    public final void e(long j7) {
        int i7 = this.f19562c;
        if (i7 == -1) {
            throw new IllegalStateException();
        }
        k(i7, j7);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.ha
    public final /* synthetic */ void f(Long l6) {
        gz.e(this, l6);
    }

    @Override // java.util.ListIterator, com.google.android.libraries.navigation.internal.aew.b
    public final boolean hasPrevious() {
        return this.f19561b > 0;
    }

    protected abstract void i(int i7, long j7);

    protected abstract void k(int i7, long j7);

    @Override // com.google.android.libraries.navigation.internal.afb.o, java.util.PrimitiveIterator.OfLong, java.util.Iterator, java.util.ListIterator
    public final /* bridge */ /* synthetic */ Object next() {
        return next();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f19561b;
    }

    @Override // java.util.ListIterator, com.google.android.libraries.navigation.internal.aew.b
    public final /* bridge */ /* synthetic */ Object previous() {
        return b();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f19561b - 1;
    }

    @Override // java.util.ListIterator
    public final /* bridge */ /* synthetic */ void set(Object obj) {
        f((Long) obj);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.o, com.google.android.libraries.navigation.internal.afb.gs, java.util.PrimitiveIterator.OfLong, java.util.Iterator
    public final /* synthetic */ Long next() {
        return gr.a(this);
    }
}

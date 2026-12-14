package com.google.android.libraries.navigation.internal.afb;

import java.util.NoSuchElementException;
import java.util.function.Consumer;
import java.util.function.LongConsumer;

/* JADX INFO: loaded from: classes4.dex */
final class fq implements ha {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f19529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f19530b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ int f19531c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ fv f19532d;

    public fq(fv fvVar, int i7) {
        this.f19531c = i7;
        this.f19532d = fvVar;
        this.f19529a = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.gb
    public final long a() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        long[] jArr = this.f19532d.f19540a;
        int i7 = this.f19529a - 1;
        this.f19529a = i7;
        this.f19530b = i7;
        return jArr[i7];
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
        int i7 = this.f19529a;
        this.f19529a = i7 + 1;
        this.f19532d.q(i7, j7);
        this.f19530b = -1;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.ha
    public final /* synthetic */ void d(Long l6) {
        gz.c(this, l6);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.ha
    public final void e(long j7) {
        int i7 = this.f19530b;
        if (i7 == -1) {
            throw new IllegalStateException();
        }
        this.f19532d.o(i7, j7);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.ha
    public final /* synthetic */ void f(Long l6) {
        gz.e(this, l6);
    }

    @Override // java.util.Iterator, com.google.android.libraries.navigation.internal.afb.gs, java.util.PrimitiveIterator.OfLong
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        gr.c(this, consumer);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f19529a < this.f19532d.f19541b;
    }

    @Override // java.util.ListIterator, com.google.android.libraries.navigation.internal.aew.b
    public final boolean hasPrevious() {
        return this.f19529a > 0;
    }

    @Override // java.util.ListIterator, java.util.Iterator, java.util.PrimitiveIterator.OfLong
    public final /* bridge */ /* synthetic */ Object next() {
        return next();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f19529a;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.gs, java.util.PrimitiveIterator.OfLong
    public final long nextLong() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        long[] jArr = this.f19532d.f19540a;
        int i7 = this.f19529a;
        this.f19529a = i7 + 1;
        this.f19530b = i7;
        return jArr[i7];
    }

    @Override // java.util.ListIterator, com.google.android.libraries.navigation.internal.aew.b
    public final /* bridge */ /* synthetic */ Object previous() {
        return b();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f19529a - 1;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.ha, java.util.ListIterator, java.util.Iterator
    public final void remove() {
        int i7 = this.f19530b;
        if (i7 == -1) {
            throw new IllegalStateException();
        }
        this.f19532d.n(i7);
        int i8 = this.f19530b;
        int i9 = this.f19529a;
        if (i8 < i9) {
            this.f19529a = i9 - 1;
        }
        this.f19530b = -1;
    }

    @Override // java.util.ListIterator
    public final /* bridge */ /* synthetic */ void set(Object obj) {
        f((Long) obj);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.ha, java.util.ListIterator, java.util.Iterator, com.google.android.libraries.navigation.internal.afb.gs, java.util.PrimitiveIterator.OfLong
    public final /* synthetic */ Long next() {
        return gr.a(this);
    }

    @Override // java.util.PrimitiveIterator
    public final void forEachRemaining(LongConsumer longConsumer) {
        while (true) {
            int i7 = this.f19529a;
            fv fvVar = this.f19532d;
            if (i7 >= fvVar.f19541b) {
                return;
            }
            long[] jArr = fvVar.f19540a;
            this.f19529a = i7 + 1;
            this.f19530b = i7;
            longConsumer.accept(jArr[i7]);
        }
    }
}

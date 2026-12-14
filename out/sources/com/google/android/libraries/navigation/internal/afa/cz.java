package com.google.android.libraries.navigation.internal.afa;

import java.util.NoSuchElementException;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

/* JADX INFO: loaded from: classes4.dex */
final class cz implements et {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f19168a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f19169b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ int f19170c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ de f19171d;

    public cz(de deVar, int i7) {
        this.f19170c = i7;
        this.f19171d = deVar;
        this.f19168a = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.dk
    public final int a() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int[] iArr = this.f19171d.f19179a;
        int i7 = this.f19168a - 1;
        this.f19168a = i7;
        this.f19169b = i7;
        return iArr[i7];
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
        int i8 = this.f19168a;
        this.f19168a = i8 + 1;
        this.f19171d.r(i8, i7);
        this.f19169b = -1;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.et
    public final /* synthetic */ void d(Integer num) {
        es.c(this, num);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.et
    public final void e(int i7) {
        int i8 = this.f19169b;
        if (i8 == -1) {
            throw new IllegalStateException();
        }
        this.f19171d.p(i8, i7);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.et
    public final /* synthetic */ void f(Integer num) {
        es.e(this, num);
    }

    @Override // java.util.Iterator, com.google.android.libraries.navigation.internal.afa.eh, java.util.PrimitiveIterator.OfInt
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        eg.c(this, consumer);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f19168a < this.f19171d.f19180b;
    }

    @Override // java.util.ListIterator, com.google.android.libraries.navigation.internal.aew.b
    public final boolean hasPrevious() {
        return this.f19168a > 0;
    }

    @Override // java.util.ListIterator, java.util.Iterator, java.util.PrimitiveIterator.OfInt
    public final /* bridge */ /* synthetic */ Object next() {
        return next();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f19168a;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.eh, java.util.PrimitiveIterator.OfInt
    public final int nextInt() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int[] iArr = this.f19171d.f19179a;
        int i7 = this.f19168a;
        this.f19168a = i7 + 1;
        this.f19169b = i7;
        return iArr[i7];
    }

    @Override // java.util.ListIterator, com.google.android.libraries.navigation.internal.aew.b
    public final /* bridge */ /* synthetic */ Object previous() {
        return b();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f19168a - 1;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.et, java.util.ListIterator, java.util.Iterator
    public final void remove() {
        int i7 = this.f19169b;
        if (i7 == -1) {
            throw new IllegalStateException();
        }
        this.f19171d.o(i7);
        int i8 = this.f19169b;
        int i9 = this.f19168a;
        if (i8 < i9) {
            this.f19168a = i9 - 1;
        }
        this.f19169b = -1;
    }

    @Override // java.util.ListIterator
    public final /* bridge */ /* synthetic */ void set(Object obj) {
        f((Integer) obj);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.et, java.util.ListIterator, java.util.Iterator, com.google.android.libraries.navigation.internal.afa.eh, java.util.PrimitiveIterator.OfInt
    public final /* synthetic */ Integer next() {
        return eg.a(this);
    }

    @Override // java.util.PrimitiveIterator
    public final void forEachRemaining(IntConsumer intConsumer) {
        while (true) {
            int i7 = this.f19168a;
            de deVar = this.f19171d;
            if (i7 >= deVar.f19180b) {
                return;
            }
            int[] iArr = deVar.f19179a;
            this.f19168a = i7 + 1;
            this.f19169b = i7;
            intConsumer.accept(iArr[i7]);
        }
    }
}

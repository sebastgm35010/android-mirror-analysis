package com.google.android.libraries.navigation.internal.afa;

import java.util.NoSuchElementException;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

/* JADX INFO: loaded from: classes4.dex */
final class dz implements et {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f19199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f19200b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ ee f19201c;

    public dz(ee eeVar, int i7) {
        this.f19200b = i7;
        this.f19201c = eeVar;
        this.f19199a = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.dk
    public final int a() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        ee eeVar = this.f19201c;
        int i7 = this.f19199a - 1;
        this.f19199a = i7;
        return eeVar.f19215b[i7];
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
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.libraries.navigation.internal.afa.et
    public final /* synthetic */ void d(Integer num) {
        es.c(this, num);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.et
    public final void e(int i7) {
        throw new UnsupportedOperationException();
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
        return this.f19199a < this.f19201c.f19215b.length;
    }

    @Override // java.util.ListIterator, com.google.android.libraries.navigation.internal.aew.b
    public final boolean hasPrevious() {
        return this.f19199a > 0;
    }

    @Override // java.util.ListIterator, java.util.Iterator, java.util.PrimitiveIterator.OfInt
    public final /* bridge */ /* synthetic */ Object next() {
        return next();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f19199a;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.eh, java.util.PrimitiveIterator.OfInt
    public final int nextInt() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        ee eeVar = this.f19201c;
        int i7 = this.f19199a;
        this.f19199a = i7 + 1;
        return eeVar.f19215b[i7];
    }

    @Override // java.util.ListIterator, com.google.android.libraries.navigation.internal.aew.b
    public final /* bridge */ /* synthetic */ Object previous() {
        return b();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f19199a - 1;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.et, java.util.ListIterator, java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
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
            int i7 = this.f19199a;
            int[] iArr = this.f19201c.f19215b;
            if (i7 >= iArr.length) {
                return;
            }
            this.f19199a = i7 + 1;
            intConsumer.accept(iArr[i7]);
        }
    }
}

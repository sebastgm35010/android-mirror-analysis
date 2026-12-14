package com.google.android.libraries.navigation.internal.afa;

import java.util.NoSuchElementException;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

/* JADX INFO: loaded from: classes4.dex */
final class ea implements et {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f19202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f19203b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ ec f19204c;

    public ea(ec ecVar, int i7) {
        this.f19203b = i7;
        this.f19204c = ecVar;
        this.f19202a = i7 + ecVar.f19207b;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.dk
    public final int a() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        ec ecVar = this.f19204c;
        int i7 = this.f19202a - 1;
        this.f19202a = i7;
        return ecVar.f19209d[i7];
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
        return this.f19202a < this.f19204c.f19208c;
    }

    @Override // java.util.ListIterator, com.google.android.libraries.navigation.internal.aew.b
    public final boolean hasPrevious() {
        return this.f19202a > this.f19204c.f19207b;
    }

    @Override // java.util.ListIterator, java.util.Iterator, java.util.PrimitiveIterator.OfInt
    public final /* bridge */ /* synthetic */ Object next() {
        return next();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f19202a - this.f19204c.f19207b;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.eh, java.util.PrimitiveIterator.OfInt
    public final int nextInt() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        ec ecVar = this.f19204c;
        int i7 = this.f19202a;
        this.f19202a = i7 + 1;
        return ecVar.f19209d[i7];
    }

    @Override // java.util.ListIterator, com.google.android.libraries.navigation.internal.aew.b
    public final /* bridge */ /* synthetic */ Object previous() {
        return b();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return (this.f19202a - this.f19204c.f19207b) - 1;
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
            int i7 = this.f19202a;
            ec ecVar = this.f19204c;
            if (i7 >= ecVar.f19208c) {
                return;
            }
            this.f19202a = i7 + 1;
            intConsumer.accept(ecVar.f19209d[i7]);
        }
    }
}

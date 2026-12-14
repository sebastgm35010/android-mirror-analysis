package com.google.android.libraries.navigation.internal.afa;

import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

/* JADX INFO: loaded from: classes4.dex */
final class el implements et {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f19219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte f19220b;

    public el(int i7) {
        this.f19219a = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.dk
    public final int a() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        this.f19220b = (byte) 0;
        return this.f19219a;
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
    public final /* synthetic */ void c(int i7) {
        es.g();
    }

    @Override // com.google.android.libraries.navigation.internal.afa.et
    public final /* synthetic */ void d(Integer num) {
        es.c(this, num);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.et
    public final /* synthetic */ void e(int i7) {
        es.i();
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
        return this.f19220b == 0;
    }

    @Override // java.util.ListIterator, com.google.android.libraries.navigation.internal.aew.b
    public final boolean hasPrevious() {
        return this.f19220b == 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator, java.util.PrimitiveIterator.OfInt
    public final /* bridge */ /* synthetic */ Object next() {
        return next();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f19220b;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.eh, java.util.PrimitiveIterator.OfInt
    public final int nextInt() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f19220b = (byte) 1;
        return this.f19219a;
    }

    @Override // java.util.ListIterator, com.google.android.libraries.navigation.internal.aew.b
    public final /* bridge */ /* synthetic */ Object previous() {
        return b();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f19220b - 1;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.et, java.util.ListIterator, java.util.Iterator
    public final /* synthetic */ void remove() {
        es.h();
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
        Objects.requireNonNull(intConsumer);
        if (this.f19220b == 0) {
            intConsumer.accept(this.f19219a);
            this.f19220b = (byte) 1;
        }
    }
}

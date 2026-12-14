package com.google.android.libraries.navigation.internal.afa;

import java.io.Serializable;
import java.util.NoSuchElementException;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

/* JADX INFO: loaded from: classes4.dex */
public final class ek implements Serializable, Cloneable, et {
    private static final long serialVersionUID = -7046029254386353129L;

    protected ek() {
    }

    private Object readResolve() {
        return en.f19222a;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.dk
    public final int a() {
        throw new NoSuchElementException();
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

    public final Object clone() {
        return en.f19222a;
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
    @Deprecated
    public final void forEachRemaining(Consumer consumer) {
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return false;
    }

    @Override // java.util.ListIterator, com.google.android.libraries.navigation.internal.aew.b
    public final boolean hasPrevious() {
        return false;
    }

    @Override // java.util.ListIterator, java.util.Iterator, java.util.PrimitiveIterator.OfInt
    public final /* bridge */ /* synthetic */ Object next() {
        return next();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.eh, java.util.PrimitiveIterator.OfInt
    public final int nextInt() {
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator, com.google.android.libraries.navigation.internal.aew.b
    public final /* bridge */ /* synthetic */ Object previous() {
        return b();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return -1;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.et, java.util.ListIterator, java.util.Iterator
    public final /* synthetic */ void remove() {
        es.h();
    }

    @Override // java.util.ListIterator
    public final /* bridge */ /* synthetic */ void set(Object obj) {
        f((Integer) obj);
    }

    @Override // java.util.PrimitiveIterator.OfInt
    /* JADX INFO: renamed from: forEachRemaining, reason: avoid collision after fix types in other method */
    public final void forEachRemaining2(IntConsumer intConsumer) {
    }

    @Override // com.google.android.libraries.navigation.internal.afa.et, java.util.ListIterator, java.util.Iterator, com.google.android.libraries.navigation.internal.afa.eh, java.util.PrimitiveIterator.OfInt
    public final /* synthetic */ Integer next() {
        return eg.a(this);
    }

    @Override // java.util.PrimitiveIterator
    public final /* bridge */ /* synthetic */ void forEachRemaining(IntConsumer intConsumer) {
    }
}

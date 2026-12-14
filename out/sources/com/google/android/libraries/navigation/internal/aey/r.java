package com.google.android.libraries.navigation.internal.aey;

import com.google.android.libraries.navigation.internal.afc.ge;
import java.io.Serializable;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;

/* JADX INFO: loaded from: classes4.dex */
public final class r implements Serializable, Cloneable, ListIterator, q, ge {
    private static final long serialVersionUID = -7046029254386353129L;

    protected r() {
    }

    private Object readResolve() {
        return t.f18977a;
    }

    @Override // java.util.ListIterator
    public final /* bridge */ /* synthetic */ void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final Object clone() {
        return t.f18977a;
    }

    @Override // java.util.Iterator, com.google.android.libraries.navigation.internal.aey.q, java.util.PrimitiveIterator.OfDouble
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

    @Override // java.util.ListIterator, java.util.Iterator, com.google.android.libraries.navigation.internal.aey.q, java.util.PrimitiveIterator.OfDouble
    public final /* synthetic */ Double next() {
        return p.a(this);
    }

    @Override // com.google.android.libraries.navigation.internal.aey.q, java.util.PrimitiveIterator.OfDouble
    public final double nextDouble() {
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return 0;
    }

    @Override // java.util.ListIterator, com.google.android.libraries.navigation.internal.aew.b
    public final /* bridge */ /* synthetic */ Object previous() {
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return -1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final /* synthetic */ void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final /* bridge */ /* synthetic */ void set(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.PrimitiveIterator.OfDouble
    /* JADX INFO: renamed from: forEachRemaining, reason: avoid collision after fix types in other method */
    public final void forEachRemaining2(DoubleConsumer doubleConsumer) {
    }

    @Override // java.util.ListIterator, java.util.Iterator, java.util.PrimitiveIterator.OfDouble
    public final /* bridge */ /* synthetic */ Object next() {
        return p.a(this);
    }

    @Override // java.util.PrimitiveIterator
    public final /* bridge */ /* synthetic */ void forEachRemaining(DoubleConsumer doubleConsumer) {
    }
}

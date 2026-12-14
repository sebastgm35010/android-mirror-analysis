package com.google.android.libraries.navigation.internal.aez;

import java.io.Serializable;
import java.util.NoSuchElementException;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
public final class w implements Serializable, Cloneable, aa {
    private static final long serialVersionUID = -7046029254386353129L;

    protected w() {
    }

    private Object readResolve() {
        return y.f19006a;
    }

    @Override // com.google.android.libraries.navigation.internal.aez.v
    public final float a() {
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public final /* bridge */ /* synthetic */ void add(Object obj) {
        g((Float) obj);
    }

    @Override // com.google.android.libraries.navigation.internal.aez.aa, com.google.android.libraries.navigation.internal.aez.v
    public final /* synthetic */ Float b() {
        return u.a(this);
    }

    @Override // com.google.android.libraries.navigation.internal.aez.v
    /* JADX INFO: renamed from: c */
    public final void forEachRemaining(s sVar) {
    }

    public final Object clone() {
        return y.f19006a;
    }

    @Override // com.google.android.libraries.navigation.internal.aez.h
    public final float d() {
        throw new NoSuchElementException();
    }

    @Override // com.google.android.libraries.navigation.internal.aez.aa
    public final /* synthetic */ Float e() {
        return g.a(this);
    }

    @Override // com.google.android.libraries.navigation.internal.aez.aa
    public final /* synthetic */ void f(float f7) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator, com.google.android.libraries.navigation.internal.aez.v
    @Deprecated
    public final void forEachRemaining(Consumer consumer) {
    }

    @Override // com.google.android.libraries.navigation.internal.aez.aa
    public final /* synthetic */ void g(Float f7) {
        z.c(this, f7);
    }

    @Override // com.google.android.libraries.navigation.internal.aez.aa
    public final /* synthetic */ void h(float f7) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return false;
    }

    @Override // java.util.ListIterator, com.google.android.libraries.navigation.internal.aew.b
    public final boolean hasPrevious() {
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.aez.aa
    public final /* synthetic */ void i(Float f7) {
        z.e(this, f7);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return b();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return 0;
    }

    @Override // java.util.ListIterator, com.google.android.libraries.navigation.internal.aew.b
    public final /* bridge */ /* synthetic */ Object previous() {
        return e();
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
        i((Float) obj);
    }

    @Override // java.util.PrimitiveIterator
    public final /* bridge */ /* synthetic */ void forEachRemaining(Object obj) {
    }
}

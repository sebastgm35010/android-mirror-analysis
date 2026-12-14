package com.google.android.libraries.navigation.internal.aex;

import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class d implements ap {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ f f18935a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ap f18936b;

    public d(f fVar, ap apVar) {
        this.f18935a = fVar;
        this.f18936b = apVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aex.ap
    public final /* synthetic */ Byte a() {
        return aj.a(this);
    }

    @Override // java.util.ListIterator
    public final /* bridge */ /* synthetic */ void add(Object obj) {
        g((Byte) obj);
    }

    @Override // com.google.android.libraries.navigation.internal.aex.ak
    /* JADX INFO: renamed from: b */
    public final /* synthetic */ void forEachRemaining(ah ahVar) {
        Objects.requireNonNull(ahVar);
        while (hasNext()) {
            ahVar.c(c());
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aex.ak
    public final byte c() {
        if (hasNext()) {
            return this.f18936b.c();
        }
        throw new NoSuchElementException();
    }

    @Override // com.google.android.libraries.navigation.internal.aex.s
    public final byte d() {
        if (hasPrevious()) {
            return this.f18936b.d();
        }
        throw new NoSuchElementException();
    }

    @Override // com.google.android.libraries.navigation.internal.aex.ap
    public final /* synthetic */ Byte e() {
        return r.a(this);
    }

    @Override // com.google.android.libraries.navigation.internal.aex.ap
    public final void f(byte b7) {
        this.f18936b.f(b7);
    }

    @Override // java.util.PrimitiveIterator
    public final /* bridge */ /* synthetic */ void forEachRemaining(Object obj) {
        forEachRemaining((ah) obj);
    }

    @Override // com.google.android.libraries.navigation.internal.aex.ap
    public final /* synthetic */ void g(Byte b7) {
        ao.c(this, b7);
    }

    @Override // com.google.android.libraries.navigation.internal.aex.ap
    public final void h(byte b7) {
        this.f18936b.h(b7);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f18936b.nextIndex() < this.f18935a.f18940c;
    }

    @Override // java.util.ListIterator, com.google.android.libraries.navigation.internal.aew.b
    public final boolean hasPrevious() {
        return this.f18936b.previousIndex() >= this.f18935a.f18939b;
    }

    @Override // com.google.android.libraries.navigation.internal.aex.ap
    public final /* synthetic */ void i(Byte b7) {
        ao.e(this, b7);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return a();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f18936b.nextIndex() - this.f18935a.f18939b;
    }

    @Override // java.util.ListIterator, com.google.android.libraries.navigation.internal.aew.b
    public final /* bridge */ /* synthetic */ Object previous() {
        return e();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f18936b.previousIndex() - this.f18935a.f18939b;
    }

    @Override // com.google.android.libraries.navigation.internal.aex.ap, java.util.ListIterator, java.util.Iterator
    public final void remove() {
        this.f18936b.remove();
    }

    @Override // java.util.ListIterator
    public final /* bridge */ /* synthetic */ void set(Object obj) {
        i((Byte) obj);
    }

    @Override // java.util.Iterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        aj.d(this, consumer);
    }
}

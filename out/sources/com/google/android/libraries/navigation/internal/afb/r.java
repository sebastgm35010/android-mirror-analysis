package com.google.android.libraries.navigation.internal.afb;

import java.util.NoSuchElementException;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class r implements ha {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ t f19605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ha f19606b;

    public r(t tVar, ha haVar) {
        this.f19605a = tVar;
        this.f19606b = haVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.gb
    public final long a() {
        if (hasPrevious()) {
            return this.f19606b.a();
        }
        throw new NoSuchElementException();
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
        this.f19606b.c(j7);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.ha
    public final /* synthetic */ void d(Long l6) {
        gz.c(this, l6);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.ha
    public final void e(long j7) {
        this.f19606b.e(j7);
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
        return this.f19606b.nextIndex() < this.f19605a.f19610c;
    }

    @Override // java.util.ListIterator, com.google.android.libraries.navigation.internal.aew.b
    public final boolean hasPrevious() {
        return this.f19606b.previousIndex() >= this.f19605a.f19609b;
    }

    @Override // java.util.ListIterator, java.util.Iterator, java.util.PrimitiveIterator.OfLong
    public final /* bridge */ /* synthetic */ Object next() {
        return next();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f19606b.nextIndex() - this.f19605a.f19609b;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.gs, java.util.PrimitiveIterator.OfLong
    public final long nextLong() {
        if (hasNext()) {
            return this.f19606b.nextLong();
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator, com.google.android.libraries.navigation.internal.aew.b
    public final /* bridge */ /* synthetic */ Object previous() {
        return b();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f19606b.previousIndex() - this.f19605a.f19609b;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.ha, java.util.ListIterator, java.util.Iterator
    public final void remove() {
        this.f19606b.remove();
    }

    @Override // java.util.ListIterator
    public final /* bridge */ /* synthetic */ void set(Object obj) {
        f((Long) obj);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.ha, java.util.ListIterator, java.util.Iterator, com.google.android.libraries.navigation.internal.afb.gs, java.util.PrimitiveIterator.OfLong
    public final /* synthetic */ Long next() {
        return gr.a(this);
    }
}

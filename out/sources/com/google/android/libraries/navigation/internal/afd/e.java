package com.google.android.libraries.navigation.internal.afd;

import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class e implements ao {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ g f20136a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ao f20137b;

    public e(g gVar, ao aoVar) {
        this.f20136a = gVar;
        this.f20137b = aoVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afd.ao
    public final /* synthetic */ Short a() {
        return ai.a(this);
    }

    @Override // java.util.ListIterator
    public final /* bridge */ /* synthetic */ void add(Object obj) {
        f((Short) obj);
    }

    @Override // com.google.android.libraries.navigation.internal.afd.aj
    /* JADX INFO: renamed from: b */
    public final /* synthetic */ void forEachRemaining(ag agVar) {
        Objects.requireNonNull(agVar);
        while (hasNext()) {
            agVar.d(d());
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afd.ao
    public final /* synthetic */ Short c() {
        return q.a(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afd.aj
    public final short d() {
        if (hasNext()) {
            return this.f20137b.d();
        }
        throw new NoSuchElementException();
    }

    @Override // com.google.android.libraries.navigation.internal.afd.r
    public final short e() {
        if (hasPrevious()) {
            return this.f20137b.e();
        }
        throw new NoSuchElementException();
    }

    @Override // com.google.android.libraries.navigation.internal.afd.ao
    public final /* synthetic */ void f(Short sh) {
        an.d(this, sh);
    }

    @Override // java.util.PrimitiveIterator
    public final /* bridge */ /* synthetic */ void forEachRemaining(Object obj) {
        forEachRemaining((ag) obj);
    }

    @Override // com.google.android.libraries.navigation.internal.afd.ao
    public final void g(short s6) {
        this.f20137b.g(s6);
    }

    @Override // com.google.android.libraries.navigation.internal.afd.ao
    public final /* synthetic */ void h(Short sh) {
        an.f(this, sh);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f20137b.nextIndex() < this.f20136a.f20141c;
    }

    @Override // java.util.ListIterator, com.google.android.libraries.navigation.internal.aew.b
    public final boolean hasPrevious() {
        return this.f20137b.previousIndex() >= this.f20136a.f20140b;
    }

    @Override // com.google.android.libraries.navigation.internal.afd.ao
    public final void i(short s6) {
        this.f20137b.i(s6);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return a();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f20137b.nextIndex() - this.f20136a.f20140b;
    }

    @Override // java.util.ListIterator, com.google.android.libraries.navigation.internal.aew.b
    public final /* bridge */ /* synthetic */ Object previous() {
        return c();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f20137b.previousIndex() - this.f20136a.f20140b;
    }

    @Override // com.google.android.libraries.navigation.internal.afd.ao, java.util.ListIterator, java.util.Iterator
    public final void remove() {
        this.f20137b.remove();
    }

    @Override // java.util.ListIterator
    public final /* bridge */ /* synthetic */ void set(Object obj) {
        h((Short) obj);
    }

    @Override // java.util.Iterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        ai.c(this, consumer);
    }
}

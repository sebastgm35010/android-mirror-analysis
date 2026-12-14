package com.google.android.libraries.navigation.internal.afc;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
final class q implements gw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ s f20102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final gw f20103b;

    public q(s sVar, gw gwVar) {
        this.f20102a = sVar;
        this.f20103b = gwVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.gw, java.util.ListIterator
    public final void add(Object obj) {
        this.f20103b.add(obj);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f20103b.nextIndex() < this.f20102a.f20107c;
    }

    @Override // java.util.ListIterator, com.google.android.libraries.navigation.internal.aew.b
    public final boolean hasPrevious() {
        return this.f20103b.previousIndex() >= this.f20102a.f20106b;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (hasNext()) {
            return this.f20103b.next();
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f20103b.nextIndex() - this.f20102a.f20106b;
    }

    @Override // java.util.ListIterator, com.google.android.libraries.navigation.internal.aew.b
    public final Object previous() {
        if (hasPrevious()) {
            return this.f20103b.previous();
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f20103b.previousIndex() - this.f20102a.f20106b;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.gw, java.util.ListIterator, java.util.Iterator
    public final void remove() {
        this.f20103b.remove();
    }

    @Override // com.google.android.libraries.navigation.internal.afc.gw, java.util.ListIterator
    public final void set(Object obj) {
        this.f20103b.set(obj);
    }
}

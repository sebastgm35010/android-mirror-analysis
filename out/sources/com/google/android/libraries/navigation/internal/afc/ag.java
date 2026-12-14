package com.google.android.libraries.navigation.internal.afc;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
final class ag implements gw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ai f19619a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final gw f19620b;

    public ag(ai aiVar, gw gwVar) {
        this.f19619a = aiVar;
        this.f19620b = gwVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.gw, java.util.ListIterator
    public final void add(Object obj) {
        this.f19620b.add(obj);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f19620b.nextIndex() < this.f19619a.f19624c;
    }

    @Override // java.util.ListIterator, com.google.android.libraries.navigation.internal.aew.b
    public final boolean hasPrevious() {
        return this.f19620b.previousIndex() >= this.f19619a.f19623b;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (hasNext()) {
            return this.f19620b.next();
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f19620b.nextIndex() - this.f19619a.f19623b;
    }

    @Override // java.util.ListIterator, com.google.android.libraries.navigation.internal.aew.b
    public final Object previous() {
        if (hasPrevious()) {
            return this.f19620b.previous();
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f19620b.previousIndex() - this.f19619a.f19623b;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.gw, java.util.ListIterator, java.util.Iterator
    public final void remove() {
        this.f19620b.remove();
    }

    @Override // com.google.android.libraries.navigation.internal.afc.gw, java.util.ListIterator
    public final void set(Object obj) {
        this.f19620b.set(obj);
    }
}

package com.google.android.libraries.navigation.internal.yc;

import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
final class hn implements ListIterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f40005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ListIterator f40006b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ ho f40007c;

    public hn(ho hoVar, ListIterator listIterator) {
        this.f40006b = listIterator;
        this.f40007c = hoVar;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        this.f40006b.add(obj);
        this.f40006b.previous();
        this.f40005a = false;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f40006b.hasPrevious();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f40006b.hasNext();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f40005a = true;
        return this.f40006b.previous();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f40007c.a(this.f40006b.nextIndex());
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        this.f40005a = true;
        return this.f40006b.next();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return nextIndex() - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        bo.c(this.f40005a);
        this.f40006b.remove();
        this.f40005a = false;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        com.google.android.libraries.navigation.internal.ya.ar.k(this.f40005a);
        this.f40006b.set(obj);
    }
}

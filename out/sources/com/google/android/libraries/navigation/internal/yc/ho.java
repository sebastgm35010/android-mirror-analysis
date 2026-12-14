package com.google.android.libraries.navigation.internal.yc;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes4.dex */
class ho extends AbstractList {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f40008a;

    public ho(List list) {
        com.google.android.libraries.navigation.internal.ya.ar.q(list);
        this.f40008a = list;
    }

    private final int b(int i7) {
        int size = size();
        com.google.android.libraries.navigation.internal.ya.ar.p(i7, size);
        return (size - 1) - i7;
    }

    public final int a(int i7) {
        int size = size();
        com.google.android.libraries.navigation.internal.ya.ar.u(i7, size);
        return size - i7;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i7, Object obj) {
        this.f40008a.add(a(i7), obj);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        this.f40008a.clear();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i7) {
        return this.f40008a.get(b(i7));
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator();
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i7) {
        return new hn(this, this.f40008a.listIterator(a(i7)));
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i7) {
        return this.f40008a.remove(b(i7));
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i7, int i8) {
        subList(i7, i8).clear();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i7, Object obj) {
        return this.f40008a.set(b(i7), obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f40008a.size();
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i7, int i8) {
        com.google.android.libraries.navigation.internal.ya.ar.j(i7, i8, size());
        return ht.g(this.f40008a.subList(a(i8), a(i7)));
    }
}

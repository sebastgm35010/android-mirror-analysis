package com.google.android.libraries.navigation.internal.afc;

import java.util.Comparator;
import java.util.NoSuchElementException;
import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class eo extends v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ et f19803a;

    public eo(et etVar) {
        this.f19803a = etVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.v, com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, com.google.android.libraries.navigation.internal.afc.gf, com.google.android.libraries.navigation.internal.afc.hd
    /* JADX INFO: renamed from: c */
    public final hj spliterator() {
        return new hq(iterator(), com.google.android.libraries.navigation.internal.aew.g.b(this.f19803a), 81);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f19803a.clear();
    }

    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f19803a.containsKey(obj);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.v, com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final gw listIterator() {
        return new en(this.f19803a);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.v, java.util.SortedSet
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final hi headSet(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.libraries.navigation.internal.afc.v, java.util.SortedSet
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final hi subSet(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.SortedSet
    public final Object first() {
        et etVar = this.f19803a;
        if (etVar.f19823k != 0) {
            return etVar.f19813a[etVar.f19817e];
        }
        throw new NoSuchElementException();
    }

    @Override // java.lang.Iterable
    public final void forEach(Consumer consumer) {
        et etVar = this.f19803a;
        int i7 = etVar.f19823k;
        int i8 = etVar.f19817e;
        while (i7 != 0) {
            i7--;
            et etVar2 = this.f19803a;
            int i9 = (int) etVar2.f19819g[i8];
            consumer.accept(etVar2.f19813a[i8]);
            i8 = i9;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afc.v, java.util.SortedSet
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final hi tailSet(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.SortedSet
    public final Object last() {
        et etVar = this.f19803a;
        if (etVar.f19823k != 0) {
            return etVar.f19813a[etVar.f19818f];
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        et etVar = this.f19803a;
        int i7 = etVar.f19823k;
        etVar.remove(obj);
        return this.f19803a.f19823k != i7;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f19803a.f19823k;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.v, com.google.android.libraries.navigation.internal.afc.u, com.google.android.libraries.navigation.internal.afc.m, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* bridge */ /* synthetic */ Spliterator spliterator() {
        return spliterator();
    }
}

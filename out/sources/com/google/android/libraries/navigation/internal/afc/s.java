package com.google.android.libraries.navigation.internal.afc;

import java.io.Serializable;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import java.util.Spliterator;

/* JADX INFO: loaded from: classes4.dex */
public class s extends t implements Serializable {
    private static final long serialVersionUID = -7046029254386353129L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final gu f20105a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final int f20106b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected int f20107c;

    public s(gu guVar, int i7, int i8) {
        this.f20105a = guVar;
        this.f20106b = i7;
        this.f20107c = i8;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.t
    /* JADX INFO: renamed from: a */
    public gu subList(int i7, int i8) {
        k(i7);
        k(i8);
        if (i7 <= i8) {
            return new s(this, i7, i8);
        }
        throw new IllegalArgumentException(com.google.android.libraries.navigation.internal.b.b.k(i8, i7, "Start index (", ") is greater than end index (", ")"));
    }

    @Override // com.google.android.libraries.navigation.internal.afc.t, java.util.List
    public final void add(int i7, Object obj) {
        k(i7);
        this.f20105a.add(this.f20106b + i7, obj);
        this.f20107c++;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.t, java.util.List
    public final boolean addAll(int i7, Collection collection) {
        k(i7);
        this.f20107c += collection.size();
        return this.f20105a.addAll(this.f20106b + i7, collection);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.t, com.google.android.libraries.navigation.internal.afc.m, com.google.android.libraries.navigation.internal.afc.gf, com.google.android.libraries.navigation.internal.afc.hd
    /* JADX INFO: renamed from: c */
    public hj spliterator() {
        gu guVar = this.f20105a;
        if (guVar instanceof RandomAccess) {
            return new o(guVar, this.f20106b, this.f20107c);
        }
        return this instanceof RandomAccess ? new o(this) : new hq(i(), com.google.android.libraries.navigation.internal.aew.g.a(this), 16464);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.t, com.google.android.libraries.navigation.internal.afc.gu
    /* JADX INFO: renamed from: d */
    public gw listIterator(int i7) {
        k(i7);
        gu guVar = this.f20105a;
        return guVar instanceof RandomAccess ? new r(this, i7) : new q(this, guVar.listIterator(i7 + this.f20106b));
    }

    @Override // com.google.android.libraries.navigation.internal.afc.t, com.google.android.libraries.navigation.internal.afc.gu
    public final void e(int i7, Object[] objArr, int i8, int i9) {
        k(i7);
        if (i7 + i9 <= size()) {
            this.f20105a.e(this.f20106b + i7, objArr, i8, i9);
            return;
        }
        throw new IndexOutOfBoundsException("End index (" + i7 + i9 + ") is greater than list size (" + size() + ")");
    }

    @Override // com.google.android.libraries.navigation.internal.afc.t, com.google.android.libraries.navigation.internal.afc.gu
    public final void f(int i7, int i8) {
        k(i7);
        k(i8);
        int i9 = this.f20106b;
        this.f20105a.f(i9 + i7, i9 + i8);
        this.f20107c -= i8 - i7;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.t, com.google.android.libraries.navigation.internal.afc.gu
    public final void g(int i7, Object[] objArr, int i8) {
        k(i7);
        this.f20105a.g(this.f20106b + i7, objArr, i8);
    }

    public Object get(int i7) {
        l(i7);
        return this.f20105a.get(this.f20106b + i7);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.t, java.util.List
    public /* bridge */ /* synthetic */ ListIterator listIterator(int i7) {
        return listIterator(i7);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.t, java.util.List
    public final Object remove(int i7) {
        l(i7);
        this.f20107c--;
        return this.f20105a.remove(this.f20106b + i7);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.t, java.util.List
    public final Object set(int i7, Object obj) {
        l(i7);
        return this.f20105a.set(this.f20106b + i7, obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f20107c - this.f20106b;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.t, com.google.android.libraries.navigation.internal.afc.m, java.util.Collection, java.lang.Iterable, java.util.Set
    public /* bridge */ /* synthetic */ Spliterator spliterator() {
        return spliterator();
    }

    @Override // com.google.android.libraries.navigation.internal.afc.t, java.util.List
    public /* bridge */ /* synthetic */ List subList(int i7, int i8) {
        return subList(i7, i8);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.t, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        this.f20105a.add(this.f20107c, obj);
        this.f20107c++;
        return true;
    }
}

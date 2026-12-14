package com.google.android.libraries.navigation.internal.afc;

import java.io.Serializable;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import java.util.Spliterator;

/* JADX INFO: loaded from: classes4.dex */
public class ai extends aj implements Serializable {
    private static final long serialVersionUID = -7046029254386353129L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final la f19622a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final int f19623b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected int f19624c;

    public ai(la laVar, int i7, int i8) {
        this.f19622a = laVar;
        this.f19623b = i7;
        this.f19624c = i8;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.aj, java.util.List
    public final void add(int i7, Object obj) {
        j(i7);
        this.f19622a.add(this.f19623b + i7, obj);
        this.f19624c++;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.aj, java.util.List
    public final boolean addAll(int i7, Collection collection) {
        j(i7);
        this.f19624c += collection.size();
        return this.f19622a.addAll(this.f19623b + i7, collection);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.aj, com.google.android.libraries.navigation.internal.afc.ad, com.google.android.libraries.navigation.internal.afc.kx
    /* JADX INFO: renamed from: b */
    public hj spliterator() {
        la laVar = this.f19622a;
        if (laVar instanceof RandomAccess) {
            return new ae(laVar, this.f19623b, this.f19624c);
        }
        return this instanceof RandomAccess ? new ae(this) : new hq(h(), com.google.android.libraries.navigation.internal.aew.g.a(this), 16464);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.aj
    /* JADX INFO: renamed from: c */
    public la subList(int i7, int i8) {
        j(i7);
        j(i8);
        if (i7 <= i8) {
            return new ai(this, i7, i8);
        }
        throw new IllegalArgumentException(com.google.android.libraries.navigation.internal.b.b.k(i8, i7, "Start index (", ") is greater than end index (", ")"));
    }

    @Override // com.google.android.libraries.navigation.internal.afc.aj, com.google.android.libraries.navigation.internal.afc.la
    /* JADX INFO: renamed from: d */
    public gw listIterator(int i7) {
        j(i7);
        la laVar = this.f19622a;
        return laVar instanceof RandomAccess ? new ah(this, i7) : new ag(this, laVar.listIterator(i7 + this.f19623b));
    }

    @Override // com.google.android.libraries.navigation.internal.afc.aj, com.google.android.libraries.navigation.internal.afc.la
    public final void e(int i7, Object[] objArr, int i8, int i9) {
        j(i7);
        if (i7 + i9 <= size()) {
            this.f19622a.e(this.f19623b + i7, objArr, i8, i9);
            return;
        }
        throw new IndexOutOfBoundsException("End index (" + i7 + i9 + ") is greater than list size (" + size() + ")");
    }

    @Override // com.google.android.libraries.navigation.internal.afc.aj, com.google.android.libraries.navigation.internal.afc.la
    public final void f(int i7, int i8) {
        j(i7);
        j(i8);
        int i9 = this.f19623b;
        this.f19622a.f(i9 + i7, i9 + i8);
        this.f19624c -= i8 - i7;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.aj, com.google.android.libraries.navigation.internal.afc.la
    public final void g(int i7, Object[] objArr, int i8) {
        j(i7);
        this.f19622a.g(this.f19623b + i7, objArr, i8);
    }

    @Override // java.util.List
    public Object get(int i7) {
        k(i7);
        return this.f19622a.get(this.f19623b + i7);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.aj, java.util.List
    public /* bridge */ /* synthetic */ ListIterator listIterator(int i7) {
        return listIterator(i7);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.aj, java.util.List
    public final Object remove(int i7) {
        k(i7);
        this.f19624c--;
        return this.f19622a.remove(this.f19623b + i7);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.aj, java.util.List
    public final Object set(int i7, Object obj) {
        k(i7);
        return this.f19622a.set(this.f19623b + i7, obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f19624c - this.f19623b;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.aj, com.google.android.libraries.navigation.internal.afc.ad, java.util.Collection, java.lang.Iterable
    public /* bridge */ /* synthetic */ Spliterator spliterator() {
        return spliterator();
    }

    @Override // com.google.android.libraries.navigation.internal.afc.aj, java.util.List
    public /* bridge */ /* synthetic */ List subList(int i7, int i8) {
        return subList(i7, i8);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.aj, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        this.f19622a.add(this.f19624c, obj);
        this.f19624c++;
        return true;
    }
}

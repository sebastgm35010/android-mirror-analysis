package com.google.android.libraries.navigation.internal.afd;

import java.io.Serializable;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import java.util.Spliterator;

/* JADX INFO: loaded from: classes4.dex */
public class g extends h implements Serializable {
    private static final long serialVersionUID = -7046029254386353129L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final am f20139a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final int f20140b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected int f20141c;

    public g(am amVar, int i7, int i8) {
        this.f20139a = amVar;
        this.f20140b = i7;
        this.f20141c = i8;
    }

    @Override // com.google.android.libraries.navigation.internal.afd.h, java.util.List
    public final boolean addAll(int i7, Collection collection) {
        C(i7);
        this.f20141c += collection.size();
        return this.f20139a.addAll(this.f20140b + i7, collection);
    }

    @Override // com.google.android.libraries.navigation.internal.afd.h, com.google.android.libraries.navigation.internal.afd.a, com.google.android.libraries.navigation.internal.afd.u
    public ay b() {
        am amVar = this.f20139a;
        if (amVar instanceof RandomAccess) {
            return new c(amVar, this.f20140b, this.f20141c);
        }
        return this instanceof RandomAccess ? new c(this) : new bc(w(), com.google.android.libraries.navigation.internal.aew.g.a(this));
    }

    @Override // com.google.android.libraries.navigation.internal.afd.h, com.google.android.libraries.navigation.internal.afd.a, com.google.android.libraries.navigation.internal.afd.u
    public final boolean e(short s6) {
        int iU = u(s6);
        if (iU == -1) {
            return false;
        }
        this.f20141c--;
        this.f20139a.m(this.f20140b + iU);
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.afd.h, com.google.android.libraries.navigation.internal.afd.a, com.google.android.libraries.navigation.internal.afd.u
    public final void i(short s6) {
        this.f20139a.o(this.f20141c, s6);
        this.f20141c++;
    }

    @Override // com.google.android.libraries.navigation.internal.afd.h
    /* JADX INFO: renamed from: j */
    public am subList(int i7, int i8) {
        C(i7);
        C(i8);
        if (i7 <= i8) {
            return new g(this, i7, i8);
        }
        throw new IllegalArgumentException(com.google.android.libraries.navigation.internal.b.b.k(i8, i7, "Start index (", ") is greater than end index (", ")"));
    }

    @Override // com.google.android.libraries.navigation.internal.afd.h, com.google.android.libraries.navigation.internal.afd.am
    /* JADX INFO: renamed from: k */
    public ao listIterator(int i7) {
        C(i7);
        am amVar = this.f20139a;
        return amVar instanceof RandomAccess ? new f(this, i7) : new e(this, amVar.listIterator(i7 + this.f20140b));
    }

    @Override // com.google.android.libraries.navigation.internal.afd.am
    public short l(int i7) {
        D(i7);
        return this.f20139a.l(this.f20140b + i7);
    }

    @Override // com.google.android.libraries.navigation.internal.afd.h, java.util.List
    public /* bridge */ /* synthetic */ ListIterator listIterator(int i7) {
        return listIterator(i7);
    }

    @Override // com.google.android.libraries.navigation.internal.afd.h, com.google.android.libraries.navigation.internal.afd.am
    public final short m(int i7) {
        D(i7);
        this.f20141c--;
        return this.f20139a.m(this.f20140b + i7);
    }

    @Override // com.google.android.libraries.navigation.internal.afd.h, com.google.android.libraries.navigation.internal.afd.am
    public final short n(int i7, short s6) {
        D(i7);
        return this.f20139a.n(this.f20140b + i7, s6);
    }

    @Override // com.google.android.libraries.navigation.internal.afd.h, com.google.android.libraries.navigation.internal.afd.am
    public final void o(int i7, short s6) {
        C(i7);
        this.f20139a.o(this.f20140b + i7, s6);
        this.f20141c++;
    }

    @Override // com.google.android.libraries.navigation.internal.afd.h, com.google.android.libraries.navigation.internal.afd.am
    public final void p(int i7, short[] sArr, int i8, int i9) {
        C(i7);
        if (i7 + i9 <= size()) {
            this.f20139a.p(this.f20140b + i7, sArr, i8, i9);
            return;
        }
        throw new IndexOutOfBoundsException("End index (" + i7 + i9 + ") is greater than list size (" + size() + ")");
    }

    @Override // com.google.android.libraries.navigation.internal.afd.h, com.google.android.libraries.navigation.internal.afd.am
    public final void q(int i7, int i8) {
        C(i7);
        C(i8);
        int i9 = this.f20140b;
        this.f20139a.q(i9 + i7, i9 + i8);
        this.f20141c -= i8 - i7;
    }

    @Override // com.google.android.libraries.navigation.internal.afd.h
    public final boolean r(int i7, u uVar) {
        C(i7);
        C(i7);
        aj it = uVar.iterator();
        boolean zHasNext = it.hasNext();
        while (it.hasNext()) {
            o(i7, it.d());
            i7++;
        }
        return zHasNext;
    }

    @Override // com.google.android.libraries.navigation.internal.afd.h, com.google.android.libraries.navigation.internal.afd.am
    public final void s(int i7, short[] sArr, int i8) {
        C(i7);
        this.f20139a.s(this.f20140b + i7, sArr, i8);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f20141c - this.f20140b;
    }

    @Override // com.google.android.libraries.navigation.internal.afd.h, com.google.android.libraries.navigation.internal.afd.a, java.util.Collection, java.lang.Iterable
    public /* bridge */ /* synthetic */ Spliterator spliterator() {
        return b();
    }

    @Override // com.google.android.libraries.navigation.internal.afd.h, java.util.List
    public /* bridge */ /* synthetic */ List subList(int i7, int i8) {
        return subList(i7, i8);
    }
}

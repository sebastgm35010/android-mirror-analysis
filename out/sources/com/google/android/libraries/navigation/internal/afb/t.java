package com.google.android.libraries.navigation.internal.afb;

import java.io.Serializable;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import java.util.Spliterator;

/* JADX INFO: loaded from: classes4.dex */
public class t extends u implements Serializable {
    private static final long serialVersionUID = -7046029254386353129L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final gy f19608a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final int f19609b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected int f19610c;

    public t(gy gyVar, int i7, int i8) {
        this.f19608a = gyVar;
        this.f19609b = i7;
        this.f19610c = i8;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.u, java.util.List
    public final boolean addAll(int i7, Collection collection) {
        E(i7);
        this.f19610c += collection.size();
        return this.f19608a.addAll(this.f19609b + i7, collection);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.u, com.google.android.libraries.navigation.internal.afb.n, com.google.android.libraries.navigation.internal.afb.gf, com.google.android.libraries.navigation.internal.afb.he
    /* JADX INFO: renamed from: b */
    public hl spliterator() {
        gy gyVar = this.f19608a;
        if (gyVar instanceof RandomAccess) {
            return new p(gyVar, this.f19609b, this.f19610c);
        }
        return this instanceof RandomAccess ? new p(this) : new hr(y(), com.google.android.libraries.navigation.internal.aew.g.a(this), 16720);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.u, com.google.android.libraries.navigation.internal.afb.n, com.google.android.libraries.navigation.internal.afb.gf
    public final boolean c(long j7) {
        this.f19608a.q(this.f19610c, j7);
        this.f19610c++;
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.u, com.google.android.libraries.navigation.internal.afb.n, com.google.android.libraries.navigation.internal.afb.gf
    public final boolean g(long j7) {
        int iW = w(j7);
        if (iW == -1) {
            return false;
        }
        this.f19610c--;
        this.f19608a.n(this.f19609b + iW);
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.u
    /* JADX INFO: renamed from: l */
    public gy subList(int i7, int i8) {
        E(i7);
        E(i8);
        if (i7 <= i8) {
            return new t(this, i7, i8);
        }
        throw new IllegalArgumentException(com.google.android.libraries.navigation.internal.b.b.k(i8, i7, "Start index (", ") is greater than end index (", ")"));
    }

    @Override // com.google.android.libraries.navigation.internal.afb.u, java.util.List
    public /* bridge */ /* synthetic */ ListIterator listIterator(int i7) {
        return listIterator(i7);
    }

    public long m(int i7) {
        F(i7);
        return this.f19608a.m(this.f19609b + i7);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.u, com.google.android.libraries.navigation.internal.afb.gy
    public final long n(int i7) {
        F(i7);
        this.f19610c--;
        return this.f19608a.n(this.f19609b + i7);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.u, com.google.android.libraries.navigation.internal.afb.gy
    public final long o(int i7, long j7) {
        F(i7);
        return this.f19608a.o(this.f19609b + i7, j7);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.u, com.google.android.libraries.navigation.internal.afb.gy
    /* JADX INFO: renamed from: p */
    public ha listIterator(int i7) {
        E(i7);
        gy gyVar = this.f19608a;
        return gyVar instanceof RandomAccess ? new s(this, i7) : new r(this, gyVar.listIterator(i7 + this.f19609b));
    }

    @Override // com.google.android.libraries.navigation.internal.afb.u, com.google.android.libraries.navigation.internal.afb.gy
    public final void q(int i7, long j7) {
        E(i7);
        this.f19608a.q(this.f19609b + i7, j7);
        this.f19610c++;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.u, com.google.android.libraries.navigation.internal.afb.gy
    public final void r(int i7, long[] jArr, int i8, int i9) {
        E(i7);
        if (i7 + i9 <= size()) {
            this.f19608a.r(this.f19609b + i7, jArr, i8, i9);
            return;
        }
        throw new IndexOutOfBoundsException("End index (" + i7 + i9 + ") is greater than list size (" + size() + ")");
    }

    @Override // com.google.android.libraries.navigation.internal.afb.u, com.google.android.libraries.navigation.internal.afb.gy
    public final void s(int i7, int i8) {
        E(i7);
        E(i8);
        int i9 = this.f19609b;
        this.f19608a.s(i9 + i7, i9 + i8);
        this.f19610c -= i8 - i7;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f19610c - this.f19609b;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.u, com.google.android.libraries.navigation.internal.afb.n, java.util.Collection, java.lang.Iterable, java.util.Set
    public /* bridge */ /* synthetic */ Spliterator spliterator() {
        return spliterator();
    }

    @Override // com.google.android.libraries.navigation.internal.afb.u, java.util.List
    public /* bridge */ /* synthetic */ List subList(int i7, int i8) {
        return subList(i7, i8);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.u
    public final boolean t(int i7, gf gfVar) {
        E(i7);
        E(i7);
        gs it = gfVar.iterator();
        boolean zHasNext = it.hasNext();
        while (it.hasNext()) {
            q(i7, it.nextLong());
            i7++;
        }
        return zHasNext;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.u, com.google.android.libraries.navigation.internal.afb.gy
    public final void u(int i7, long[] jArr, int i8) {
        E(i7);
        this.f19608a.u(this.f19609b + i7, jArr, i8);
    }
}

package com.google.android.libraries.navigation.internal.aex;

import java.io.Serializable;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import java.util.Spliterator;

/* JADX INFO: loaded from: classes4.dex */
public class f extends h implements Serializable {
    private static final long serialVersionUID = -7046029254386353129L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final an f18938a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final int f18939b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected int f18940c;

    public f(an anVar, int i7, int i8) {
        this.f18938a = anVar;
        this.f18939b = i7;
        this.f18940c = i8;
    }

    @Override // com.google.android.libraries.navigation.internal.aex.h, java.util.List
    public final boolean addAll(int i7, Collection collection) {
        D(i7);
        this.f18940c += collection.size();
        return this.f18938a.addAll(this.f18939b + i7, collection);
    }

    @Override // com.google.android.libraries.navigation.internal.aex.h, com.google.android.libraries.navigation.internal.aex.a, com.google.android.libraries.navigation.internal.aex.v
    public bd b() {
        an anVar = this.f18938a;
        if (anVar instanceof RandomAccess) {
            return new g(anVar, this.f18939b, this.f18940c);
        }
        return this instanceof RandomAccess ? new g(this) : new bh(x(), com.google.android.libraries.navigation.internal.aew.g.a(this));
    }

    @Override // com.google.android.libraries.navigation.internal.aex.h, com.google.android.libraries.navigation.internal.aex.a, com.google.android.libraries.navigation.internal.aex.v
    public final boolean c(byte b7) {
        this.f18938a.p(this.f18940c, b7);
        this.f18940c++;
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.aex.h, com.google.android.libraries.navigation.internal.aex.a, com.google.android.libraries.navigation.internal.aex.v
    public final boolean g(byte b7) {
        int iV = v(b7);
        if (iV == -1) {
            return false;
        }
        this.f18940c--;
        this.f18938a.m(this.f18939b + iV);
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.aex.h
    /* JADX INFO: renamed from: k */
    public an subList(int i7, int i8) {
        D(i7);
        D(i8);
        if (i7 <= i8) {
            return new f(this, i7, i8);
        }
        throw new IllegalArgumentException(com.google.android.libraries.navigation.internal.b.b.k(i8, i7, "Start index (", ") is greater than end index (", ")"));
    }

    @Override // com.google.android.libraries.navigation.internal.aex.an
    public byte l(int i7) {
        E(i7);
        return this.f18938a.l(this.f18939b + i7);
    }

    @Override // com.google.android.libraries.navigation.internal.aex.h, java.util.List
    public /* bridge */ /* synthetic */ ListIterator listIterator(int i7) {
        return listIterator(i7);
    }

    @Override // com.google.android.libraries.navigation.internal.aex.h, com.google.android.libraries.navigation.internal.aex.an
    public final byte m(int i7) {
        E(i7);
        this.f18940c--;
        return this.f18938a.m(this.f18939b + i7);
    }

    @Override // com.google.android.libraries.navigation.internal.aex.h, com.google.android.libraries.navigation.internal.aex.an
    public final byte n(int i7, byte b7) {
        E(i7);
        return this.f18938a.n(this.f18939b + i7, b7);
    }

    @Override // com.google.android.libraries.navigation.internal.aex.h, com.google.android.libraries.navigation.internal.aex.an
    /* JADX INFO: renamed from: o */
    public ap listIterator(int i7) {
        D(i7);
        an anVar = this.f18938a;
        return anVar instanceof RandomAccess ? new e(this, i7) : new d(this, anVar.listIterator(i7 + this.f18939b));
    }

    @Override // com.google.android.libraries.navigation.internal.aex.h, com.google.android.libraries.navigation.internal.aex.an
    public final void p(int i7, byte b7) {
        D(i7);
        this.f18938a.p(this.f18939b + i7, b7);
        this.f18940c++;
    }

    @Override // com.google.android.libraries.navigation.internal.aex.h, com.google.android.libraries.navigation.internal.aex.an
    public final void q(int i7, byte[] bArr, int i8, int i9) {
        D(i7);
        if (i7 + i9 <= size()) {
            this.f18938a.q(this.f18939b + i7, bArr, i8, i9);
            return;
        }
        throw new IndexOutOfBoundsException("End index (" + i7 + i9 + ") is greater than list size (" + size() + ")");
    }

    @Override // com.google.android.libraries.navigation.internal.aex.h, com.google.android.libraries.navigation.internal.aex.an
    public final void r(int i7, int i8) {
        D(i7);
        D(i8);
        int i9 = this.f18939b;
        this.f18938a.r(i9 + i7, i9 + i8);
        this.f18940c -= i8 - i7;
    }

    @Override // com.google.android.libraries.navigation.internal.aex.h
    public final boolean s(int i7, v vVar) {
        D(i7);
        D(i7);
        ak it = vVar.iterator();
        boolean zHasNext = it.hasNext();
        while (it.hasNext()) {
            p(i7, it.c());
            i7++;
        }
        return zHasNext;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f18940c - this.f18939b;
    }

    @Override // com.google.android.libraries.navigation.internal.aex.h, com.google.android.libraries.navigation.internal.aex.a, java.util.Collection, java.lang.Iterable
    public /* bridge */ /* synthetic */ Spliterator spliterator() {
        return b();
    }

    @Override // com.google.android.libraries.navigation.internal.aex.h, java.util.List
    public /* bridge */ /* synthetic */ List subList(int i7, int i8) {
        return subList(i7, i8);
    }

    @Override // com.google.android.libraries.navigation.internal.aex.h, com.google.android.libraries.navigation.internal.aex.an
    public final void t(int i7, byte[] bArr, int i8) {
        D(i7);
        this.f18938a.t(this.f18939b + i7, bArr, i8);
    }
}

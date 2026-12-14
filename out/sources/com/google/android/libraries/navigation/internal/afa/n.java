package com.google.android.libraries.navigation.internal.afa;

import java.io.Serializable;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import java.util.Spliterator;

/* JADX INFO: loaded from: classes4.dex */
public class n extends o implements Serializable {
    private static final long serialVersionUID = -7046029254386353129L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final er f19283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final int f19284b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected int f19285c;

    public n(er erVar, int i7, int i8) {
        this.f19283a = erVar;
        this.f19284b = i7;
        this.f19285c = i8;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.o, java.util.List
    public final boolean addAll(int i7, Collection collection) {
        F(i7);
        this.f19285c += collection.size();
        return this.f19283a.addAll(this.f19284b + i7, collection);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.o, com.google.android.libraries.navigation.internal.afa.h, com.google.android.libraries.navigation.internal.afa.Cdo
    /* JADX INFO: renamed from: b */
    public fg spliterator() {
        er erVar = this.f19283a;
        if (erVar instanceof RandomAccess) {
            return new j(erVar, this.f19284b, this.f19285c);
        }
        return this instanceof RandomAccess ? new j(this) : new fn(z(), com.google.android.libraries.navigation.internal.aew.g.a(this), 16720);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.o, com.google.android.libraries.navigation.internal.afa.h, com.google.android.libraries.navigation.internal.afa.Cdo, com.google.android.libraries.navigation.internal.afa.er
    public final boolean c(int i7) {
        this.f19283a.r(this.f19285c, i7);
        this.f19285c++;
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.o, com.google.android.libraries.navigation.internal.afa.h, com.google.android.libraries.navigation.internal.afa.Cdo
    public final boolean h(int i7) {
        int iX = x(i7);
        if (iX == -1) {
            return false;
        }
        this.f19285c--;
        this.f19283a.o(this.f19284b + iX);
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.o, java.util.List
    public /* bridge */ /* synthetic */ ListIterator listIterator(int i7) {
        return listIterator(i7);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.o, com.google.android.libraries.navigation.internal.afa.er
    /* JADX INFO: renamed from: m */
    public er subList(int i7, int i8) {
        F(i7);
        F(i8);
        if (i7 <= i8) {
            return new n(this, i7, i8);
        }
        throw new IllegalArgumentException(com.google.android.libraries.navigation.internal.b.b.k(i8, i7, "Start index (", ") is greater than end index (", ")"));
    }

    public int n(int i7) {
        G(i7);
        return this.f19283a.n(this.f19284b + i7);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.o, com.google.android.libraries.navigation.internal.afa.er
    public final int o(int i7) {
        G(i7);
        this.f19285c--;
        return this.f19283a.o(this.f19284b + i7);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.o, com.google.android.libraries.navigation.internal.afa.er
    public final int p(int i7, int i8) {
        G(i7);
        return this.f19283a.p(this.f19284b + i7, i8);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.o, com.google.android.libraries.navigation.internal.afa.er
    /* JADX INFO: renamed from: q */
    public et listIterator(int i7) {
        F(i7);
        er erVar = this.f19283a;
        return erVar instanceof RandomAccess ? new m(this, i7) : new l(this, erVar.listIterator(i7 + this.f19284b));
    }

    @Override // com.google.android.libraries.navigation.internal.afa.o, com.google.android.libraries.navigation.internal.afa.er
    public final void r(int i7, int i8) {
        F(i7);
        this.f19283a.r(this.f19284b + i7, i8);
        this.f19285c++;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.o, com.google.android.libraries.navigation.internal.afa.er
    public final void s(int i7, int[] iArr, int i8, int i9) {
        F(i7);
        if (i7 + i9 <= size()) {
            this.f19283a.s(this.f19284b + i7, iArr, i8, i9);
            return;
        }
        throw new IndexOutOfBoundsException("End index (" + i7 + i9 + ") is greater than list size (" + size() + ")");
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f19285c - this.f19284b;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.o, com.google.android.libraries.navigation.internal.afa.h, java.util.Collection, java.lang.Iterable
    public /* bridge */ /* synthetic */ Spliterator spliterator() {
        return spliterator();
    }

    @Override // com.google.android.libraries.navigation.internal.afa.o, java.util.List
    public /* bridge */ /* synthetic */ List subList(int i7, int i8) {
        return subList(i7, i8);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.o, com.google.android.libraries.navigation.internal.afa.er
    public final void t(int i7, int i8) {
        F(i7);
        F(i8);
        int i9 = this.f19284b;
        this.f19283a.t(i9 + i7, i9 + i8);
        this.f19285c -= i8 - i7;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.o
    public final boolean u(int i7, Cdo cdo) {
        F(i7);
        F(i7);
        eh ehVarListIterator = cdo.listIterator();
        boolean zHasNext = ehVarListIterator.hasNext();
        while (ehVarListIterator.hasNext()) {
            r(i7, ehVarListIterator.nextInt());
            i7++;
        }
        return zHasNext;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.o, com.google.android.libraries.navigation.internal.afa.er
    public final void v(int i7, int[] iArr, int i8) {
        F(i7);
        this.f19283a.v(this.f19284b + i7, iArr, i8);
    }
}

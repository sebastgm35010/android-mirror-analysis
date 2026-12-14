package com.google.android.libraries.navigation.internal.afa;

import java.util.List;
import java.util.ListIterator;
import java.util.Spliterator;

/* JADX INFO: loaded from: classes4.dex */
final class dd extends k {
    private static final long serialVersionUID = -3185226345314976296L;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ de f19178d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected dd(de deVar, int i7, int i8) {
        super(deVar, i7, i8);
        this.f19178d = deVar;
    }

    private final int[] N() {
        return this.f19178d.f19179a;
    }

    final int L(int[] iArr, int i7, int i8) {
        int i9;
        if (this.f19178d.f19179a == iArr && this.f19284b == i7 && this.f19285c == i8) {
            return 0;
        }
        int i10 = this.f19284b;
        while (true) {
            i9 = this.f19285c;
            if (i10 >= i9 || i10 >= i8) {
                break;
            }
            int iCompare = Integer.compare(this.f19178d.f19179a[i10], iArr[i7]);
            if (iCompare != 0) {
                return iCompare;
            }
            i10++;
            i7++;
        }
        if (i10 < i8) {
            return -1;
        }
        return i10 >= i9 ? 0 : 1;
    }

    final boolean M(int[] iArr, int i7, int i8) {
        if (this.f19178d.f19179a == iArr && this.f19284b == i7 && this.f19285c == i8) {
            return true;
        }
        if (i8 - i7 != size()) {
            return false;
        }
        int i9 = this.f19284b;
        while (i9 < this.f19285c) {
            int i10 = i9 + 1;
            int i11 = i7 + 1;
            if (this.f19178d.f19179a[i9] != iArr[i7]) {
                return false;
            }
            i7 = i11;
            i9 = i10;
        }
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.n, com.google.android.libraries.navigation.internal.afa.o, com.google.android.libraries.navigation.internal.afa.h, com.google.android.libraries.navigation.internal.afa.Cdo
    /* JADX INFO: renamed from: b */
    public final fg spliterator() {
        return new dc(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.o, java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return compareTo((List) obj);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.o, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof List)) {
            return false;
        }
        if (obj instanceof de) {
            de deVar = (de) obj;
            return M(deVar.f19179a, 0, deVar.f19180b);
        }
        if (!(obj instanceof dd)) {
            return super.equals(obj);
        }
        dd ddVar = (dd) obj;
        return M(ddVar.N(), ddVar.f19284b, ddVar.f19285c);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.n, com.google.android.libraries.navigation.internal.afa.o, java.util.List
    public final /* synthetic */ ListIterator listIterator(int i7) {
        return new db(this, i7);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.n, com.google.android.libraries.navigation.internal.afa.er
    public final int n(int i7) {
        G(i7);
        return this.f19178d.f19179a[i7 + this.f19284b];
    }

    @Override // com.google.android.libraries.navigation.internal.afa.n, com.google.android.libraries.navigation.internal.afa.o, com.google.android.libraries.navigation.internal.afa.er
    /* JADX INFO: renamed from: q */
    public final et listIterator(int i7) {
        return new db(this, i7);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.n, com.google.android.libraries.navigation.internal.afa.o, com.google.android.libraries.navigation.internal.afa.h, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Spliterator spliterator() {
        return new dc(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.o
    /* JADX INFO: renamed from: w */
    public final int compareTo(List list) {
        if (list instanceof de) {
            de deVar = (de) list;
            return L(deVar.f19179a, 0, deVar.f19180b);
        }
        if (!(list instanceof dd)) {
            return super.compareTo(list);
        }
        dd ddVar = (dd) list;
        return L(ddVar.N(), ddVar.f19284b, ddVar.f19285c);
    }
}

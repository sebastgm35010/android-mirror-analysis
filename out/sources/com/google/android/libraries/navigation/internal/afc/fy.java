package com.google.android.libraries.navigation.internal.afc;

import java.util.List;
import java.util.ListIterator;
import java.util.Objects;
import java.util.Spliterator;

/* JADX INFO: loaded from: classes4.dex */
final class fy extends p {
    private static final long serialVersionUID = -3185226345314976296L;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ fz f19877d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected fy(fz fzVar, int i7, int i8) {
        super(fzVar, i7, i8);
        this.f19877d = fzVar;
    }

    private final Object[] r() {
        return this.f19877d.f19878a;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.s, com.google.android.libraries.navigation.internal.afc.t, com.google.android.libraries.navigation.internal.afc.m, com.google.android.libraries.navigation.internal.afc.gf, com.google.android.libraries.navigation.internal.afc.hd
    /* JADX INFO: renamed from: c */
    public final hj spliterator() {
        return new fx(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.t, java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return compareTo((List) obj);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.s, com.google.android.libraries.navigation.internal.afc.t, com.google.android.libraries.navigation.internal.afc.gu
    /* JADX INFO: renamed from: d */
    public final gw listIterator(int i7) {
        return new fw(this, i7);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.t, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof List)) {
            return false;
        }
        if (obj instanceof fz) {
            fz fzVar = (fz) obj;
            return q(fzVar.f19878a, 0, fzVar.f19879b);
        }
        if (!(obj instanceof fy)) {
            return super.equals(obj);
        }
        fy fyVar = (fy) obj;
        return q(fyVar.r(), fyVar.f20106b, fyVar.f20107c);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.s, java.util.List
    public final Object get(int i7) {
        l(i7);
        return this.f19877d.f19878a[i7 + this.f20106b];
    }

    @Override // com.google.android.libraries.navigation.internal.afc.t
    /* JADX INFO: renamed from: h */
    public final int compareTo(List list) {
        if (list instanceof fz) {
            fz fzVar = (fz) list;
            return p(fzVar.f19878a, 0, fzVar.f19879b);
        }
        if (!(list instanceof fy)) {
            return super.compareTo(list);
        }
        fy fyVar = (fy) list;
        return p(fyVar.r(), fyVar.f20106b, fyVar.f20107c);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.s, com.google.android.libraries.navigation.internal.afc.t, java.util.List
    public final /* synthetic */ ListIterator listIterator(int i7) {
        return new fw(this, i7);
    }

    final int p(Object[] objArr, int i7, int i8) {
        int i9;
        int i10 = this.f20106b;
        while (true) {
            i9 = this.f20107c;
            if (i10 >= i9 || i10 >= i8) {
                break;
            }
            int iCompareTo = ((Comparable) this.f19877d.f19878a[i10]).compareTo(objArr[i7]);
            if (iCompareTo != 0) {
                return iCompareTo;
            }
            i10++;
            i7++;
        }
        if (i10 < i8) {
            return -1;
        }
        return i10 >= i9 ? 0 : 1;
    }

    final boolean q(Object[] objArr, int i7, int i8) {
        if (this.f19877d.f19878a == objArr && this.f20106b == i7 && this.f20107c == i8) {
            return true;
        }
        if (i8 - i7 != size()) {
            return false;
        }
        int i9 = this.f20106b;
        while (i9 < this.f20107c) {
            int i10 = i9 + 1;
            int i11 = i7 + 1;
            if (!Objects.equals(this.f19877d.f19878a[i9], objArr[i7])) {
                return false;
            }
            i7 = i11;
            i9 = i10;
        }
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.s, com.google.android.libraries.navigation.internal.afc.t, com.google.android.libraries.navigation.internal.afc.m, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Spliterator spliterator() {
        return new fx(this);
    }
}

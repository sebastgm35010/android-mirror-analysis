package com.google.android.libraries.navigation.internal.afd;

import java.util.List;
import java.util.ListIterator;
import java.util.Spliterator;

/* JADX INFO: loaded from: classes4.dex */
final class n extends d {
    private static final long serialVersionUID = -3185226345314976296L;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ o f20152d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected n(o oVar, int i7, int i8) {
        super(oVar, i7, i8);
        this.f20152d = oVar;
    }

    private final short[] K() {
        return this.f20152d.f20153a;
    }

    final int I(short[] sArr, int i7, int i8) {
        int i9;
        if (this.f20152d.f20153a == sArr && this.f20140b == i7 && this.f20141c == i8) {
            return 0;
        }
        int i10 = this.f20140b;
        while (true) {
            i9 = this.f20141c;
            if (i10 >= i9 || i10 >= i8) {
                break;
            }
            int iCompare = Short.compare(this.f20152d.f20153a[i10], sArr[i7]);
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

    final boolean J(short[] sArr, int i7, int i8) {
        if (this.f20152d.f20153a == sArr && this.f20140b == i7 && this.f20141c == i8) {
            return true;
        }
        if (i8 - i7 != size()) {
            return false;
        }
        int i9 = this.f20140b;
        while (i9 < this.f20141c) {
            int i10 = i9 + 1;
            int i11 = i7 + 1;
            if (this.f20152d.f20153a[i9] != sArr[i7]) {
                return false;
            }
            i7 = i11;
            i9 = i10;
        }
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.afd.g, com.google.android.libraries.navigation.internal.afd.h, com.google.android.libraries.navigation.internal.afd.a, com.google.android.libraries.navigation.internal.afd.u
    public final ay b() {
        return new m(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afd.h, java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return compareTo((List) obj);
    }

    @Override // com.google.android.libraries.navigation.internal.afd.h, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof List)) {
            return false;
        }
        if (obj instanceof o) {
            o oVar = (o) obj;
            return J(oVar.f20153a, 0, oVar.f20154b);
        }
        if (!(obj instanceof n)) {
            return super.equals(obj);
        }
        n nVar = (n) obj;
        return J(nVar.K(), nVar.f20140b, nVar.f20141c);
    }

    @Override // com.google.android.libraries.navigation.internal.afd.g, com.google.android.libraries.navigation.internal.afd.h, com.google.android.libraries.navigation.internal.afd.am
    /* JADX INFO: renamed from: k */
    public final ao listIterator(int i7) {
        return new l(this, i7);
    }

    @Override // com.google.android.libraries.navigation.internal.afd.g, com.google.android.libraries.navigation.internal.afd.am
    public final short l(int i7) {
        D(i7);
        return this.f20152d.f20153a[i7 + this.f20140b];
    }

    @Override // com.google.android.libraries.navigation.internal.afd.g, com.google.android.libraries.navigation.internal.afd.h, java.util.List
    public final /* synthetic */ ListIterator listIterator(int i7) {
        return new l(this, i7);
    }

    @Override // com.google.android.libraries.navigation.internal.afd.g, com.google.android.libraries.navigation.internal.afd.h, com.google.android.libraries.navigation.internal.afd.a, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Spliterator spliterator() {
        return new m(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afd.h
    /* JADX INFO: renamed from: t */
    public final int compareTo(List list) {
        if (list instanceof o) {
            o oVar = (o) list;
            return I(oVar.f20153a, 0, oVar.f20154b);
        }
        if (!(list instanceof n)) {
            return super.compareTo(list);
        }
        n nVar = (n) list;
        return I(nVar.K(), nVar.f20140b, nVar.f20141c);
    }
}

package com.google.android.libraries.navigation.internal.afb;

import java.util.List;
import java.util.ListIterator;
import java.util.Spliterator;

/* JADX INFO: loaded from: classes4.dex */
final class fu extends q {
    private static final long serialVersionUID = -3185226345314976296L;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ fv f19539d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected fu(fv fvVar, int i7, int i8) {
        super(fvVar, i7, i8);
        this.f19539d = fvVar;
    }

    private final long[] M() {
        return this.f19539d.f19540a;
    }

    final int K(long[] jArr, int i7, int i8) {
        int i9;
        if (this.f19539d.f19540a == jArr && this.f19609b == i7 && this.f19610c == i8) {
            return 0;
        }
        int i10 = this.f19609b;
        while (true) {
            i9 = this.f19610c;
            if (i10 >= i9 || i10 >= i8) {
                break;
            }
            int iCompare = Long.compare(this.f19539d.f19540a[i10], jArr[i7]);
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

    final boolean L(long[] jArr, int i7, int i8) {
        if (this.f19539d.f19540a == jArr && this.f19609b == i7 && this.f19610c == i8) {
            return true;
        }
        if (i8 - i7 != size()) {
            return false;
        }
        int i9 = this.f19609b;
        while (i9 < this.f19610c) {
            int i10 = i9 + 1;
            long j7 = this.f19539d.f19540a[i9];
            int i11 = i7 + 1;
            if (j7 != jArr[i7]) {
                return false;
            }
            i7 = i11;
            i9 = i10;
        }
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.t, com.google.android.libraries.navigation.internal.afb.u, com.google.android.libraries.navigation.internal.afb.n, com.google.android.libraries.navigation.internal.afb.gf, com.google.android.libraries.navigation.internal.afb.he
    /* JADX INFO: renamed from: b */
    public final hl spliterator() {
        return new ft(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.u, java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return compareTo((List) obj);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.u, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof List)) {
            return false;
        }
        if (obj instanceof fv) {
            fv fvVar = (fv) obj;
            return L(fvVar.f19540a, 0, fvVar.f19541b);
        }
        if (!(obj instanceof fu)) {
            return super.equals(obj);
        }
        fu fuVar = (fu) obj;
        return L(fuVar.M(), fuVar.f19609b, fuVar.f19610c);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.t, com.google.android.libraries.navigation.internal.afb.u, java.util.List
    public final /* synthetic */ ListIterator listIterator(int i7) {
        return new fs(this, i7);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.t, com.google.android.libraries.navigation.internal.afb.gy
    public final long m(int i7) {
        F(i7);
        return this.f19539d.f19540a[i7 + this.f19609b];
    }

    @Override // com.google.android.libraries.navigation.internal.afb.t, com.google.android.libraries.navigation.internal.afb.u, com.google.android.libraries.navigation.internal.afb.gy
    /* JADX INFO: renamed from: p */
    public final ha listIterator(int i7) {
        return new fs(this, i7);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.t, com.google.android.libraries.navigation.internal.afb.u, com.google.android.libraries.navigation.internal.afb.n, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Spliterator spliterator() {
        return new ft(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.u
    /* JADX INFO: renamed from: v */
    public final int compareTo(List list) {
        if (list instanceof fv) {
            fv fvVar = (fv) list;
            return K(fvVar.f19540a, 0, fvVar.f19541b);
        }
        if (!(list instanceof fu)) {
            return super.compareTo(list);
        }
        fu fuVar = (fu) list;
        return K(fuVar.M(), fuVar.f19609b, fuVar.f19610c);
    }
}

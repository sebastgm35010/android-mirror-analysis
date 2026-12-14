package com.google.android.libraries.navigation.internal.afc;

import java.util.List;
import java.util.ListIterator;
import java.util.Spliterator;

/* JADX INFO: loaded from: classes4.dex */
final class ks extends af {
    private static final long serialVersionUID = -3185226345314976296L;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ kt f20088d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected ks(kt ktVar, int i7, int i8) {
        super(ktVar, i7, i8);
        this.f20088d = ktVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ai, com.google.android.libraries.navigation.internal.afc.aj, com.google.android.libraries.navigation.internal.afc.ad, com.google.android.libraries.navigation.internal.afc.kx
    /* JADX INFO: renamed from: b */
    public final hj spliterator() {
        return new kr(this);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ai, com.google.android.libraries.navigation.internal.afc.aj, com.google.android.libraries.navigation.internal.afc.la
    /* JADX INFO: renamed from: d */
    public final gw listIterator(int i7) {
        return new kq(this, i7);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.aj, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof List)) {
            return false;
        }
        if (obj instanceof kt) {
            kt ktVar = (kt) obj;
            return o(ktVar.f20089a, 0, ktVar.f20090b);
        }
        if (!(obj instanceof ks)) {
            return super.equals(obj);
        }
        ks ksVar = (ks) obj;
        kt ktVar2 = ksVar.f20088d;
        return o(ktVar2.f20089a, ksVar.f19623b, ksVar.f19624c);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ai, java.util.List
    public final Object get(int i7) {
        k(i7);
        return this.f20088d.f20089a[i7 + this.f19623b];
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ai, com.google.android.libraries.navigation.internal.afc.aj, java.util.List
    public final /* synthetic */ ListIterator listIterator(int i7) {
        return new kq(this, i7);
    }

    final boolean o(Object[] objArr, int i7, int i8) {
        if (this.f20088d.f20089a == objArr && this.f19623b == i7 && this.f19624c == i8) {
            return true;
        }
        if (i8 - i7 != size()) {
            return false;
        }
        int i9 = this.f19623b;
        while (i9 < this.f19624c) {
            int i10 = i9 + 1;
            int i11 = i7 + 1;
            if (this.f20088d.f20089a[i9] != objArr[i7]) {
                return false;
            }
            i7 = i11;
            i9 = i10;
        }
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ai, com.google.android.libraries.navigation.internal.afc.aj, com.google.android.libraries.navigation.internal.afc.ad, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Spliterator spliterator() {
        return new kr(this);
    }
}

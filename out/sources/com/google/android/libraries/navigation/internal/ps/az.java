package com.google.android.libraries.navigation.internal.ps;

import com.google.android.libraries.navigation.internal.ace.eq;
import com.google.android.libraries.navigation.internal.ace.er;
import com.google.android.libraries.navigation.internal.ace.fe;
import com.google.android.libraries.navigation.internal.ace.gc;
import com.google.android.libraries.navigation.internal.ace.jh;

/* JADX INFO: loaded from: classes4.dex */
public final class az {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f32483a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f32484b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32485c = 0;

    public final az a(com.google.android.libraries.navigation.internal.ace.ao aoVar) {
        int i7 = aoVar.f11486b;
        int i8 = i7 & 256;
        int i9 = i7 & 128;
        long j7 = aoVar.f11494j;
        int i10 = aoVar.f11493i;
        com.google.android.libraries.navigation.internal.adh.bh bhVarS = com.google.android.libraries.navigation.internal.adh.bi.s(er.f11940b);
        aoVar.h(bhVarS);
        Object objK = aoVar.A.k(bhVarS.f15126d);
        Object objC = objK == null ? bhVarS.f15124b : bhVarS.c(objK);
        f(i8 != 0, j7, i9 != 0, i10, (eq) objC);
        return this;
    }

    public final az b(fe feVar) {
        int i7 = feVar.f12016b;
        int i8 = i7 & 512;
        int i9 = i7 & 256;
        long j7 = feVar.f12028n;
        int i10 = feVar.f12027m;
        com.google.android.libraries.navigation.internal.adh.bh bhVarS = com.google.android.libraries.navigation.internal.adh.bi.s(er.f11944f);
        feVar.h(bhVarS);
        Object objK = feVar.A.k(bhVarS.f15126d);
        Object objC = objK == null ? bhVarS.f15124b : bhVarS.c(objK);
        f(i8 != 0, j7, i9 != 0, i10, (eq) objC);
        return this;
    }

    public final az c(gc gcVar) {
        int i7 = gcVar.f12113b;
        int i8 = i7 & 16;
        int i9 = i7 & 8;
        long j7 = gcVar.f12118g;
        int i10 = gcVar.f12117f;
        com.google.android.libraries.navigation.internal.adh.bh bhVarS = com.google.android.libraries.navigation.internal.adh.bi.s(er.f11939a);
        gcVar.h(bhVarS);
        Object objK = gcVar.A.k(bhVarS.f15126d);
        Object objC = objK == null ? bhVarS.f15124b : bhVarS.c(objK);
        f(i8 != 0, j7, i9 != 0, i10, (eq) objC);
        return this;
    }

    public final az d(jh jhVar) {
        int i7 = jhVar.f12409b;
        int i8 = i7 & 32;
        int i9 = i7 & 16;
        long j7 = jhVar.f12415h;
        int i10 = jhVar.f12414g;
        com.google.android.libraries.navigation.internal.adh.bh bhVarS = com.google.android.libraries.navigation.internal.adh.bi.s(er.f11950l);
        jhVar.h(bhVarS);
        Object objK = jhVar.A.k(bhVarS.f15126d);
        Object objC = objK == null ? bhVarS.f15124b : bhVarS.c(objK);
        f(i8 != 0, j7, i9 != 0, i10, (eq) objC);
        return this;
    }

    public final ba e() {
        return new ba(this.f32483a, this.f32484b, this.f32485c);
    }

    public final void f(boolean z6, long j7, boolean z7, int i7, eq eqVar) {
        if (true != z6) {
            j7 = -1;
        }
        this.f32483a = j7;
        if (true != z7) {
            i7 = -1;
        }
        this.f32484b = i7;
        this.f32485c = (eqVar.f11937b & 1) != 0 ? eqVar.f11938c : 0;
    }
}

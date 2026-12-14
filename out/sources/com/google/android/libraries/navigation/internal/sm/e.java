package com.google.android.libraries.navigation.internal.sm;

import com.google.android.libraries.navigation.internal.acv.al;
import com.google.android.libraries.navigation.internal.bs.bc;
import com.google.android.libraries.navigation.internal.bs.bd;
import com.google.android.libraries.navigation.internal.bs.bn;
import com.google.android.libraries.navigation.internal.bs.bp;
import com.google.android.libraries.navigation.internal.ya.ak;
import com.google.android.libraries.navigation.internal.ya.am;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yv.ex;

/* JADX INFO: loaded from: classes4.dex */
final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final aa f35728a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f35729b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f35731d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f35732e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f35733f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public bc f35734g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public al f35735h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f35736i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f35737j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.mb.b f35738k;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f35743p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f35744q;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f35739l = Long.MAX_VALUE;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f35740m = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f35730c = "";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f35741n = -1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f35742o = -1;

    public e(com.google.android.libraries.navigation.internal.mb.b bVar, aa aaVar) {
        this.f35738k = bVar;
        this.f35728a = aaVar;
        al alVarB = al.b(aaVar.f35689a.A);
        this.f35735h = alVarB == null ? al.DRIVE : alVarB;
    }

    final int a() {
        ar.k(c());
        return this.f35740m;
    }

    final void b(com.google.android.libraries.navigation.internal.di.o oVar) {
        long jK = oVar.k();
        if (this.f35728a.f35689a.f41838w > 0 && !e(oVar)) {
            this.f35739l = Long.MAX_VALUE;
        } else if (this.f35739l == Long.MAX_VALUE) {
            ex exVar = this.f35728a.f35689a;
            this.f35739l = jK + (((long) exVar.f41838w) * ((long) exVar.f41821f));
        }
    }

    final boolean c() {
        return this.f35734g != null;
    }

    final boolean d() {
        return !this.f35737j || this.f35744q;
    }

    final boolean e(com.google.android.libraries.navigation.internal.di.o oVar) {
        return oVar.C() && this.f35741n >= 0 && oVar.o().f22605i.g(this.f35741n) && oVar.o().f22605i.c(this.f35741n) * 100.0d >= ((double) this.f35728a.f35689a.f41835t);
    }

    final boolean f(com.google.android.libraries.navigation.internal.sn.m mVar) {
        int iC;
        int i7;
        bp bpVar;
        com.google.android.libraries.navigation.internal.rg.b bVarC = mVar.c();
        bd bdVar = bVarC.f34054b;
        long jC = this.f35738k.c();
        long j7 = this.f35739l;
        int iA = com.google.android.libraries.navigation.internal.ut.a.a(this.f35728a.f35691c, bdVar.f20996x);
        if (iA != this.f35729b) {
            this.f35729b = iA;
        }
        int i8 = bdVar.f20997y;
        if (i8 != this.f35740m) {
            this.f35740m = i8;
        }
        String str = bdVar.f20998z;
        if (!am.a(str, this.f35730c)) {
            this.f35730c = str;
        }
        bn bnVar = bVarC.f34055c;
        boolean z6 = false;
        if (bnVar == null) {
            iC = 0;
        } else {
            iC = com.google.android.libraries.navigation.internal.ut.a.c(this.f35728a.f35691c, bnVar.L);
        }
        if (iC != this.f35731d) {
            this.f35731d = iC;
        }
        int i9 = (bnVar == null || (bpVar = bnVar.f21034b) == null) ? -1 : bpVar.f21062b;
        if (i9 != this.f35732e) {
            this.f35732e = i9;
        }
        int i10 = bnVar != null ? bnVar.f21041i : -1;
        if (i10 != this.f35733f) {
            this.f35733f = i10;
        }
        long j8 = bdVar.W;
        if (j8 != this.f35741n) {
            this.f35741n = j8;
        }
        bc bcVar = bdVar.O;
        if (bcVar != this.f35734g) {
            this.f35734g = bcVar;
        }
        al alVar = bdVar.f20980h;
        if (!alVar.equals(this.f35735h)) {
            this.f35735h = alVar;
        }
        int iA2 = (int) bVarC.a();
        if (iA2 != this.f35736i) {
            this.f35736i = iA2;
        }
        int i11 = bVarC.f34061i;
        int i12 = i11 != -1 ? i11 : -1;
        if (i12 != this.f35742o) {
            this.f35742o = i12;
        }
        boolean z7 = jC >= j7;
        if (!this.f35743p && this.f35736i < this.f35728a.f35693e && z7) {
            this.f35743p = true;
        }
        if (!this.f35737j && this.f35736i >= this.f35728a.f35693e && z7 && this.f35743p) {
            this.f35737j = true;
        }
        if (!this.f35744q && (i7 = this.f35742o) >= 0 && i7 < this.f35728a.f35694f) {
            this.f35744q = true;
            z6 = true;
        }
        ak akVarB = com.google.android.libraries.navigation.internal.ya.al.b(this);
        akVarB.g("activeEiHash", Integer.toHexString(this.f35729b));
        ak akVarC = akVarB.c("activeTripIndex", this.f35740m);
        akVarC.g("activeTripIdForLogging", this.f35730c);
        akVarC.g("activeStepHash", Integer.toHexString(this.f35731d));
        ak akVarD = akVarC.d("activeTripId", this.f35741n);
        akVarD.g("activeTripSource", this.f35734g);
        akVarD.g("travelMode", this.f35735h);
        akVarD.c("startToCurrentM", this.f35736i).c("currentToEndM", this.f35742o).e("wasInStartScrubbingZone", this.f35743p).e("hasLeftStartScrubbingZone", this.f35737j).e("hasEnteredEndScrubbingZone", this.f35744q);
        return z6;
    }

    public final String toString() {
        ak akVarB = com.google.android.libraries.navigation.internal.ya.al.b(this);
        akVarB.h();
        ak akVarC = akVarB.d("trustworthyHorizonRelativeMs", this.f35739l).c("activeEiHash", this.f35729b).c("activeTripIndex", this.f35740m);
        akVarC.g("activeTripIdForLogging", this.f35730c);
        ak akVarD = akVarC.c("activeStepHash", this.f35731d).d("activeTripId", this.f35741n);
        akVarD.g("activeTripSource", this.f35734g);
        akVarD.g("travelMode", this.f35735h);
        return akVarD.c("startToCurrentM", this.f35736i).c("currentToEndM", this.f35742o).e("wasInStartScrubbingZone", this.f35743p).e("hasLeftStartScrubbingZone", this.f35737j).e("hasEnteredEndScrubbingZone", this.f35744q).toString();
    }
}

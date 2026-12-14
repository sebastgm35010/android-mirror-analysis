package com.google.android.libraries.navigation.internal.bs;

import java.util.Arrays;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class ad implements bg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.geo.mapcore.api.model.ak f20884a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final bd f20885b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final double[] f20886c;

    public ad(bd route) {
        Intrinsics.j(route, "route");
        this.f20885b = route;
        com.google.android.libraries.geo.mapcore.api.model.ak akVar = route.f20983k;
        if (akVar.e() > 1) {
            this.f20884a = akVar;
            this.f20886c = route.E;
            return;
        }
        List listP = akVar.p();
        Intrinsics.i(listP, "getVertices(...)");
        com.google.android.libraries.geo.mapcore.api.model.z zVar = (com.google.android.libraries.geo.mapcore.api.model.z) CollectionsKt___CollectionsKt.i0(listP);
        zVar = zVar == null ? new com.google.android.libraries.geo.mapcore.api.model.z(0, 0) : zVar;
        com.google.android.libraries.geo.mapcore.api.model.ak akVarL = com.google.android.libraries.geo.mapcore.api.model.ak.l(kotlin.collections.f.n(zVar, new com.google.android.libraries.geo.mapcore.api.model.z(zVar.f3783a + 1, zVar.f3784b + 1)));
        this.f20884a = akVarL;
        this.f20886c = new double[]{0.0d, akVarL.d(0)};
        akVarL.c(0);
    }

    @Override // com.google.android.libraries.navigation.internal.bs.bg
    public final int a(bn step) {
        Intrinsics.j(step, "step");
        com.google.android.libraries.geo.mapcore.api.model.ak akVar = this.f20884a;
        int i7 = step.f21043k;
        if (i7 < akVar.e() && Intrinsics.e(this.f20884a.p().get(i7), step.f21035c)) {
            return step.f21043k;
        }
        return -1;
    }

    @Override // com.google.android.libraries.navigation.internal.bs.bg
    public final /* synthetic */ com.google.android.libraries.geo.mapcore.api.model.z b(bn bnVar) {
        return bf.a(this, bnVar);
    }

    @Override // com.google.android.libraries.navigation.internal.bs.bg
    public final com.google.android.libraries.geo.mapcore.api.model.ak c(double d7, double d8) {
        if (d8 < 0.0d) {
            return null;
        }
        com.google.android.libraries.navigation.internal.bh.e eVarG = g(d7);
        com.google.android.libraries.navigation.internal.bh.e eVarG2 = g(d7 + d8);
        double dA = eVarG.a();
        double dA2 = eVarG2.a();
        if (dA > 0.0d || dA2 < 0.0d) {
            return null;
        }
        return eVarG.c().e(eVarG2.c());
    }

    @Override // com.google.android.libraries.navigation.internal.bs.bg
    public final com.google.android.libraries.geo.mapcore.api.model.ak d() {
        return this.f20884a;
    }

    @Override // com.google.android.libraries.navigation.internal.bs.bg
    public final com.google.android.libraries.geo.mapcore.api.model.au e() {
        bn bnVarU = this.f20885b.u();
        if (bnVarU == null || a(bnVarU) == -1) {
            return null;
        }
        return this.f20885b.C();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ad) {
            return this.f20885b.W == ((ad) obj).f20885b.W;
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.bs.bg
    public final void f() {
    }

    public final com.google.android.libraries.navigation.internal.bh.e g(double d7) {
        if (d7 < 0.0d) {
            com.google.android.libraries.navigation.internal.bh.e eVarB = com.google.android.libraries.navigation.internal.bh.e.f20518a.b(this.f20884a, 0, d7);
            Intrinsics.g(eVarB);
            return eVarB;
        }
        int iBinarySearch = Arrays.binarySearch(this.f20886c, d7);
        if (iBinarySearch >= 0) {
            com.google.android.libraries.navigation.internal.bh.e eVarA = com.google.android.libraries.navigation.internal.bh.e.f20518a.a(this.f20884a, iBinarySearch, 0.0d);
            Intrinsics.g(eVarA);
            return eVarA;
        }
        int iMin = Math.min((~iBinarySearch) - 1, this.f20884a.e() - 1);
        if (iMin < 0) {
            throw new IllegalStateException("Check failed.");
        }
        com.google.android.libraries.navigation.internal.bh.e eVarB2 = com.google.android.libraries.navigation.internal.bh.e.f20518a.b(this.f20884a, iMin, d7 - this.f20886c[iMin]);
        Intrinsics.g(eVarB2);
        return eVarB2;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f20885b.W)});
    }
}

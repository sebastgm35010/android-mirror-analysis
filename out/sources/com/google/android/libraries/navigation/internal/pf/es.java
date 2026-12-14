package com.google.android.libraries.navigation.internal.pf;

/* JADX INFO: loaded from: classes4.dex */
public final class es implements aa {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.pi.b f31790b = new com.google.android.libraries.navigation.internal.pi.b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.geo.mapcore.api.model.bg f31791c = new com.google.android.libraries.geo.mapcore.api.model.bg();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float[] f31792d = new float[8];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.gb.k f31793e = new com.google.android.libraries.navigation.internal.gb.k(20);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.afa.bj f31789a = new com.google.android.libraries.navigation.internal.afa.bz();

    public static int b(com.google.android.libraries.navigation.internal.ace.ed edVar) {
        com.google.android.libraries.navigation.internal.adh.bh bhVar = com.google.android.libraries.navigation.internal.acj.k.f12999a;
        com.google.android.libraries.navigation.internal.adh.bh bhVarS = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar);
        edVar.h(bhVarS);
        Object objK = edVar.A.k(bhVarS.f15126d);
        if ((((com.google.android.libraries.navigation.internal.acj.x) (objK == null ? bhVarS.f15124b : bhVarS.c(objK))).f13033b & 16) == 0) {
            return 0;
        }
        com.google.android.libraries.navigation.internal.adh.bh bhVarS2 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar);
        edVar.h(bhVarS2);
        Object objK2 = edVar.A.k(bhVarS2.f15126d);
        com.google.android.libraries.navigation.internal.acj.s sVar = ((com.google.android.libraries.navigation.internal.acj.x) (objK2 == null ? bhVarS2.f15124b : bhVarS2.c(objK2))).f13039h;
        if (sVar == null) {
            sVar = com.google.android.libraries.navigation.internal.acj.s.f13015a;
        }
        if ((sVar.f13017b & 2) == 0) {
            return 0;
        }
        com.google.android.libraries.navigation.internal.adh.bh bhVarS3 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar);
        edVar.h(bhVarS3);
        Object objK3 = edVar.A.k(bhVarS3.f15126d);
        com.google.android.libraries.navigation.internal.acj.s sVar2 = ((com.google.android.libraries.navigation.internal.acj.x) (objK3 == null ? bhVarS3.f15124b : bhVarS3.c(objK3))).f13039h;
        if (sVar2 == null) {
            sVar2 = com.google.android.libraries.navigation.internal.acj.s.f13015a;
        }
        return sVar2.f13018c;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.aa
    public final void a(ej ejVar) {
        er erVarC;
        int iB = b(ejVar.n());
        if (iB == 0 || !this.f31789a.c(iB) || (erVarC = c(ejVar)) == null) {
            return;
        }
        erVarC.f31786a = org.joda.time.b.o();
        et etVar = (et) this.f31789a.p(iB);
        if (!etVar.f31796c.contains(erVarC)) {
            etVar.f31795b++;
        }
        etVar.f31797d.add(erVarC);
    }

    public final er c(ej ejVar) {
        er erVar = (er) this.f31793e.f(ejVar.n());
        if (erVar != null) {
            return erVar;
        }
        if (!ejVar.g().h()) {
            return null;
        }
        com.google.android.libraries.geo.mapcore.api.model.j jVarF = ejVar.f();
        com.google.android.libraries.navigation.internal.ps.c cVar = ((m) ejVar.g()).f31816a;
        com.google.android.libraries.navigation.internal.ya.ar.q(cVar);
        com.google.android.libraries.navigation.internal.ace.ed edVarN = ejVar.n();
        com.google.android.libraries.navigation.internal.adh.bh bhVarS = com.google.android.libraries.navigation.internal.adh.bi.s(com.google.android.libraries.navigation.internal.ace.bh.ab);
        edVarN.h(bhVarS);
        Object objK = edVarN.A.k(bhVarS.f15126d);
        com.google.android.libraries.navigation.internal.adh.bz bzVar = ((com.google.android.libraries.navigation.internal.ace.dn) (objK == null ? bhVarS.f15124b : bhVarS.c(objK))).f11799b;
        er erVar2 = new er(jVarF, cVar.f32601a);
        this.f31793e.m(ejVar.n(), erVar2);
        return erVar2;
    }

    public final boolean d(com.google.android.libraries.geo.mapcore.api.model.z zVar, com.google.android.libraries.navigation.internal.pi.a aVar, com.google.android.libraries.navigation.internal.oj.t tVar, int i7) {
        if (!com.google.android.libraries.navigation.internal.oj.j.n(tVar, zVar, this.f31791c, this.f31792d)) {
            return false;
        }
        com.google.android.libraries.navigation.internal.pi.b bVar = this.f31790b;
        com.google.android.libraries.geo.mapcore.api.model.bg bgVar = this.f31791c;
        float f7 = i7 / 2.0f;
        bVar.g(bgVar.f3713b, bgVar.f3714c, 0.0d, f7, f7);
        return this.f31790b.e(aVar);
    }
}

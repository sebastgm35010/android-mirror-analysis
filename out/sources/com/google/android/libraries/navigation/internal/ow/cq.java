package com.google.android.libraries.navigation.internal.ow;

import android.util.SparseIntArray;

/* JADX INFO: loaded from: classes4.dex */
public final class cq implements com.google.android.libraries.navigation.internal.pk.g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.pf.da f30526c = com.google.android.libraries.navigation.internal.pf.di.f31717a;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final he f30527a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.ps.v f30528b;

    public cq(he heVar) {
        this.f30527a = heVar;
        this.f30528b = heVar.r();
    }

    private static com.google.android.libraries.navigation.internal.ps.bn f(int i7, com.google.android.libraries.navigation.internal.ps.v vVar) {
        return vVar == null ? com.google.android.libraries.navigation.internal.ps.bn.f32553a : vVar.f32778c.b(i7);
    }

    private final com.google.android.libraries.navigation.internal.ps.bn g(com.google.android.libraries.navigation.internal.pf.ej ejVar, com.google.android.libraries.navigation.internal.afa.ey eyVar) {
        com.google.android.libraries.navigation.internal.ace.ed edVarN = ejVar.n();
        com.google.android.libraries.navigation.internal.ace.eq eqVarO = ejVar.o();
        com.google.android.libraries.navigation.internal.ps.v vVarJ = ejVar.j();
        com.google.android.libraries.navigation.internal.ps.bn bnVar = com.google.android.libraries.navigation.internal.ps.bn.f32553a;
        int i7 = eqVarO.f11938c;
        if (i7 != 0) {
            if (vVarJ == null) {
                vVarJ = this.f30528b;
            }
            com.google.android.libraries.navigation.internal.ps.bn bnVarH = h(f(i7, vVarJ).f32558b, eyVar, vVarJ);
            long j7 = bnVarH.f32558b;
            return bnVarH;
        }
        int i8 = edVarN.f11868b;
        if ((i8 & 16384) == 0) {
            return (i8 & 8192) == 0 ? bnVar : this.f30527a.s(ejVar.c()).k(edVarN.f11878l);
        }
        com.google.android.libraries.navigation.internal.ps.bn bnVarH2 = h(edVarN.f11879m, eyVar, vVarJ);
        return edVarN.f11879m != bnVarH2.f32558b ? bnVarH2 : bnVarH2;
    }

    private static com.google.android.libraries.navigation.internal.ps.bn h(long j7, com.google.android.libraries.navigation.internal.afa.ey eyVar, com.google.android.libraries.navigation.internal.ps.v vVar) {
        if (vVar == null) {
            return com.google.android.libraries.navigation.internal.ps.bn.f32553a;
        }
        return vVar.f32778c.c(he.p(j7, eyVar, vVar.f32779d));
    }

    @Override // com.google.android.libraries.navigation.internal.pk.g
    public final com.google.android.libraries.navigation.internal.ps.ai a(com.google.android.libraries.navigation.internal.ace.dp dpVar, com.google.android.libraries.navigation.internal.pf.ej ejVar, int i7) {
        return b(dpVar, ejVar, new com.google.android.libraries.navigation.internal.afa.fb(com.google.android.libraries.navigation.internal.pf.eh.a(ejVar.n())), i7);
    }

    @Override // com.google.android.libraries.navigation.internal.pk.g
    public final com.google.android.libraries.navigation.internal.ps.ai b(com.google.android.libraries.navigation.internal.ace.dp dpVar, com.google.android.libraries.navigation.internal.pf.ej ejVar, com.google.android.libraries.navigation.internal.afa.ey eyVar, int i7) {
        com.google.android.libraries.navigation.internal.ps.bn bnVarK;
        int iMax = Math.max(0, i7);
        com.google.android.libraries.navigation.internal.ace.ed edVarN = ejVar.n();
        com.google.android.libraries.navigation.internal.ps.v vVarJ = ejVar.j();
        com.google.android.libraries.navigation.internal.adh.bh bhVarS = com.google.android.libraries.navigation.internal.adh.bi.s(com.google.android.libraries.navigation.internal.ace.er.f11943e);
        dpVar.h(bhVarS);
        Object objK = dpVar.A.k(bhVarS.f15126d);
        int i8 = ((com.google.android.libraries.navigation.internal.ace.eq) (objK == null ? bhVarS.f15124b : bhVarS.c(objK))).f11938c;
        if (i8 != 0) {
            if (vVarJ == null) {
                vVarJ = this.f30528b;
            }
            bnVarK = h(f(i8, vVarJ).f32558b, eyVar, vVarJ);
            long j7 = bnVarK.f32558b;
        } else {
            int i9 = dpVar.f11802b;
            if ((i9 & 16) != 0) {
                com.google.android.libraries.navigation.internal.ps.bn bnVarG = g(ejVar, eyVar);
                int i10 = dpVar.f11807g;
                SparseIntArray sparseIntArray = bnVarG.f32560d;
                int i11 = sparseIntArray != null ? sparseIntArray.get(i10, -1) : -1;
                if (vVarJ == null) {
                    vVarJ = this.f30528b;
                }
                bnVarK = h(i11, com.google.android.libraries.navigation.internal.afa.fc.f19260a, vVarJ);
                long j8 = bnVarK.f32558b;
            } else if ((i9 & 4) != 0) {
                if ((i9 & 8) != 0 && vVarJ != null) {
                    if (vVarJ.f32776a != dpVar.f11806f) {
                        return com.google.android.libraries.navigation.internal.ps.bn.f32553a.d();
                    }
                }
                bnVarK = h(dpVar.f11805e, eyVar, vVarJ);
                long j9 = bnVarK.f32558b;
            } else {
                if ((i9 & 2) == 0) {
                    return com.google.android.libraries.navigation.internal.ps.bn.f32553a.d();
                }
                bnVarK = this.f30527a.s(ejVar.c()).k(dpVar.f11804d);
            }
        }
        com.google.android.libraries.navigation.internal.ps.ai aiVarF = bnVarK.f(iMax);
        com.google.android.libraries.navigation.internal.adh.bh bhVar = com.google.android.libraries.navigation.internal.acj.k.f13000b;
        com.google.android.libraries.navigation.internal.adh.bh bhVarS2 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar);
        edVarN.h(bhVarS2);
        Object objK2 = edVarN.A.k(bhVarS2.f15126d);
        if ((((com.google.android.libraries.navigation.internal.acj.f) (objK2 == null ? bhVarS2.f15124b : bhVarS2.c(objK2))).f12988b & 2) == 0) {
            return aiVarF;
        }
        com.google.android.libraries.navigation.internal.adh.bh bhVarS3 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar);
        edVarN.h(bhVarS3);
        Object objK3 = edVarN.A.k(bhVarS3.f15126d);
        com.google.android.libraries.navigation.internal.acj.h hVar = ((com.google.android.libraries.navigation.internal.acj.f) (objK3 == null ? bhVarS3.f15124b : bhVarS3.c(objK3))).f12990d;
        if (hVar == null) {
            hVar = com.google.android.libraries.navigation.internal.acj.h.f12992a;
        }
        if (!aiVarF.q()) {
            return aiVarF;
        }
        com.google.android.libraries.navigation.internal.ps.n nVar = new com.google.android.libraries.navigation.internal.ps.n(aiVarF.f32390r);
        if ((hVar.f12994b & 1) != 0) {
            nVar.c(hVar.f12995c);
        }
        if ((hVar.f12994b & 2) != 0) {
            nVar.b(hVar.f12996d);
        }
        com.google.android.libraries.navigation.internal.ps.ah ahVarF = aiVarF.f();
        ahVarF.f32360n = nVar.a();
        return new com.google.android.libraries.navigation.internal.ps.ai(ahVarF);
    }

    @Override // com.google.android.libraries.navigation.internal.pk.g
    public final com.google.android.libraries.navigation.internal.ps.ai c(com.google.android.libraries.navigation.internal.ace.dt dtVar, com.google.android.libraries.navigation.internal.pf.ej ejVar, int i7) {
        com.google.android.libraries.navigation.internal.ace.ed edVarN = ejVar.n();
        int iMax = Math.max(0, i7);
        com.google.android.libraries.navigation.internal.afa.fb fbVar = new com.google.android.libraries.navigation.internal.afa.fb(com.google.android.libraries.navigation.internal.pf.eh.a(edVarN));
        com.google.android.libraries.navigation.internal.ps.v vVarJ = ejVar.j();
        com.google.android.libraries.navigation.internal.adh.bh bhVarS = com.google.android.libraries.navigation.internal.adh.bi.s(com.google.android.libraries.navigation.internal.ace.er.f11942d);
        dtVar.h(bhVarS);
        Object objK = dtVar.A.k(bhVarS.f15126d);
        int i8 = ((com.google.android.libraries.navigation.internal.ace.eq) (objK == null ? bhVarS.f15124b : bhVarS.c(objK))).f11938c;
        if (i8 != 0) {
            if (vVarJ == null) {
                vVarJ = this.f30528b;
            }
            return h(f(i8, vVarJ).f32558b, fbVar, vVarJ).f(iMax);
        }
        int i9 = dtVar.f11817b;
        if ((i9 & 2) != 0) {
            return h(dtVar.f11820e, fbVar, vVarJ).f(iMax);
        }
        return (i9 & 1) != 0 ? this.f30527a.s(ejVar.c()).k(dtVar.f11819d).f(iMax) : com.google.android.libraries.navigation.internal.ps.bn.f32553a.d();
    }

    @Override // com.google.android.libraries.navigation.internal.pk.g
    public final com.google.android.libraries.navigation.internal.ps.ai d(com.google.android.libraries.navigation.internal.pf.ej ejVar, com.google.android.libraries.navigation.internal.afa.ey eyVar, int i7) {
        int iMax = Math.max(0, i7);
        com.google.android.libraries.navigation.internal.ps.bn bnVarG = g(ejVar, eyVar);
        if (bnVarG.f32558b != -1) {
            ejVar.n();
        }
        return bnVarG.f(iMax);
    }

    @Override // com.google.android.libraries.navigation.internal.pk.g
    public final com.google.android.libraries.navigation.internal.za.e e(com.google.android.libraries.navigation.internal.pf.ej ejVar) {
        return ejVar.j() != null ? ejVar.j().f32780e : com.google.android.libraries.navigation.internal.za.e.f42210a;
    }
}

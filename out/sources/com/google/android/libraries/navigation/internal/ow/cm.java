package com.google.android.libraries.navigation.internal.ow;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
final class cm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.geo.mapcore.api.model.z f30511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ace.dp f30512b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ cn f30513c;

    public cm(cn cnVar, com.google.android.libraries.geo.mapcore.api.model.z zVar, com.google.android.libraries.navigation.internal.ace.dp dpVar) {
        this.f30513c = cnVar;
        this.f30511a = zVar;
    }

    public final com.google.android.libraries.navigation.internal.nu.ae a(com.google.android.libraries.navigation.internal.pf.ej ejVar, cl clVar, com.google.android.libraries.navigation.internal.acg.bo boVar) {
        com.google.android.libraries.navigation.internal.ace.dt dtVar;
        int iC;
        com.google.android.libraries.navigation.internal.ace.eq eqVar;
        com.google.android.libraries.navigation.internal.acg.bo boVar2 = com.google.android.libraries.navigation.internal.acg.bo.ROADMAP_SATELLITE;
        boolean z6 = com.google.android.libraries.navigation.internal.ps.aq.a(boVar).D;
        boolean zC = cn.c(ejVar);
        if (!ejVar.g().h() || ejVar.ab() == com.google.android.libraries.navigation.internal.acg.an.GMM_SPOTLIGHT_HIGHLIGHTING) {
            return new com.google.android.libraries.navigation.internal.nu.ae(ejVar, true);
        }
        boolean z7 = !zC;
        if ((this.f30513c.f30521h && ejVar.J()) || (com.google.android.libraries.navigation.internal.qk.a.c(ejVar.n()).f11735b & 4) != 0) {
            cn cnVar = this.f30513c;
            com.google.android.libraries.geo.mapcore.api.model.z zVar = this.f30511a;
            com.google.android.libraries.navigation.internal.ace.ed edVar = (com.google.android.libraries.navigation.internal.ace.ed) cn.a(ejVar, zVar, z7).v();
            cnVar.f30520g.b(ejVar.n(), edVar);
            return new com.google.android.libraries.navigation.internal.nu.ae(ejVar.Y(edVar, ejVar.c(), com.google.android.libraries.navigation.internal.pf.ch.d(zVar)), cn.d(ejVar, z7));
        }
        cn cnVar2 = this.f30513c;
        com.google.android.libraries.geo.mapcore.api.model.z zVar2 = this.f30511a;
        com.google.android.libraries.navigation.internal.ace.ed edVarN = ejVar.n();
        if (zC) {
            dtVar = com.google.android.libraries.navigation.internal.ace.dt.f11815a;
        } else {
            com.google.android.libraries.navigation.internal.ace.dp dpVar = (com.google.android.libraries.navigation.internal.ace.dp) cnVar2.f30517d.f(com.google.android.libraries.navigation.internal.ace.ev.LEGEND_STYLE_SPOTLIGHT_PIN).b().v();
            int i7 = com.google.android.libraries.navigation.internal.ace.ds.f11811a;
            com.google.android.libraries.navigation.internal.ace.dq dqVar = (com.google.android.libraries.navigation.internal.ace.dq) com.google.android.libraries.navigation.internal.ace.dt.f11815a.q();
            dqVar.e(dpVar);
            if (!dqVar.f15117b.G()) {
                dqVar.x();
            }
            com.google.android.libraries.navigation.internal.ace.dt dtVar2 = (com.google.android.libraries.navigation.internal.ace.dt) dqVar.f15117b;
            if (i7 == 0) {
                throw null;
            }
            dtVar2.f11821f = i7;
            dtVar2.f11817b |= 4;
            dtVar = (com.google.android.libraries.navigation.internal.ace.dt) dqVar.v();
        }
        com.google.android.libraries.navigation.internal.ace.dt dtVar3 = dtVar;
        ArrayList arrayList = new ArrayList();
        com.google.android.libraries.navigation.internal.ace.dt dtVar4 = edVarN.f11869c;
        if (dtVar4 == null) {
            dtVar4 = com.google.android.libraries.navigation.internal.ace.dt.f11815a;
        }
        com.google.android.libraries.navigation.internal.ace.dt dtVar5 = dtVar4;
        boolean z8 = boVar != boVar2;
        cnVar2.b(dtVar5, z8, z6, true, clVar, arrayList);
        com.google.android.libraries.navigation.internal.ace.dt dtVar6 = edVarN.f11870d;
        if (dtVar6 == null) {
            dtVar6 = com.google.android.libraries.navigation.internal.ace.dt.f11815a;
        }
        cnVar2.b(dtVar6, z8, z6, false, clVar, arrayList);
        com.google.android.libraries.navigation.internal.ace.dt dtVar7 = edVarN.f11870d;
        if (dtVar7 == null) {
            dtVar7 = com.google.android.libraries.navigation.internal.ace.dt.f11815a;
        }
        if (dtVar7.f11818c.size() == 0) {
            com.google.android.libraries.navigation.internal.ace.dt dtVar8 = edVarN.f11869c;
            if (dtVar8 == null) {
                dtVar8 = com.google.android.libraries.navigation.internal.ace.dt.f11815a;
            }
            iC = com.google.android.libraries.navigation.internal.ace.ds.c(dtVar8.f11821f);
            if (iC == 0) {
                iC = com.google.android.libraries.navigation.internal.ace.ds.f11811a;
            }
        } else {
            com.google.android.libraries.navigation.internal.ace.dt dtVar9 = edVarN.f11870d;
            if (dtVar9 == null) {
                dtVar9 = com.google.android.libraries.navigation.internal.ace.dt.f11815a;
            }
            iC = com.google.android.libraries.navigation.internal.ace.ds.c(dtVar9.f11821f);
            if (iC == 0) {
                iC = com.google.android.libraries.navigation.internal.ace.ds.f11811a;
            }
        }
        com.google.android.libraries.navigation.internal.ace.dt dtVar10 = com.google.android.libraries.navigation.internal.ace.dt.f11815a;
        com.google.android.libraries.navigation.internal.ace.dq dqVar2 = (com.google.android.libraries.navigation.internal.ace.dq) dtVar10.q();
        dqVar2.c(arrayList);
        if (!dqVar2.f15117b.G()) {
            dqVar2.x();
        }
        com.google.android.libraries.navigation.internal.ace.dt dtVar11 = (com.google.android.libraries.navigation.internal.ace.dt) dqVar2.f15117b;
        if (iC == 0) {
            throw null;
        }
        dtVar11.f11821f = iC;
        dtVar11.f11817b |= 4;
        com.google.android.libraries.navigation.internal.ace.dt dtVar12 = (com.google.android.libraries.navigation.internal.ace.dt) dqVar2.v();
        com.google.android.libraries.navigation.internal.ace.dw dwVarA = cn.a(ejVar, zVar2, z7);
        com.google.android.libraries.navigation.internal.ace.dt dtVar13 = true == zC ? dtVar12 : dtVar3;
        if (!dwVarA.f15117b.G()) {
            dwVarA.x();
        }
        com.google.android.libraries.navigation.internal.ace.ed edVar2 = (com.google.android.libraries.navigation.internal.ace.ed) dwVarA.f15117b;
        dtVar13.getClass();
        edVar2.f11869c = dtVar13;
        edVar2.f11868b |= 1;
        if (!zC) {
            dtVar10 = dtVar12;
        }
        if (!dwVarA.f15117b.G()) {
            dwVarA.x();
        }
        com.google.android.libraries.navigation.internal.ace.ed edVar3 = (com.google.android.libraries.navigation.internal.ace.ed) dwVarA.f15117b;
        dtVar10.getClass();
        edVar3.f11870d = dtVar10;
        edVar3.f11868b |= 2;
        com.google.android.libraries.navigation.internal.adh.bh bhVar = com.google.android.libraries.navigation.internal.acj.k.f12999a;
        com.google.android.libraries.navigation.internal.acj.x xVar = (com.google.android.libraries.navigation.internal.acj.x) dwVarA.i(bhVar);
        com.google.android.libraries.navigation.internal.adh.bb bbVar = (com.google.android.libraries.navigation.internal.adh.bb) xVar.H(5);
        bbVar.z(xVar);
        com.google.android.libraries.navigation.internal.acj.v vVar = (com.google.android.libraries.navigation.internal.acj.v) bbVar;
        if (!vVar.f15117b.G()) {
            vVar.x();
        }
        com.google.android.libraries.navigation.internal.acj.x xVar2 = (com.google.android.libraries.navigation.internal.acj.x) vVar.f15117b;
        com.google.android.libraries.navigation.internal.acj.x xVar3 = com.google.android.libraries.navigation.internal.acj.x.f13031a;
        xVar2.f13033b |= 128;
        xVar2.f13041j = z7;
        dwVarA.E(bhVar, (com.google.android.libraries.navigation.internal.acj.x) vVar.v());
        if (!zC && (eqVar = ((bb) cnVar2.f30517d.f(com.google.android.libraries.navigation.internal.ace.ev.LEGEND_STYLE_SPOTLIGHT_PIN_LABEL_LAYOUT)).f30392b) != null) {
            dwVarA.E(com.google.android.libraries.navigation.internal.ace.er.f11941c, eqVar);
            if (!dwVarA.f15117b.G()) {
                dwVarA.x();
            }
            com.google.android.libraries.navigation.internal.adh.bi biVar = dwVarA.f15117b;
            com.google.android.libraries.navigation.internal.ace.ed edVar4 = (com.google.android.libraries.navigation.internal.ace.ed) biVar;
            edVar4.f11868b &= -16385;
            edVar4.f11879m = -1L;
            if (!biVar.G()) {
                dwVarA.x();
            }
            com.google.android.libraries.navigation.internal.ace.ed edVar5 = (com.google.android.libraries.navigation.internal.ace.ed) dwVarA.f15117b;
            edVar5.f11868b &= -8193;
            edVar5.f11878l = -1;
        }
        com.google.android.libraries.navigation.internal.ace.ed edVar6 = (com.google.android.libraries.navigation.internal.ace.ed) dwVarA.v();
        cnVar2.f30520g.b(edVarN, edVar6);
        return new com.google.android.libraries.navigation.internal.nu.ae(ejVar.Y(edVar6, cnVar2.f30517d.f30863f.f30839d, com.google.android.libraries.navigation.internal.pf.ch.d(zVar2)), cn.d(ejVar, z7));
    }
}

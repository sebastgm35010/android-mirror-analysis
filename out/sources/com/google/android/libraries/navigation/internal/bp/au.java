package com.google.android.libraries.navigation.internal.bp;

import android.content.res.Resources;
import com.google.android.libraries.navigation.internal.ace.Cdo;
import com.google.android.libraries.navigation.internal.ace.dp;
import com.google.android.libraries.navigation.internal.ace.dq;
import com.google.android.libraries.navigation.internal.ace.ds;
import com.google.android.libraries.navigation.internal.ace.dt;
import com.google.android.libraries.navigation.internal.ace.dw;
import com.google.android.libraries.navigation.internal.ace.ec;
import com.google.android.libraries.navigation.internal.ace.ed;
import com.google.android.libraries.navigation.internal.ace.jn;
import com.google.android.libraries.navigation.internal.bs.cg;
import com.google.android.libraries.navigation.internal.ow.di;
import com.google.android.libraries.navigation.internal.ow.dr;
import com.google.android.libraries.navigation.internal.yc.er;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class au {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.nu.n f20652a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private cg f20653b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.nu.ap f20654c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final at f20655d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.no.e f20656e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Resources f20657f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final as f20658g = new as();

    public au(com.google.android.libraries.navigation.internal.no.e eVar, Resources resources) {
        this.f20656e = eVar;
        this.f20657f = resources;
        this.f20655d = new at(resources, eVar.V());
    }

    private final boolean e() {
        this.f20653b = null;
        this.f20654c = null;
        com.google.android.libraries.navigation.internal.nu.n nVar = this.f20652a;
        if (nVar == null) {
            return false;
        }
        this.f20656e.b().a(nVar);
        this.f20656e.T().f(nVar);
        this.f20652a = null;
        return true;
    }

    public final synchronized void a() {
        e();
        at atVar = this.f20655d;
        atVar.f20644b.k(atVar.f20647e);
        atVar.f20644b.k(atVar.f20648f);
        atVar.f20644b.k(atVar.f20649g);
        atVar.f20644b.k(atVar.f20650h);
        atVar.f20644b.k(atVar.f20651i);
        atVar.f20644b.k(atVar.f20645c);
        atVar.f20644b.k(atVar.f20646d);
    }

    public final synchronized void b(boolean z6) {
        cg cgVar = this.f20653b;
        com.google.android.libraries.navigation.internal.nu.ap apVar = this.f20654c;
        e();
        if (cgVar == null || apVar == null) {
            return;
        }
        c(cgVar, apVar, z6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized void c(cg cgVar, com.google.android.libraries.navigation.internal.nu.ap apVar, boolean z6) {
        try {
            if (cgVar.equals(this.f20653b)) {
                return;
            }
            e();
            dw dwVar = (dw) ed.f11866a.q();
            dt dtVar = dt.f11815a;
            dq dqVar = (dq) dtVar.q();
            at atVar = this.f20655d;
            int iA = (z6 ? atVar.f20646d : atVar.f20645c).a();
            if (!dqVar.f15117b.G()) {
                dqVar.x();
            }
            dt dtVar2 = (dt) dqVar.f15117b;
            dtVar2.f11817b |= 1;
            dtVar2.f11819d = iA;
            dp dpVar = dp.f11800a;
            Cdo cdo = (Cdo) dpVar.q();
            at atVar2 = this.f20655d;
            if (!cdo.f15117b.G()) {
                cdo.x();
            }
            com.google.android.libraries.navigation.internal.nu.an anVar = atVar2.f20647e;
            dp dpVar2 = (dp) cdo.f15117b;
            dpVar2.f11802b |= 2;
            dpVar2.f11804d = ((dr) anVar).f30632e;
            dp dpVar3 = (dp) cdo.v();
            Cdo cdo2 = (Cdo) dpVar.q();
            if (!cdo2.f15117b.G()) {
                cdo2.x();
            }
            dp dpVar4 = (dp) cdo2.f15117b;
            dpVar4.f11802b |= 1;
            dpVar4.f11803c = "  ";
            int iA2 = this.f20655d.f20651i.a();
            if (!cdo2.f15117b.G()) {
                cdo2.x();
            }
            dp dpVar5 = (dp) cdo2.f15117b;
            dpVar5.f11802b |= 2;
            dpVar5.f11804d = iA2;
            dp dpVar6 = (dp) cdo2.v();
            if (com.google.android.libraries.navigation.internal.hp.s.c(this.f20657f)) {
                dqVar.e(dpVar6);
                dqVar.e(dpVar3);
            } else {
                dqVar.e(dpVar3);
                dqVar.e(dpVar6);
            }
            dt dtVar3 = (dt) dqVar.v();
            if (!dwVar.f15117b.G()) {
                dwVar.x();
            }
            ed edVar = (ed) dwVar.f15117b;
            dtVar3.getClass();
            edVar.f11869c = dtVar3;
            edVar.f11868b |= 1;
            dq dqVar2 = (dq) dtVar.q();
            int i7 = com.google.android.libraries.navigation.internal.hp.s.c(this.f20657f) ? ds.f11813c : ds.f11812b;
            if (!dqVar2.f15117b.G()) {
                dqVar2.x();
            }
            dt dtVar4 = (dt) dqVar2.f15117b;
            if (i7 == 0) {
                throw null;
            }
            dtVar4.f11821f = i7;
            dtVar4.f11817b |= 4;
            Cdo cdo3 = (Cdo) dpVar.q();
            String strT = cgVar.T();
            if (!cdo3.f15117b.G()) {
                cdo3.x();
            }
            dp dpVar7 = (dp) cdo3.f15117b;
            strT.getClass();
            dpVar7.f11802b |= 1;
            dpVar7.f11803c = strT;
            at atVar3 = this.f20655d;
            int iA3 = (z6 ? atVar3.f20649g : atVar3.f20648f).a();
            if (!cdo3.f15117b.G()) {
                cdo3.x();
            }
            dp dpVar8 = (dp) cdo3.f15117b;
            dpVar8.f11802b |= 2;
            dpVar8.f11804d = iA3;
            dqVar2.d(cdo3);
            Cdo cdo4 = (Cdo) dpVar.q();
            if (!cdo4.f15117b.G()) {
                cdo4.x();
            }
            dp dpVar9 = (dp) cdo4.f15117b;
            dpVar9.f11802b |= 32;
            dpVar9.f11808h = true;
            String upperCase = this.f20657f.getString(com.google.android.libraries.navigation.internal.f.h.H).toUpperCase(Locale.getDefault());
            if (!cdo4.f15117b.G()) {
                cdo4.x();
            }
            dp dpVar10 = (dp) cdo4.f15117b;
            upperCase.getClass();
            dpVar10.f11802b |= 1;
            dpVar10.f11803c = upperCase;
            int iA4 = this.f20655d.f20650h.a();
            if (!cdo4.f15117b.G()) {
                cdo4.x();
            }
            dp dpVar11 = (dp) cdo4.f15117b;
            dpVar11.f11802b |= 2;
            dpVar11.f11804d = iA4;
            dqVar2.d(cdo4);
            dt dtVar5 = (dt) dqVar2.v();
            if (!dwVar.f15117b.G()) {
                dwVar.x();
            }
            ed edVar2 = (ed) dwVar.f15117b;
            dtVar5.getClass();
            edVar2.f11870d = dtVar5;
            edVar2.f11868b |= 2;
            ec ecVar = com.google.android.libraries.navigation.internal.hp.s.c(this.f20657f) ? ec.CENTER_RIGHT_TO_CENTER_LEFT : ec.CENTER_LEFT_TO_CENTER_RIGHT;
            if (!dwVar.f15117b.G()) {
                dwVar.x();
            }
            ed edVar3 = (ed) dwVar.f15117b;
            edVar3.f11873g = ecVar.f11865q;
            edVar3.f11868b |= 64;
            com.google.android.libraries.navigation.internal.ace.c cVar = (com.google.android.libraries.navigation.internal.ace.c) com.google.android.libraries.navigation.internal.ace.d.f11756a.q();
            com.google.android.libraries.geo.mapcore.api.model.r rVarN = cgVar.n();
            com.google.android.libraries.navigation.internal.ya.ar.q(rVarN);
            com.google.android.libraries.navigation.internal.ace.f fVarA = com.google.android.libraries.navigation.internal.nw.k.a(com.google.android.libraries.geo.mapcore.api.model.z.z(rVarN));
            if (!cVar.f15117b.G()) {
                cVar.x();
            }
            com.google.android.libraries.navigation.internal.ace.d dVar = (com.google.android.libraries.navigation.internal.ace.d) cVar.f15117b;
            fVarA.getClass();
            dVar.f11759c = fVarA;
            dVar.f11758b |= 1;
            er erVar = at.f20643a;
            com.google.android.libraries.navigation.internal.ace.b bVar = (com.google.android.libraries.navigation.internal.ace.b) erVar.get(0);
            if (!cVar.f15117b.G()) {
                cVar.x();
            }
            com.google.android.libraries.navigation.internal.ace.d dVar2 = (com.google.android.libraries.navigation.internal.ace.d) cVar.f15117b;
            dVar2.f11760d = bVar.f11546j;
            dVar2.f11758b |= 2;
            com.google.android.libraries.navigation.internal.ace.d dVar3 = (com.google.android.libraries.navigation.internal.ace.d) cVar.v();
            if (!dwVar.f15117b.G()) {
                dwVar.x();
            }
            ed edVar4 = (ed) dwVar.f15117b;
            dVar3.getClass();
            edVar4.f11871e = dVar3;
            edVar4.f11868b |= 8;
            com.google.android.libraries.navigation.internal.ow.ab abVarL = ((di) this.f20656e.T()).l((ed) dwVar.v(), jn.WORLD_ENCODING_LAT_LNG_E7);
            abVarL.o(apVar);
            this.f20653b = cgVar;
            this.f20654c = apVar;
            this.f20652a = abVarL;
            com.google.android.libraries.navigation.internal.pt.h hVarB = this.f20656e.b();
            com.google.android.libraries.navigation.internal.pt.f fVarG = com.google.android.libraries.navigation.internal.pt.g.g();
            com.google.android.libraries.navigation.internal.nu.n nVar = this.f20652a;
            com.google.android.libraries.navigation.internal.ya.ar.q(nVar);
            fVarG.b(nVar);
            ((com.google.android.libraries.navigation.internal.pt.a) fVarG).f32783a = this.f20658g;
            fVarG.e(com.google.android.libraries.navigation.internal.pt.af.REMOVE_WAYPOINT);
            fVarG.c(0);
            fVarG.d(erVar);
            hVarB.b(fVarG.f());
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized boolean d() {
        return e();
    }
}

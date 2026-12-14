package com.google.android.libraries.navigation.internal.cs;

import android.graphics.Rect;
import com.google.android.libraries.navigation.internal.ace.dw;
import com.google.android.libraries.navigation.internal.ace.ed;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.fu;

/* JADX INFO: loaded from: classes4.dex */
public final class as extends aj {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f21952d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final al f21953e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final fu f21951f = fu.s(com.google.android.libraries.navigation.internal.zp.l.TURN, com.google.android.libraries.navigation.internal.zp.l.NAME_CHANGE, com.google.android.libraries.navigation.internal.zp.l.UTURN, com.google.android.libraries.navigation.internal.zp.l.ON_RAMP, com.google.android.libraries.navigation.internal.zp.l.OFF_RAMP, com.google.android.libraries.navigation.internal.zp.l.FORK, com.google.android.libraries.navigation.internal.zp.l.FERRY, com.google.android.libraries.navigation.internal.zp.l.FERRY_TRAIN, com.google.android.libraries.navigation.internal.zp.l.ROUNDABOUT_EXIT, com.google.android.libraries.navigation.internal.zp.l.ROUNDABOUT_ENTER_AND_EXIT);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final fu f21950c = fu.p(com.google.android.libraries.navigation.internal.acv.al.DRIVE, com.google.android.libraries.navigation.internal.acv.al.TWO_WHEELER);

    public as(com.google.android.libraries.navigation.internal.bs.bd bdVar, com.google.android.libraries.navigation.internal.bs.bg bgVar, com.google.android.libraries.navigation.internal.bs.bn bnVar, Rect rect, String str, boolean z6, com.google.android.libraries.navigation.internal.gk.d dVar, com.google.android.libraries.navigation.internal.ny.h hVar) {
        super(bdVar, bnVar, str, hVar);
        this.f21952d = z6;
        com.google.android.libraries.navigation.internal.pt.ae aeVar = new com.google.android.libraries.navigation.internal.pt.ae();
        com.google.android.libraries.navigation.internal.pt.t tVar = new com.google.android.libraries.navigation.internal.pt.t(com.google.android.libraries.navigation.internal.pt.af.NAVIGATION_SEARCH_RESULT);
        ak akVar = z6 ? null : new ak();
        com.google.android.libraries.navigation.internal.pt.w wVar = new com.google.android.libraries.navigation.internal.pt.w();
        ao aoVar = new ao(rect, er.o(bdVar.F()));
        an anVar = new an(er.p(bdVar.f20982j), bnVar);
        com.google.android.libraries.geo.mapcore.api.model.ak akVar2 = bdVar.f20983k;
        com.google.android.libraries.navigation.internal.pt.x xVar = new com.google.android.libraries.navigation.internal.pt.x(akVar2, er.q(akVar2), 0.0f, 0.0f);
        am amVar = new am(bnVar, bdVar.f20983k);
        com.google.android.libraries.navigation.internal.pt.s sVar = new com.google.android.libraries.navigation.internal.pt.s();
        com.google.android.libraries.navigation.internal.pt.v vVar = new com.google.android.libraries.navigation.internal.pt.v();
        com.google.android.libraries.navigation.internal.pt.aa aaVar = new com.google.android.libraries.navigation.internal.pt.aa();
        com.google.android.libraries.navigation.internal.pt.ah.a aVar = new com.google.android.libraries.navigation.internal.pt.ah.a();
        aVar.c(tVar);
        if (akVar != null) {
            aVar.c(akVar);
        }
        aVar.c(wVar);
        aVar.c(aoVar);
        aVar.b(0, aaVar, 0.5f);
        aVar.d(100, anVar);
        aVar.d(500, xVar);
        aVar.d(10, amVar);
        aVar.d(10, sVar);
        aVar.e(1, vVar);
        com.google.android.libraries.geo.mapcore.api.model.z zVarB = bgVar.b(bnVar);
        this.f21953e = new al(zVarB == null ? bnVar.f21035c : zVarB, aeVar, aVar.a());
    }

    public static boolean c(com.google.android.libraries.navigation.internal.bs.bn bnVar) {
        return f21951f.contains(bnVar.f21036d);
    }

    public final ed b(ar arVar) {
        com.google.android.libraries.navigation.internal.nu.an anVarB = arVar.b();
        com.google.android.libraries.navigation.internal.nu.an anVarD = arVar.d();
        com.google.android.libraries.navigation.internal.nu.an anVarC = arVar.c(this.f21914a);
        com.google.android.libraries.navigation.internal.nt.c cVarG = com.google.android.libraries.navigation.internal.nt.c.g(anVarB);
        super.a(cVarG, anVarB, anVarD, anVarC, arVar.f21945c);
        ed edVarE = ((com.google.android.libraries.navigation.internal.nt.a) cVarG).e();
        if (edVarE == null) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.bb bbVar = (com.google.android.libraries.navigation.internal.adh.bb) edVarE.H(5);
        bbVar.z(edVarE);
        return (ed) ((dw) bbVar).v();
    }
}

package com.google.android.libraries.navigation.internal.ow;

import com.google.android.libraries.navigation.internal.ace.Cdo;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.easyconn.carman.bridge.VMBridge;

/* JADX INFO: loaded from: classes4.dex */
public final class cn implements com.google.android.libraries.navigation.internal.nu.at {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.libraries.geo.mapcore.api.model.z f30514a = new com.google.android.libraries.geo.mapcore.api.model.z();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.ace.hc f30515b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.nu.ae f30516c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final he f30517d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.pk.g f30518e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.acg.bo f30519f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final cx f30520g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f30521h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Map f30522i = new HashMap();

    static {
        com.google.android.libraries.navigation.internal.ace.hb hbVar = (com.google.android.libraries.navigation.internal.ace.hb) com.google.android.libraries.navigation.internal.ace.hc.f12202a.q();
        com.google.android.libraries.navigation.internal.ace.de deVar = (com.google.android.libraries.navigation.internal.ace.de) com.google.android.libraries.navigation.internal.ace.df.f11779a.q();
        if (!deVar.f15117b.G()) {
            deVar.x();
        }
        com.google.android.libraries.navigation.internal.ace.df dfVar = (com.google.android.libraries.navigation.internal.ace.df) deVar.f15117b;
        dfVar.f11781b |= 1;
        dfVar.f11782c = 14;
        com.google.android.libraries.navigation.internal.ace.aj ajVar = (com.google.android.libraries.navigation.internal.ace.aj) com.google.android.libraries.navigation.internal.ace.ak.f11477a.q();
        if (!ajVar.f15117b.G()) {
            ajVar.x();
        }
        com.google.android.libraries.navigation.internal.ace.ak akVar = (com.google.android.libraries.navigation.internal.ace.ak) ajVar.f15117b;
        com.google.android.libraries.navigation.internal.adh.bq bqVar = akVar.f11479b;
        if (!bqVar.c()) {
            akVar.f11479b = com.google.android.libraries.navigation.internal.adh.bi.w(bqVar);
        }
        akVar.f11479b.h(10);
        if (!deVar.f15117b.G()) {
            deVar.x();
        }
        com.google.android.libraries.navigation.internal.ace.df dfVar2 = (com.google.android.libraries.navigation.internal.ace.df) deVar.f15117b;
        com.google.android.libraries.navigation.internal.ace.ak akVar2 = (com.google.android.libraries.navigation.internal.ace.ak) ajVar.v();
        akVar2.getClass();
        dfVar2.f11784e = akVar2;
        dfVar2.f11781b |= 4;
        if (!hbVar.f15117b.G()) {
            hbVar.x();
        }
        com.google.android.libraries.navigation.internal.ace.hc hcVar = (com.google.android.libraries.navigation.internal.ace.hc) hbVar.f15117b;
        com.google.android.libraries.navigation.internal.ace.df dfVar3 = (com.google.android.libraries.navigation.internal.ace.df) deVar.v();
        dfVar3.getClass();
        hcVar.f12206d = dfVar3;
        hcVar.f12204b |= 2;
        com.google.android.libraries.navigation.internal.acn.c cVar = (com.google.android.libraries.navigation.internal.acn.c) com.google.android.libraries.navigation.internal.acn.d.f13238a.q();
        if (!cVar.f15117b.G()) {
            cVar.x();
        }
        com.google.android.libraries.navigation.internal.acn.d dVar = (com.google.android.libraries.navigation.internal.acn.d) cVar.f15117b;
        dVar.f13240b |= 1;
        dVar.f13241c = 68109;
        com.google.android.libraries.navigation.internal.acn.e eVar = (com.google.android.libraries.navigation.internal.acn.e) com.google.android.libraries.navigation.internal.acn.f.f13244a.q();
        int i7 = com.google.android.libraries.navigation.internal.add.b.f14958o;
        if (!eVar.f15117b.G()) {
            eVar.x();
        }
        com.google.android.libraries.navigation.internal.acn.f fVar = (com.google.android.libraries.navigation.internal.acn.f) eVar.f15117b;
        int i8 = i7 - 1;
        if (i7 == 0) {
            throw null;
        }
        fVar.f13247c = i8;
        fVar.f13246b |= 1;
        com.google.android.libraries.navigation.internal.acn.f fVar2 = (com.google.android.libraries.navigation.internal.acn.f) eVar.v();
        if (!cVar.f15117b.G()) {
            cVar.x();
        }
        com.google.android.libraries.navigation.internal.acn.d dVar2 = (com.google.android.libraries.navigation.internal.acn.d) cVar.f15117b;
        fVar2.getClass();
        dVar2.f13242d = fVar2;
        dVar2.f13240b |= 2;
        if (!hbVar.f15117b.G()) {
            hbVar.x();
        }
        com.google.android.libraries.navigation.internal.ace.hc hcVar2 = (com.google.android.libraries.navigation.internal.ace.hc) hbVar.f15117b;
        com.google.android.libraries.navigation.internal.acn.d dVar3 = (com.google.android.libraries.navigation.internal.acn.d) cVar.v();
        dVar3.getClass();
        hcVar2.f12211i = dVar3;
        hcVar2.f12204b |= 64;
        f30515b = (com.google.android.libraries.navigation.internal.ace.hc) hbVar.v();
        f30516c = new com.google.android.libraries.navigation.internal.nu.ae(com.google.android.libraries.navigation.internal.pf.eo.ar(com.google.android.libraries.navigation.internal.ace.ed.f11866a, null, -1, com.google.android.libraries.navigation.internal.pf.ch.d(new com.google.android.libraries.geo.mapcore.api.model.z())), true);
    }

    public cn(he heVar, com.google.android.libraries.navigation.internal.pk.g gVar, cx cxVar, boolean z6, boolean z7) {
        new HashMap();
        this.f30517d = heVar;
        this.f30518e = gVar;
        this.f30520g = cxVar;
        this.f30519f = z6 ? com.google.android.libraries.navigation.internal.acg.bo.ROADMAP_DARK : com.google.android.libraries.navigation.internal.acg.bo.ROADMAP;
        this.f30521h = z7;
    }

    public static com.google.android.libraries.navigation.internal.ace.dw a(com.google.android.libraries.navigation.internal.pf.ej ejVar, com.google.android.libraries.geo.mapcore.api.model.z zVar, boolean z6) {
        com.google.android.libraries.navigation.internal.ace.ed edVarN = ejVar.n();
        com.google.android.libraries.navigation.internal.adh.bb bbVar = (com.google.android.libraries.navigation.internal.adh.bb) edVarN.H(5);
        bbVar.z(edVarN);
        com.google.android.libraries.navigation.internal.ace.dw dwVar = (com.google.android.libraries.navigation.internal.ace.dw) bbVar;
        com.google.android.libraries.navigation.internal.ace.c cVar = (com.google.android.libraries.navigation.internal.ace.c) com.google.android.libraries.navigation.internal.ace.d.f11756a.q();
        com.google.android.libraries.navigation.internal.ace.f fVarA = com.google.android.libraries.navigation.internal.nw.k.a(zVar);
        if (!cVar.f15117b.G()) {
            cVar.x();
        }
        com.google.android.libraries.navigation.internal.ace.d dVar = (com.google.android.libraries.navigation.internal.ace.d) cVar.f15117b;
        fVarA.getClass();
        dVar.f11759c = fVarA;
        int i7 = 1;
        dVar.f11758b |= 1;
        if (!dwVar.f15117b.G()) {
            dwVar.x();
        }
        com.google.android.libraries.navigation.internal.ace.ed edVar = (com.google.android.libraries.navigation.internal.ace.ed) dwVar.f15117b;
        com.google.android.libraries.navigation.internal.ace.d dVar2 = (com.google.android.libraries.navigation.internal.ace.d) cVar.v();
        dVar2.getClass();
        edVar.f11871e = dVar2;
        edVar.f11868b |= 8;
        if (!dwVar.f15117b.G()) {
            dwVar.x();
        }
        com.google.android.libraries.navigation.internal.ace.ed edVar2 = (com.google.android.libraries.navigation.internal.ace.ed) dwVar.f15117b;
        edVar2.f11868b |= 524288;
        edVar2.f11888v = VMBridge.InstallAppInfo.APP_START_PAGE;
        if (z6) {
            if (ejVar.J() && ejVar.ao()) {
                i7 = 17;
            }
            if (!dwVar.f15117b.G()) {
                dwVar.x();
            }
            com.google.android.libraries.navigation.internal.ace.ed edVar3 = (com.google.android.libraries.navigation.internal.ace.ed) dwVar.f15117b;
            edVar3.f11868b |= 128;
            edVar3.f11874h = i7;
        }
        return dwVar;
    }

    public static boolean c(com.google.android.libraries.navigation.internal.pf.ej ejVar) {
        com.google.android.libraries.navigation.internal.ace.ed edVarN = ejVar.n();
        com.google.android.libraries.navigation.internal.adh.bh bhVarS = com.google.android.libraries.navigation.internal.adh.bi.s(com.google.android.libraries.navigation.internal.ace.bh.F);
        edVarN.h(bhVarS);
        Object objK = edVarN.A.k(bhVarS.f15126d);
        com.google.android.libraries.navigation.internal.acn.r rVar = ((com.google.android.libraries.navigation.internal.acl.f) (objK == null ? bhVarS.f15124b : bhVarS.c(objK))).f13063b;
        if (rVar == null) {
            rVar = com.google.android.libraries.navigation.internal.acn.r.f13283a;
        }
        int iA = com.google.android.libraries.navigation.internal.acn.q.a(rVar.f13288e);
        if (iA == 0) {
            iA = com.google.android.libraries.navigation.internal.acn.q.f13274a;
        }
        boolean z6 = iA == com.google.android.libraries.navigation.internal.acn.q.f13275b;
        if (iA != 0) {
            return z6;
        }
        throw null;
    }

    public static boolean d(com.google.android.libraries.navigation.internal.pf.ej ejVar, boolean z6) {
        return z6 && !ejVar.J();
    }

    private final com.google.android.libraries.navigation.internal.nu.an e(com.google.android.libraries.navigation.internal.ace.em emVar, com.google.android.libraries.navigation.internal.ya.aa aaVar) {
        com.google.android.libraries.navigation.internal.ace.em emVar2 = (com.google.android.libraries.navigation.internal.ace.em) aaVar.a(emVar);
        com.google.android.libraries.navigation.internal.ace.fv fvVar = (com.google.android.libraries.navigation.internal.ace.fv) com.google.android.libraries.navigation.internal.ace.fy.f12099a.q();
        com.google.android.libraries.navigation.internal.ace.da daVar = (com.google.android.libraries.navigation.internal.ace.da) com.google.android.libraries.navigation.internal.ace.db.f11764a.q();
        if (!daVar.f15117b.G()) {
            daVar.x();
        }
        com.google.android.libraries.navigation.internal.adh.bi biVar = daVar.f15117b;
        com.google.android.libraries.navigation.internal.ace.db dbVar = (com.google.android.libraries.navigation.internal.ace.db) biVar;
        dbVar.f11766b |= 1;
        dbVar.f11767c = 0;
        if (!biVar.G()) {
            daVar.x();
        }
        com.google.android.libraries.navigation.internal.ace.db dbVar2 = (com.google.android.libraries.navigation.internal.ace.db) daVar.f15117b;
        emVar2.getClass();
        dbVar2.f11769e = emVar2;
        dbVar2.f11766b |= 4;
        fvVar.c(daVar);
        com.google.android.libraries.navigation.internal.ace.fy fyVar = (com.google.android.libraries.navigation.internal.ace.fy) fvVar.v();
        com.google.android.libraries.navigation.internal.nu.an anVar = (com.google.android.libraries.navigation.internal.nu.an) this.f30522i.get(fyVar);
        if (anVar != null) {
            return anVar;
        }
        com.google.android.libraries.navigation.internal.nu.s sVarA = this.f30517d.a(fyVar);
        this.f30522i.put(fyVar, sVarA);
        return sVarA;
    }

    public final void b(com.google.android.libraries.navigation.internal.ace.dt dtVar, boolean z6, boolean z7, boolean z8, cl clVar, List list) {
        final com.google.android.libraries.navigation.internal.ace.em emVarA = clVar.a((com.google.android.libraries.navigation.internal.ace.dp) this.f30517d.f(com.google.android.libraries.navigation.internal.ace.ev.LEGEND_STYLE_SPOTLIGHT_PIN_TEXT_TITLE).b().v());
        for (com.google.android.libraries.navigation.internal.ace.dp dpVar : dtVar.f11818c) {
            com.google.android.libraries.navigation.internal.ya.ar.q(clVar.f30508a);
            if (clVar.f30510c.f30518e.a(dpVar, clVar.f30508a, clVar.f30509b).i() || dpVar.f11803c.isEmpty()) {
                com.google.android.libraries.navigation.internal.ya.ar.q(clVar.f30508a);
                if (!clVar.f30510c.f30518e.a(dpVar, clVar.f30508a, clVar.f30509b).i() || !z8) {
                    list.add(dpVar);
                }
            } else {
                com.google.android.libraries.navigation.internal.ya.ar.q(clVar.f30508a);
                if (clVar.f30510c.f30518e.a(dpVar, clVar.f30508a, clVar.f30509b).p() || !z6) {
                    list.add(dpVar);
                } else {
                    com.google.android.libraries.navigation.internal.ace.em emVarA2 = clVar.a(dpVar);
                    com.google.android.libraries.navigation.internal.nu.an anVarE = (emVarA == null || (emVarA.f11907b & 1) == 0) ? e(emVarA2, z7 ? new com.google.android.libraries.navigation.internal.ya.aa() { // from class: com.google.android.libraries.navigation.internal.ow.cg
                        @Override // com.google.android.libraries.navigation.internal.ya.aa
                        public final Object a(Object obj) {
                            com.google.android.libraries.navigation.internal.ace.em emVar = (com.google.android.libraries.navigation.internal.ace.em) obj;
                            com.google.android.libraries.geo.mapcore.api.model.z zVar = cn.f30514a;
                            com.google.android.libraries.navigation.internal.adh.bb bbVar = (com.google.android.libraries.navigation.internal.adh.bb) emVar.H(5);
                            bbVar.z(emVar);
                            com.google.android.libraries.navigation.internal.ace.eh ehVar = (com.google.android.libraries.navigation.internal.ace.eh) bbVar;
                            if (!ehVar.f15117b.G()) {
                                ehVar.x();
                            }
                            com.google.android.libraries.navigation.internal.ace.em emVar2 = (com.google.android.libraries.navigation.internal.ace.em) ehVar.f15117b;
                            com.google.android.libraries.navigation.internal.ace.em emVar3 = com.google.android.libraries.navigation.internal.ace.em.f11905a;
                            emVar2.f11907b |= 1;
                            emVar2.f11908c = -1945278;
                            return (com.google.android.libraries.navigation.internal.ace.em) ehVar.v();
                        }
                    } : new com.google.android.libraries.navigation.internal.ya.aa() { // from class: com.google.android.libraries.navigation.internal.ow.ch
                        @Override // com.google.android.libraries.navigation.internal.ya.aa
                        public final Object a(Object obj) {
                            com.google.android.libraries.navigation.internal.ace.em emVar = (com.google.android.libraries.navigation.internal.ace.em) obj;
                            com.google.android.libraries.geo.mapcore.api.model.z zVar = cn.f30514a;
                            com.google.android.libraries.navigation.internal.adh.bb bbVar = (com.google.android.libraries.navigation.internal.adh.bb) emVar.H(5);
                            bbVar.z(emVar);
                            com.google.android.libraries.navigation.internal.ace.eh ehVar = (com.google.android.libraries.navigation.internal.ace.eh) bbVar;
                            if (!ehVar.f15117b.G()) {
                                ehVar.x();
                            }
                            com.google.android.libraries.navigation.internal.ace.em emVar2 = (com.google.android.libraries.navigation.internal.ace.em) ehVar.f15117b;
                            com.google.android.libraries.navigation.internal.ace.em emVar3 = com.google.android.libraries.navigation.internal.ace.em.f11905a;
                            emVar2.f11907b |= 1;
                            emVar2.f11908c = -4251373;
                            return (com.google.android.libraries.navigation.internal.ace.em) ehVar.v();
                        }
                    }) : e(emVarA2, new com.google.android.libraries.navigation.internal.ya.aa() { // from class: com.google.android.libraries.navigation.internal.ow.cf
                        @Override // com.google.android.libraries.navigation.internal.ya.aa
                        public final Object a(Object obj) {
                            com.google.android.libraries.navigation.internal.ace.em emVar = (com.google.android.libraries.navigation.internal.ace.em) obj;
                            com.google.android.libraries.geo.mapcore.api.model.z zVar = cn.f30514a;
                            com.google.android.libraries.navigation.internal.adh.bb bbVar = (com.google.android.libraries.navigation.internal.adh.bb) emVar.H(5);
                            bbVar.z(emVar);
                            com.google.android.libraries.navigation.internal.ace.eh ehVar = (com.google.android.libraries.navigation.internal.ace.eh) bbVar;
                            int i7 = emVarA.f11908c;
                            if (!ehVar.f15117b.G()) {
                                ehVar.x();
                            }
                            com.google.android.libraries.navigation.internal.ace.em emVar2 = (com.google.android.libraries.navigation.internal.ace.em) ehVar.f15117b;
                            emVar2.f11907b |= 1;
                            emVar2.f11908c = i7;
                            return (com.google.android.libraries.navigation.internal.ace.em) ehVar.v();
                        }
                    });
                    com.google.android.libraries.navigation.internal.adh.bb bbVar = (com.google.android.libraries.navigation.internal.adh.bb) dpVar.H(5);
                    bbVar.z(dpVar);
                    Cdo cdo = (Cdo) bbVar;
                    if (!cdo.f15117b.G()) {
                        cdo.x();
                    }
                    com.google.android.libraries.navigation.internal.adh.bi biVar = cdo.f15117b;
                    com.google.android.libraries.navigation.internal.ace.dp dpVar2 = (com.google.android.libraries.navigation.internal.ace.dp) biVar;
                    dpVar2.f11802b &= -5;
                    dpVar2.f11805e = -1L;
                    if (!biVar.G()) {
                        cdo.x();
                    }
                    com.google.android.libraries.navigation.internal.ace.dp dpVar3 = (com.google.android.libraries.navigation.internal.ace.dp) cdo.f15117b;
                    dpVar3.f11802b &= -17;
                    dpVar3.f11807g = 0;
                    cdo.D(com.google.android.libraries.navigation.internal.ace.er.f11943e);
                    int iA = anVarE.a();
                    if (!cdo.f15117b.G()) {
                        cdo.x();
                    }
                    com.google.android.libraries.navigation.internal.ace.dp dpVar4 = (com.google.android.libraries.navigation.internal.ace.dp) cdo.f15117b;
                    dpVar4.f11802b |= 2;
                    dpVar4.f11804d = iA;
                    list.add((com.google.android.libraries.navigation.internal.ace.dp) cdo.v());
                }
            }
            z8 = false;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.nu.at
    public final void j(com.google.android.libraries.navigation.internal.acg.bo boVar) {
        synchronized (this) {
            this.f30519f = boVar;
        }
    }
}

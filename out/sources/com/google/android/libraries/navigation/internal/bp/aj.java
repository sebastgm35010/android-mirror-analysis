package com.google.android.libraries.navigation.internal.bp;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import androidx.tracing.Trace;
import com.google.android.libraries.geo.mapcore.renderer.ax;
import com.google.android.libraries.navigation.internal.aco.ej;
import com.google.android.libraries.navigation.internal.aco.fe;
import com.google.android.libraries.navigation.internal.aco.ff;
import com.google.android.libraries.navigation.internal.aco.ig;
import com.google.android.libraries.navigation.internal.aef.Cdo;
import com.google.android.libraries.navigation.internal.bs.bd;
import com.google.android.libraries.navigation.internal.bs.be;
import com.google.android.libraries.navigation.internal.bs.bg;
import com.google.android.libraries.navigation.internal.bs.bh;
import com.google.android.libraries.navigation.internal.bs.bn;
import com.google.android.libraries.navigation.internal.bs.bp;
import com.google.android.libraries.navigation.internal.bs.by;
import com.google.android.libraries.navigation.internal.bs.bz;
import com.google.android.libraries.navigation.internal.bs.ca;
import com.google.android.libraries.navigation.internal.bs.cb;
import com.google.android.libraries.navigation.internal.cr.bx;
import com.google.android.libraries.navigation.internal.cr.cj;
import com.google.android.libraries.navigation.internal.cr.ck;
import com.google.android.libraries.navigation.internal.cr.cl;
import com.google.android.libraries.navigation.internal.cs.ay;
import com.google.android.libraries.navigation.internal.cs.bc;
import com.google.android.libraries.navigation.internal.ya.aw;
import com.google.android.libraries.navigation.internal.yc.da;
import com.google.android.libraries.navigation.internal.yc.em;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.go;
import com.google.android.libraries.navigation.internal.yc.lr;
import com.google.android.libraries.navigation.internal.yc.lw;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/* JADX INFO: loaded from: classes4.dex */
final class aj implements am {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.bw.h f20602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ap f20603b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ l f20604c;

    public aj(ap apVar, com.google.android.libraries.navigation.internal.bw.h hVar, l lVar) {
        this.f20602a = hVar;
        this.f20604c = lVar;
        this.f20603b = apVar;
    }

    static /* synthetic */ void a(an anVar, an anVar2) {
        if (anVar != null) {
            anVar.a();
        }
        anVar2.c();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.navigation.internal.bp.am
    public final void b(com.google.android.libraries.navigation.internal.bt.a aVar) throws Throwable {
        com.google.android.libraries.navigation.internal.br.t tVar;
        final an anVar;
        com.google.android.libraries.navigation.internal.br.ab abVar;
        final an anVar2;
        ap apVar;
        ap apVar2;
        ig igVar;
        Rect rect;
        boolean z6;
        Rect rect2;
        ap apVar3;
        ak akVar;
        int i7;
        int i8;
        int i9;
        er erVar;
        er erVarO;
        int i10;
        com.google.android.libraries.navigation.internal.mz.i.b();
        synchronized (this.f20603b.Q) {
            try {
                ap apVar4 = this.f20603b;
                if (this != apVar4.R.f20638b) {
                    return;
                }
                com.google.android.libraries.navigation.internal.np.p pVar = com.google.android.libraries.navigation.internal.np.p.f29444f;
                Rect rect3 = new Rect();
                apVar4.f20622l.f(pVar, rect3);
                ap apVar5 = this.f20603b;
                List list = aVar.f21210a;
                com.google.android.libraries.navigation.internal.bw.h hVar = this.f20602a;
                com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("createTripRouteOverlayList");
                com.google.android.libraries.navigation.internal.bw.b bVar = (com.google.android.libraries.navigation.internal.bw.b) hVar;
                be beVar = bVar.f21358a;
                try {
                    em emVar = new em();
                    ak akVar2 = new ak(apVar5);
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        try {
                            com.google.android.libraries.navigation.internal.bs.av avVar = (com.google.android.libraries.navigation.internal.bs.av) it.next();
                            long j7 = avVar.a().W;
                            er erVarD = bVar.f21374q ? ap.d(beVar, avVar.a(), apVar5.f20625o, apVar5.Z) : lr.f40142a;
                            Map map = (Map) apVar5.K.get(Long.valueOf(j7));
                            if (map == null) {
                                map = lw.f40155b;
                            }
                            Map map2 = map;
                            com.google.android.libraries.navigation.internal.oq.s sVar = apVar5.f20613c;
                            com.google.android.libraries.navigation.internal.no.e eVarB = apVar5.f20619i.b();
                            com.google.android.libraries.navigation.internal.ya.an anVar3 = apVar5.f20620j;
                            com.google.android.libraries.navigation.internal.pt.al alVar = apVar5.ab;
                            Iterator it2 = it;
                            Context context = apVar5.f20623m;
                            ak akVar3 = akVar2;
                            ax axVarE = apVar5.f20619i.e();
                            em emVar2 = emVar;
                            bx bxVar = apVar5.af;
                            be beVar2 = beVar;
                            boolean z7 = apVar5.f20629s;
                            if (z7) {
                                rect = rect3;
                                z6 = apVar5.ac == com.google.android.libraries.navigation.internal.rc.m.GUIDING;
                            } else {
                                rect = rect3;
                                z6 = bVar.f21373p;
                            }
                            boolean zC = apVar5.D.c();
                            com.google.android.libraries.navigation.internal.mb.b bVar2 = apVar5.f20633w;
                            com.google.android.libraries.navigation.internal.gk.d dVar = apVar5.f20625o;
                            boolean z8 = apVar5.f20626p;
                            com.google.android.libraries.navigation.internal.hi.d dVar2 = apVar5.f20628r;
                            avVar.a();
                            com.google.android.libraries.navigation.internal.bw.b bVar3 = bVar;
                            ap apVar6 = apVar5;
                            ak akVar4 = akVar3;
                            boolean z9 = z6;
                            Rect rect4 = rect;
                            com.google.android.libraries.navigation.internal.br.at atVar = new com.google.android.libraries.navigation.internal.br.at(sVar, avVar, eVarB, anVar3, alVar, context, axVarE, bxVar, z7, z9, zC, erVarD, rect4, bVar2, dVar, z8, dVar2, map2, ap.c(j7, apVar5.L), apVar5.Z, akVar4, apVar5.ai, apVar5.M);
                            ap apVar7 = apVar6;
                            com.google.android.libraries.navigation.internal.oj.t tVar2 = apVar7.f20631u;
                            em emVar3 = new em();
                            if (atVar.f20805y != 3) {
                                atVar.f20789i.clear();
                                int i11 = atVar.f20805y == 1 ? 1 : 0;
                                bd bdVar = atVar.f20795o;
                                bg bgVar = atVar.f20796p;
                                com.google.android.libraries.navigation.internal.gk.d dVar3 = atVar.f20800t;
                                ArrayList arrayList = new ArrayList();
                                com.google.android.libraries.navigation.internal.acv.al alVar2 = bdVar.f20980h;
                                com.google.android.libraries.navigation.internal.acv.al alVar3 = com.google.android.libraries.navigation.internal.acv.al.DRIVE;
                                if (alVar2 == alVar3 || alVar2 == com.google.android.libraries.navigation.internal.acv.al.TWO_WHEELER) {
                                    i7 = 0;
                                    i8 = bdVar.F().size() > 2 ? 1 : i7;
                                } else if (alVar2 == com.google.android.libraries.navigation.internal.acv.al.BICYCLE || alVar2 == com.google.android.libraries.navigation.internal.acv.al.WALK) {
                                    cb cbVar = bdVar.f20977e;
                                    if (cbVar.b() > 1) {
                                        i7 = 0;
                                    } else if (cbVar.b() == 1) {
                                        i7 = 0;
                                        if (cbVar.c(0).a() > 1) {
                                        }
                                    } else {
                                        i7 = 0;
                                    }
                                } else {
                                    i7 = 0;
                                    i8 = 0;
                                }
                                List listL = bdVar.L();
                                ArrayList arrayList2 = new ArrayList(bdVar.n());
                                com.google.android.libraries.navigation.internal.acv.al alVar4 = bdVar.f20980h;
                                if (alVar4 == alVar3 || alVar4 == com.google.android.libraries.navigation.internal.acv.al.TWO_WHEELER) {
                                    rect2 = rect4;
                                    apVar3 = apVar7;
                                    akVar = akVar4;
                                    bn[] bnVarArrY = bdVar.Y();
                                    com.google.android.libraries.navigation.internal.ya.ar.a(bnVarArrY.length == bdVar.n() + (-1));
                                    i9 = 0;
                                    com.google.android.libraries.geo.mapcore.api.model.z zVarJ = bgVar.d().j(0);
                                    bdVar.z(0);
                                    erVar = null;
                                    arrayList2.add(new com.google.android.libraries.navigation.internal.cr.au(zVarJ, null));
                                    int i12 = 0;
                                    while (i12 < bnVarArrY.length) {
                                        int i13 = bnVarArrY[i12].f21043k;
                                        if (i13 >= 0 && i13 < listL.size()) {
                                            bdVar.z(i12 + 1);
                                            com.google.android.libraries.geo.mapcore.api.model.z zVar = (com.google.android.libraries.geo.mapcore.api.model.z) listL.get(i13);
                                            if (i12 == 0) {
                                                i12 = 0;
                                            }
                                            arrayList2.add(new com.google.android.libraries.navigation.internal.cr.au(zVar, null));
                                        }
                                        i12++;
                                    }
                                } else {
                                    cb cbVar2 = bdVar.f20977e;
                                    if (alVar4 == com.google.android.libraries.navigation.internal.acv.al.TAXI && cbVar2.b() == 0) {
                                        arrayList2.add(new com.google.android.libraries.navigation.internal.cr.au((com.google.android.libraries.geo.mapcore.api.model.z) listL.get(i7)));
                                    }
                                    com.google.android.libraries.navigation.internal.aef.aq aqVar = dVar3.z().f16394h;
                                    if (aqVar == null) {
                                        aqVar = com.google.android.libraries.navigation.internal.aef.aq.f16382a;
                                    }
                                    int iA = com.google.android.libraries.navigation.internal.aef.ap.a(aqVar.f16384b);
                                    if (iA == 0) {
                                        iA = com.google.android.libraries.navigation.internal.aef.ap.f16377a;
                                    }
                                    int i14 = iA != com.google.android.libraries.navigation.internal.aef.ap.f16379c ? i7 : 1;
                                    int i15 = i7;
                                    int i16 = i15;
                                    while (i15 < cbVar2.b()) {
                                        com.google.android.libraries.navigation.internal.bs.as asVarC = cbVar2.c(i15);
                                        ap apVar8 = apVar7;
                                        ak akVar5 = akVar4;
                                        cb cbVar3 = cbVar2;
                                        int i17 = 0;
                                        int i18 = 0;
                                        while (i17 < asVarC.a()) {
                                            bp bpVarB = asVarC.b(i17);
                                            Rect rect5 = rect4;
                                            com.google.android.libraries.navigation.internal.bs.as asVar = asVarC;
                                            bn bnVarB = bpVarB.b(0, i18, 0);
                                            i18++;
                                            if (bpVarB.j()) {
                                                if (i14 != 0) {
                                                    i16 = 1;
                                                } else {
                                                    i10 = 0;
                                                }
                                                i17++;
                                                asVarC = asVar;
                                                rect4 = rect5;
                                            } else {
                                                i10 = i14;
                                            }
                                            if (i16 == 0 || i10 == 0) {
                                                int i19 = bnVarB.f21043k;
                                                if (i19 >= 0 && i19 < listL.size()) {
                                                    arrayList2.add(new com.google.android.libraries.navigation.internal.cr.au((com.google.android.libraries.geo.mapcore.api.model.z) listL.get(i19)));
                                                }
                                            } else {
                                                i16 = 0;
                                            }
                                            i17++;
                                            asVarC = asVar;
                                            rect4 = rect5;
                                        }
                                        i15++;
                                        akVar4 = akVar5;
                                        cbVar2 = cbVar3;
                                        apVar7 = apVar8;
                                    }
                                    rect2 = rect4;
                                    apVar3 = apVar7;
                                    akVar = akVar4;
                                    if (i16 == 0) {
                                        arrayList2.add(new com.google.android.libraries.navigation.internal.cr.au((com.google.android.libraries.geo.mapcore.api.model.z) go.d(listL)));
                                    }
                                    i9 = 0;
                                    erVar = null;
                                }
                                int i20 = i11 ^ 1;
                                int size = i11 != 0 ? arrayList2.size() : arrayList2.size() - 1;
                                int i21 = 1;
                                while (i20 < size) {
                                    com.google.android.libraries.geo.mapcore.api.model.r rVarT = ((com.google.android.libraries.navigation.internal.cr.au) arrayList2.get(i20)).f21668a.t();
                                    if (i8 == 0 || i20 == 0) {
                                        arrayList.add(new com.google.android.libraries.navigation.internal.cr.as(rVarT, i20 == 0 ? 1 : i20 == arrayList2.size() + (-1) ? 3 : 2));
                                    } else {
                                        arrayList.add(new com.google.android.libraries.navigation.internal.cr.x(rVarT, i21));
                                        i21++;
                                    }
                                    i20++;
                                }
                                if (bdVar.f20980h == com.google.android.libraries.navigation.internal.acv.al.TRANSIT) {
                                    com.google.android.libraries.navigation.internal.aef.aq aqVar2 = dVar3.z().f16394h;
                                    if (aqVar2 == null) {
                                        aqVar2 = com.google.android.libraries.navigation.internal.aef.aq.f16382a;
                                    }
                                    int iA2 = com.google.android.libraries.navigation.internal.aef.ap.a(aqVar2.f16384b);
                                    if (iA2 == 0) {
                                        iA2 = com.google.android.libraries.navigation.internal.aef.ap.f16377a;
                                    }
                                    if (iA2 != com.google.android.libraries.navigation.internal.aef.ap.f16379c) {
                                        ArrayList arrayList3 = new ArrayList();
                                        ca caVarW = bdVar.w();
                                        int length = caVarW.f21095a.length;
                                        for (int i22 = i9; i22 < length; i22++) {
                                            by byVar = caVarW.f21095a[i22];
                                            er erVarO2 = byVar == null ? erVar : er.o(byVar.f21087a);
                                            if (erVarO2 != null) {
                                                for (int i23 = 1; i23 < erVarO2.size() - 1; i23++) {
                                                    bz bzVar = (bz) erVarO2.get(i23);
                                                    arrayList3.add(new cl(bzVar.f21089b.f3646a.t(), cj.c(bzVar.f21093f), ck.INTERMEDIATE));
                                                }
                                            }
                                        }
                                        erVarO = er.o(arrayList3);
                                    } else {
                                        erVarO = lr.f40142a;
                                    }
                                } else {
                                    erVarO = lr.f40142a;
                                }
                                arrayList.addAll(erVarO);
                                Iterator it3 = arrayList.iterator();
                                while (it3.hasNext()) {
                                    emVar3.h(((com.google.android.libraries.navigation.internal.cr.at) it3.next()).a(atVar.f20806z, com.google.android.libraries.geo.mapcore.renderer.cj.POLYLINE_MEASLES.a()));
                                }
                            } else {
                                rect2 = rect4;
                                apVar3 = apVar7;
                                akVar = akVar4;
                            }
                            er erVarG = emVar3.g();
                            atVar.f20787g = erVarG;
                            com.google.android.libraries.navigation.internal.br.k kVar = new com.google.android.libraries.navigation.internal.br.k(atVar.f20798r, erVarG, tVar2, atVar.f20782b, atVar.f20786f, Optional.ofNullable((com.google.android.libraries.navigation.internal.qo.a) atVar.f20799s.b(new com.google.android.libraries.navigation.internal.ya.aa() { // from class: com.google.android.libraries.navigation.internal.br.ac
                                @Override // com.google.android.libraries.navigation.internal.ya.aa
                                public final Object a(Object obj) {
                                    int i24 = at.C;
                                    return ((com.google.android.libraries.navigation.internal.nx.b) obj).o();
                                }
                            }).f()));
                            atVar.f20788h = kVar;
                            atVar.f20798r.f(kVar);
                            atVar.f20798r.o();
                            atVar.f20781a.b();
                            atVar.f20790j.f();
                            emVar2.h(atVar);
                            emVar = emVar2;
                            akVar2 = akVar;
                            rect3 = rect2;
                            it = it2;
                            bVar = bVar3;
                            apVar5 = apVar3;
                            beVar = beVar2;
                        } catch (Throwable th) {
                            th = th;
                            Throwable th2 = th;
                            if (dVarB == null) {
                                throw th2;
                            }
                            try {
                                Trace.endSection();
                                throw th2;
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                                throw th2;
                            }
                        }
                    }
                    Rect rect6 = rect3;
                    er erVarG2 = emVar.g();
                    if (dVarB != null) {
                        Trace.endSection();
                    }
                    ap apVar9 = this.f20603b;
                    List list2 = aVar.f21210a;
                    com.google.android.libraries.navigation.internal.bw.h hVar2 = this.f20602a;
                    em emVar4 = new em();
                    com.google.android.libraries.navigation.internal.no.e eVarB2 = apVar9.f20619i.b();
                    er erVar2 = lr.f40142a;
                    com.google.android.libraries.navigation.internal.br.a aVar2 = new com.google.android.libraries.navigation.internal.br.a();
                    com.google.android.libraries.navigation.internal.gk.d dVar4 = apVar9.f20625o;
                    Objects.requireNonNull(dVar4);
                    aVar2.f20727a = dVar4;
                    Context context2 = apVar9.f20623m;
                    Objects.requireNonNull(context2);
                    aVar2.f20728b = context2;
                    com.google.android.libraries.navigation.internal.l.a aVar3 = apVar9.ad;
                    Objects.requireNonNull(aVar3);
                    aVar2.f20741o = aVar3;
                    com.google.android.libraries.navigation.internal.bq.d dVar5 = apVar9.f20612b;
                    Objects.requireNonNull(dVar5);
                    aVar2.f20729c = dVar5;
                    er erVarO3 = er.o(list2);
                    Objects.requireNonNull(erVarO3);
                    aVar2.f20730d = erVarO3;
                    com.google.android.libraries.navigation.internal.bw.g gVar = ((com.google.android.libraries.navigation.internal.bw.b) hVar2).f21372o;
                    Objects.requireNonNull(gVar);
                    aVar2.f20731e = gVar;
                    aVar2.f20732f = rect6;
                    aVar2.f20733g = apVar9.f20626p;
                    aVar2.f20740n = (byte) 1;
                    com.google.android.libraries.navigation.internal.nu.ag agVarT = eVarB2.T();
                    Objects.requireNonNull(agVarT);
                    aVar2.f20734h = agVarT;
                    com.google.android.libraries.navigation.internal.nu.au auVarV = eVarB2.V();
                    Objects.requireNonNull(auVarV);
                    aVar2.f20735i = auVarV;
                    com.google.android.libraries.navigation.internal.ya.an anVarB = apVar9.f20620j.b(new x());
                    Objects.requireNonNull(anVarB);
                    aVar2.f20736j = anVarB;
                    com.google.android.libraries.navigation.internal.pt.h hVarB = eVarB2.b();
                    Objects.requireNonNull(hVarB);
                    aVar2.f20737k = hVarB;
                    com.google.android.libraries.navigation.internal.ya.an anVarB2 = apVar9.f20620j.b(new com.google.android.libraries.navigation.internal.ya.aa() { // from class: com.google.android.libraries.navigation.internal.bp.u
                        @Override // com.google.android.libraries.navigation.internal.ya.aa
                        public final Object a(Object obj) {
                            int i24 = ap.aj;
                            return ((com.google.android.libraries.navigation.internal.nx.b) obj).h();
                        }
                    });
                    Objects.requireNonNull(anVarB2);
                    aVar2.f20738l = anVarB2;
                    com.google.android.libraries.navigation.internal.ya.ar.q(erVar2);
                    Objects.requireNonNull(erVar2);
                    aVar2.f20739m = erVar2;
                    if (aVar2.f20740n != 1 || aVar2.f20727a == null || aVar2.f20728b == null || aVar2.f20741o == null || aVar2.f20729c == null || aVar2.f20730d == null || aVar2.f20731e == null || aVar2.f20732f == null || aVar2.f20734h == null || aVar2.f20735i == null || aVar2.f20737k == null) {
                        throw new IllegalStateException();
                    }
                    er erVar3 = apVar9.Y;
                    int size2 = erVar3.size();
                    for (int i24 = 0; i24 < size2; i24++) {
                        emVar4.h(((com.google.android.libraries.navigation.internal.br.n) erVar3.get(i24)).a());
                    }
                    er erVarG3 = emVar4.g();
                    if ((((Cdo) this.f20603b.ag.f20455a.b()).aR || ((Cdo) this.f20603b.ag.f20455a.b()).aS) && ((com.google.android.libraries.navigation.internal.bw.b) this.f20602a).f21358a.k() && ((com.google.android.libraries.navigation.internal.bw.b) this.f20602a).f21358a.f().f20980h != com.google.android.libraries.navigation.internal.acv.al.WALK) {
                        bd bdVarF = ((com.google.android.libraries.navigation.internal.bw.b) this.f20602a).f21358a.f();
                        er erVarO4 = er.o(bdVarF.f20977e.f21096a.f14350k);
                        ap apVar10 = this.f20603b;
                        tVar = new com.google.android.libraries.navigation.internal.br.t(erVarO4, apVar10.f20619i.b().T(), ((com.google.android.libraries.navigation.internal.nx.b) ((aw) apVar10.f20620j).f39454a).h(), bdVarF, new com.google.android.libraries.navigation.internal.cu.b(), apVar10.f20617g, apVar10.ac, apVar10.f20626p);
                    } else {
                        tVar = null;
                    }
                    synchronized (this.f20603b.T) {
                        try {
                            ap apVar11 = this.f20603b;
                            anVar = apVar11.U;
                            apVar11.g();
                            List list3 = aVar.f21210a;
                            com.google.android.libraries.navigation.internal.nk.d dVarB2 = com.google.android.libraries.navigation.internal.nk.e.b("createDirectionsRouteOverlay");
                            try {
                                ap apVar12 = this.f20603b;
                                com.google.android.libraries.navigation.internal.oq.s sVar2 = apVar12.f20613c;
                                Resources resources = apVar12.f20623m.getResources();
                                bn bnVar = ((com.google.android.libraries.navigation.internal.bw.b) this.f20602a).f21363f;
                                com.google.android.libraries.navigation.internal.no.e eVarB3 = this.f20603b.f20619i.b();
                                boolean z10 = ((com.google.android.libraries.navigation.internal.bw.b) this.f20602a).f21373p;
                                boolean zC2 = this.f20603b.f20619i.C();
                                boolean zB = this.f20603b.f20619i.B(com.google.android.libraries.navigation.internal.np.h.f29432d);
                                ap apVar13 = this.f20603b;
                                boolean z11 = apVar13.f20629s;
                                boolean z12 = ((com.google.android.libraries.navigation.internal.bw.b) this.f20602a).f21375r;
                                com.google.android.libraries.navigation.internal.tw.g gVar2 = apVar13.f20624n;
                                ay ayVar = (ay) apVar13.f20630t.a();
                                boolean z13 = this.f20603b.f20625o.y().f16370g;
                                bc bcVar = (bc) this.f20602a.m().a();
                                boolean z14 = ((com.google.android.libraries.navigation.internal.bw.b) this.f20602a).f21383z;
                                ap apVar14 = this.f20603b;
                                try {
                                    com.google.android.libraries.navigation.internal.br.g gVar3 = new com.google.android.libraries.navigation.internal.br.g(sVar2, list3, resources, bnVar, eVarB3, tVar, z10, zC2, zB, z11, z12, false, rect6, gVar2, ayVar, z13, bcVar, z14, apVar14.f20625o, apVar14.f20623m, apVar14.aa, apVar14.ab, null, apVar14.f20626p);
                                    gVar3.d(this.f20602a.P());
                                    bh bhVar = this.f20603b.E;
                                    if (bhVar != null) {
                                        gVar3.f(bhVar);
                                    }
                                    Boolean bool = this.f20603b.F;
                                    if (bool != null) {
                                        gVar3.e(bool.booleanValue());
                                    }
                                    if (dVarB2 != null) {
                                        Trace.endSection();
                                    }
                                    com.google.android.libraries.navigation.internal.nk.d dVarB3 = com.google.android.libraries.navigation.internal.nk.e.b("maybeCreateTrafficVisualizationOverlay");
                                    try {
                                        com.google.android.libraries.navigation.internal.bw.h hVar3 = this.f20602a;
                                        if (((com.google.android.libraries.navigation.internal.bw.b) hVar3).f21374q) {
                                            ap apVar15 = this.f20603b;
                                            be beVar3 = ((com.google.android.libraries.navigation.internal.bw.b) hVar3).f21358a;
                                            er erVarE = (beVar3.k() && (igVar = beVar3.f().f20991s) != null) ? da.c(igVar.f14158g).b(new com.google.android.libraries.navigation.internal.ya.as() { // from class: com.google.android.libraries.navigation.internal.bp.v
                                                @Override // com.google.android.libraries.navigation.internal.ya.as
                                                public final boolean a(Object obj) {
                                                    ej ejVar = (ej) obj;
                                                    int i25 = ap.aj;
                                                    if (ejVar == null) {
                                                        return false;
                                                    }
                                                    fe feVar = (ejVar.f13731c == 22 ? (ff) ejVar.f13732d : ff.f13822a).f13833k;
                                                    if (feVar == null) {
                                                        feVar = fe.f13816a;
                                                    }
                                                    return feVar.f13819c == 1;
                                                }
                                            }).e() : lr.f40142a;
                                            er erVar4 = erVarE;
                                            com.google.android.libraries.navigation.internal.no.i iVar = apVar15.f20619i;
                                            com.google.android.libraries.navigation.internal.br.ab abVar2 = new com.google.android.libraries.navigation.internal.br.ab(erVar4, apVar15.f20620j, apVar15.ab, null, iVar.b().U(), iVar.b().V(), iVar.b().T(), iVar.b().b(), new com.google.android.libraries.navigation.internal.nw.h(iVar.b().S()), apVar15.f20623m, apVar15.f20616f, iVar.f29384u.i(), iVar.C(), new al(apVar15), apVar15.f20625o, apVar15.Z, apVar15.f20626p);
                                            if (dVarB3 != null) {
                                                Trace.endSection();
                                            }
                                            abVar = abVar2;
                                        } else {
                                            if (dVarB3 != null) {
                                                Trace.endSection();
                                            }
                                            abVar = null;
                                        }
                                        anVar2 = new an(gVar3, erVarG2, abVar, erVarG3);
                                        apVar = this.f20603b;
                                        apVar.U = anVar2;
                                    } catch (Throwable th4) {
                                        if (dVarB3 == null) {
                                            throw th4;
                                        }
                                        try {
                                            Trace.endSection();
                                            throw th4;
                                        } catch (Throwable th5) {
                                            th4.addSuppressed(th5);
                                            throw th4;
                                        }
                                    }
                                } catch (Throwable th6) {
                                    th = th6;
                                    Throwable th7 = th;
                                    if (dVarB2 == null) {
                                        throw th7;
                                    }
                                    try {
                                        Trace.endSection();
                                        throw th7;
                                    } catch (Throwable th8) {
                                        th7.addSuppressed(th8);
                                        throw th7;
                                    }
                                }
                            } catch (Throwable th9) {
                                th = th9;
                            }
                        } catch (Throwable th10) {
                            throw th10;
                        }
                    }
                    synchronized (apVar.Q) {
                        try {
                            apVar2 = this.f20603b;
                            aq aqVar3 = apVar2.R;
                            if (this == aqVar3.f20638b) {
                                aqVar3.f20639c = true;
                            }
                        } catch (Throwable th11) {
                            throw th11;
                        }
                    }
                    synchronized (apVar2.T) {
                        this.f20603b.f20618h.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.bp.ai
                            @Override // java.lang.Runnable
                            public final void run() {
                                aj.a(anVar, anVar2);
                            }
                        });
                        this.f20604c.a(this.f20602a, aVar);
                    }
                } catch (Throwable th12) {
                    th = th12;
                }
            } catch (Throwable th13) {
                throw th13;
            }
        }
    }
}

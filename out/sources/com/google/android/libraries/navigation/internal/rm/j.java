package com.google.android.libraries.navigation.internal.rm;

import android.content.Context;
import android.content.Intent;
import com.google.android.libraries.geo.mapcore.api.model.ak;
import com.google.android.libraries.geo.mapcore.api.model.au;
import com.google.android.libraries.geo.mapcore.api.model.z;
import com.google.android.libraries.navigation.internal.aco.bk;
import com.google.android.libraries.navigation.internal.aco.bm;
import com.google.android.libraries.navigation.internal.aco.cm;
import com.google.android.libraries.navigation.internal.aco.dv;
import com.google.android.libraries.navigation.internal.aco.ee;
import com.google.android.libraries.navigation.internal.aco.eh;
import com.google.android.libraries.navigation.internal.aco.ej;
import com.google.android.libraries.navigation.internal.aco.gg;
import com.google.android.libraries.navigation.internal.aco.gh;
import com.google.android.libraries.navigation.internal.aco.gq;
import com.google.android.libraries.navigation.internal.aco.gt;
import com.google.android.libraries.navigation.internal.aco.gu;
import com.google.android.libraries.navigation.internal.aco.ht;
import com.google.android.libraries.navigation.internal.aco.hu;
import com.google.android.libraries.navigation.internal.aco.hz;
import com.google.android.libraries.navigation.internal.aco.ic;
import com.google.android.libraries.navigation.internal.aco.id;
import com.google.android.libraries.navigation.internal.aco.ie;
import com.google.android.libraries.navigation.internal.aco.ig;
import com.google.android.libraries.navigation.internal.aco.je;
import com.google.android.libraries.navigation.internal.aco.jz;
import com.google.android.libraries.navigation.internal.aco.ke;
import com.google.android.libraries.navigation.internal.aco.kf;
import com.google.android.libraries.navigation.internal.aco.kg;
import com.google.android.libraries.navigation.internal.acv.al;
import com.google.android.libraries.navigation.internal.adh.bb;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.aef.hd;
import com.google.android.libraries.navigation.internal.aef.he;
import com.google.android.libraries.navigation.internal.aef.hf;
import com.google.android.libraries.navigation.internal.aef.hl;
import com.google.android.libraries.navigation.internal.aef.ho;
import com.google.android.libraries.navigation.internal.aef.hp;
import com.google.android.libraries.navigation.internal.aef.hv;
import com.google.android.libraries.navigation.internal.aef.ij;
import com.google.android.libraries.navigation.internal.bs.ac;
import com.google.android.libraries.navigation.internal.bs.ae;
import com.google.android.libraries.navigation.internal.bs.af;
import com.google.android.libraries.navigation.internal.bs.bd;
import com.google.android.libraries.navigation.internal.bs.be;
import com.google.android.libraries.navigation.internal.bs.cg;
import com.google.android.libraries.navigation.internal.hi.y;
import com.google.android.libraries.navigation.internal.io.ap;
import com.google.android.libraries.navigation.internal.rp.p;
import com.google.android.libraries.navigation.internal.wf.ez;
import com.google.android.libraries.navigation.internal.wf.fa;
import com.google.android.libraries.navigation.internal.wf.fc;
import com.google.android.libraries.navigation.internal.wf.fd;
import com.google.android.libraries.navigation.internal.wf.fe;
import com.google.android.libraries.navigation.internal.wf.ff;
import com.google.android.libraries.navigation.internal.ya.am;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.ya.as;
import com.google.android.libraries.navigation.internal.ya.br;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.fv;
import com.google.android.libraries.navigation.internal.yc.lr;
import com.google.android.libraries.navigation.internal.yu.bn;
import com.google.android.libraries.navigation.internal.yu.bp;
import com.google.android.libraries.navigation.internal.yu.bq;
import com.google.android.libraries.navigation.internal.yu.bs;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class j implements com.google.android.libraries.navigation.internal.uu.d {
    private final com.google.android.libraries.navigation.internal.jp.n A;
    private final p B;
    private final br C;
    private String D;
    private Intent E;
    private final com.google.android.libraries.navigation.internal.rc.n F;
    private final com.google.android.libraries.navigation.internal.rc.f G;
    private final Executor H;
    private final h I;
    private final g J;
    private final c L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ir.e f34156a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.qc.a f34157b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.mb.b f34158c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f34159d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.nh.p f34160e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.uu.i f34161f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f34162g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f34163h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f34164i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final m f34165j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.uu.b f34167l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f34170o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f34171p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.dd.a f34172q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.uy.a f34173r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ez f34174s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public fc f34175t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public fd f34176u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ff f34177v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public fe f34178w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.uu.g f34179x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.rp.k f34180y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.hi.d f34181z;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.rl.e f34166k = com.google.android.libraries.navigation.internal.rl.e.f34120a;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.rl.d f34168m = com.google.android.libraries.navigation.internal.rl.d.b().a();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f34169n = true;
    private final i K = new i(this);

    public j(com.google.android.libraries.navigation.internal.dd.a aVar, com.google.android.libraries.navigation.internal.rc.n nVar, com.google.android.libraries.navigation.internal.rc.f fVar, Executor executor, com.google.android.libraries.navigation.internal.uu.g gVar, m mVar, com.google.android.libraries.navigation.internal.uy.a aVar2, com.google.android.libraries.navigation.internal.rp.k kVar, com.google.android.libraries.navigation.internal.hi.d dVar, com.google.android.libraries.navigation.internal.ir.e eVar, com.google.android.libraries.navigation.internal.jp.n nVar2, p pVar, com.google.android.libraries.navigation.internal.qc.a aVar3, com.google.android.libraries.navigation.internal.mb.b bVar, Context context, br brVar) {
        this.f34172q = aVar;
        this.F = nVar;
        this.G = fVar;
        this.H = executor;
        this.f34179x = gVar;
        this.f34173r = aVar2;
        this.f34180y = kVar;
        this.f34181z = dVar;
        this.f34156a = eVar;
        this.A = nVar2;
        this.f34165j = mVar;
        this.B = pVar;
        this.f34157b = aVar3;
        this.f34158c = bVar;
        this.f34159d = context;
        this.C = brVar;
        c cVar = new c(this, aVar3);
        this.L = cVar;
        this.f34160e = new com.google.android.libraries.navigation.internal.nh.p();
        this.I = new h(this);
        this.J = new g(this);
        executor.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.rm.b
            @Override // java.lang.Runnable
            public final void run() {
                j jVar = this.f34136a;
                jVar.m(13);
                jVar.f34170o = jVar.f34157b.a() > 0;
                jVar.r();
            }
        });
        aVar3.c(cVar);
    }

    private final synchronized void C(com.google.android.libraries.navigation.internal.rl.e eVar, bd bdVar, com.google.android.libraries.navigation.internal.rl.d dVar, boolean z6) {
        try {
            this.f34160e.b(new com.google.android.libraries.navigation.internal.ux.a(eVar, dVar));
            boolean z7 = false;
            if (bdVar != null || eVar.f34124e != null) {
                if (!am.a(bdVar, eVar.f34124e)) {
                    z7 = true;
                }
            }
            if (!((Boolean) this.C.a()).booleanValue() || ((this.f34162g && !z6) || !z7)) {
                return;
            }
            this.H.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.rm.a
                @Override // java.lang.Runnable
                public final void run() {
                    fc fcVar = this.f34135a.f34175t;
                    if (fcVar != null) {
                        fcVar.a();
                    }
                }
            });
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void A(fc fcVar) {
        try {
            if (((Boolean) this.C.a()).booleanValue()) {
                this.f34175t = fcVar;
            }
            this.f34165j.f34194g = fcVar;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void B(String str, int i7, long j7, com.google.android.libraries.navigation.internal.vb.b bVar) {
        try {
            if (str.equals(this.D)) {
                bn bnVar = (bn) bq.f41093a.q();
                if (!bnVar.f15117b.G()) {
                    bnVar.x();
                }
                bi biVar = bnVar.f15117b;
                bq bqVar = (bq) biVar;
                bqVar.f41095b |= 1;
                bqVar.f41096c = str;
                if (!biVar.G()) {
                    bnVar.x();
                }
                bi biVar2 = bnVar.f15117b;
                bq bqVar2 = (bq) biVar2;
                int i8 = i7 - 1;
                if (i7 == 0) {
                    throw null;
                }
                bqVar2.f41097d = i8;
                bqVar2.f41095b |= 2;
                if (!biVar2.G()) {
                    bnVar.x();
                }
                bq bqVar3 = (bq) bnVar.f15117b;
                bqVar3.f41095b |= 4;
                bqVar3.f41098e = j7;
                if (bVar != null) {
                    String strI = com.google.android.libraries.navigation.internal.yq.g.f40602e.i(bVar.m());
                    if (!bnVar.f15117b.G()) {
                        bnVar.x();
                    }
                    bq bqVar4 = (bq) bnVar.f15117b;
                    bqVar4.f41095b |= 8;
                    bqVar4.f41099f = strI;
                }
                com.google.android.libraries.navigation.internal.yu.br brVar = (com.google.android.libraries.navigation.internal.yu.br) bs.f41100a.q();
                bq bqVar5 = (bq) bnVar.v();
                if (!brVar.f15117b.G()) {
                    brVar.x();
                }
                bs bsVar = (bs) brVar.f15117b;
                bqVar5.getClass();
                bsVar.f41104d = bqVar5;
                bsVar.f41102b |= 1;
                bs bsVar2 = (bs) brVar.v();
                com.google.android.libraries.navigation.internal.ju.g gVar = new com.google.android.libraries.navigation.internal.ju.g();
                gVar.b(com.google.android.libraries.navigation.internal.ys.p.aH);
                gVar.f26971a = bsVar2;
                this.A.n(gVar.a());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized cg a() {
        bd bdVar;
        Context context;
        jz jzVar;
        al alVarB;
        com.google.android.libraries.navigation.internal.rl.e eVarB;
        int i7;
        he heVar;
        try {
            if (!this.f34166k.d()) {
                return null;
            }
            this.f34165j.c();
            com.google.android.libraries.navigation.internal.rl.e eVar = this.f34166k;
            bd bdVar2 = eVar.f34124e;
            Context context2 = this.f34159d;
            ar.q(eVar.f34123d);
            int i8 = 5;
            if (eVar.f34122c.size() == 1) {
                eVarB = com.google.android.libraries.navigation.internal.rl.e.f34120a;
                bdVar = bdVar2;
            } else {
                af afVar = eVar.f34123d;
                ar.a(afVar.f20901c.size() > 2);
                hp hpVar = afVar.f20899a.f20879a.f17219c;
                if (hpVar == null) {
                    hpVar = hp.f17126a;
                }
                hl hlVar = hpVar.f17129c;
                if (hlVar == null) {
                    hlVar = hl.f17090a;
                }
                bb bbVar = (bb) hlVar.H(5);
                bbVar.z(hlVar);
                hf hfVar = (hf) bbVar;
                if (((hl) hfVar.f15117b).f17093c.size() == 0) {
                    ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.cf.a.f21557a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F('r')).p("Directions has no waypoints.");
                } else {
                    if (!hfVar.f15117b.G()) {
                        hfVar.x();
                    }
                    hl hlVar2 = (hl) hfVar.f15117b;
                    bz bzVar = hlVar2.f17093c;
                    if (!bzVar.c()) {
                        hlVar2.f17093c = bi.y(bzVar);
                    }
                    hlVar2.f17093c.remove(0);
                }
                hl hlVar3 = (hl) hfVar.f15117b;
                if (hlVar3.f17096f < hlVar3.f17094d.size()) {
                    kg kgVarC = hfVar.c(((hl) hfVar.f15117b).f17096f);
                    bb bbVar2 = (bb) kgVarC.H(5);
                    bbVar2.z(kgVarC);
                    jzVar = (jz) bbVar2;
                    if (((kg) jzVar.f15117b).f14347h.size() == 0) {
                        ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.cf.a.f21557a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F('q')).p("Trip proto has no first path.");
                        bdVar = bdVar2;
                        context = context2;
                    } else {
                        if (((kg) jzVar.f15117b).f14347h.size() <= 0 || (jzVar.c(0).f13940b & 1) == 0) {
                            i7 = 0;
                        } else {
                            id idVar = jzVar.c(0).f13941c;
                            if (idVar == null) {
                                idVar = id.f14135a;
                            }
                            bm bmVar = idVar.f14140e;
                            if (bmVar == null) {
                                bmVar = bm.f13465a;
                            }
                            int i9 = bmVar.f13468c;
                            List<ej> listUnmodifiableList = Collections.unmodifiableList(((kg) jzVar.f15117b).f14350k);
                            ArrayList arrayList = new ArrayList();
                            for (ej ejVar : listUnmodifiableList) {
                                if (ejVar.f13731c == 31) {
                                    bm bmVar2 = ((eh) ejVar.f13732d).f13725c;
                                    if (bmVar2 == null) {
                                        bmVar2 = bm.f13465a;
                                    }
                                    bb bbVar3 = (bb) bmVar2.H(i8);
                                    bbVar3.z(bmVar2);
                                    bk bkVar = (bk) bbVar3;
                                    bi biVar = bkVar.f15117b;
                                    int i10 = ((bm) biVar).f13468c - i9;
                                    if (i10 > 0) {
                                        if (!biVar.G()) {
                                            bkVar.x();
                                        }
                                        bm bmVar3 = (bm) bkVar.f15117b;
                                        bmVar3.f13467b |= 1;
                                        bmVar3.f13468c = i10;
                                        eh ehVar = ejVar.f13731c == 31 ? (eh) ejVar.f13732d : eh.f13722a;
                                        bb bbVar4 = (bb) ehVar.H(5);
                                        bbVar4.z(ehVar);
                                        ee eeVar = (ee) bbVar4;
                                        if (!eeVar.f15117b.G()) {
                                            eeVar.x();
                                        }
                                        eh ehVar2 = (eh) eeVar.f15117b;
                                        bm bmVar4 = (bm) bkVar.v();
                                        bmVar4.getClass();
                                        ehVar2.f13725c = bmVar4;
                                        ehVar2.f13724b |= 1;
                                        eh ehVar3 = (eh) eeVar.v();
                                        bb bbVar5 = (bb) ejVar.H(5);
                                        bbVar5.z(ejVar);
                                        dv dvVar = (dv) bbVar5;
                                        if (!dvVar.f15117b.G()) {
                                            dvVar.x();
                                        }
                                        ej ejVar2 = (ej) dvVar.f15117b;
                                        ehVar3.getClass();
                                        ejVar2.f13732d = ehVar3;
                                        ejVar2.f13731c = 31;
                                        arrayList.add((ej) dvVar.v());
                                    }
                                    i8 = 5;
                                }
                            }
                            if (!jzVar.f15117b.G()) {
                                jzVar.x();
                            }
                            bi biVar2 = jzVar.f15117b;
                            ((kg) biVar2).f14350k = dj.f15216a;
                            if (!biVar2.G()) {
                                jzVar.x();
                            }
                            kg kgVar = (kg) jzVar.f15117b;
                            bz bzVar2 = kgVar.f14350k;
                            if (!bzVar2.c()) {
                                kgVar.f14350k = bi.y(bzVar2);
                            }
                            com.google.android.libraries.navigation.internal.adh.b.n(arrayList, kgVar.f14350k);
                            i7 = 0;
                        }
                        id idVar2 = jzVar.c(i7).f13941c;
                        if (idVar2 == null) {
                            idVar2 = id.f14135a;
                        }
                        ig igVar = ((kg) jzVar.f15117b).f14348i;
                        if (igVar == null) {
                            igVar = ig.f14151a;
                        }
                        bm bmVar5 = idVar2.f14140e;
                        if (bmVar5 == null) {
                            bmVar5 = bm.f13465a;
                        }
                        int i11 = bmVar5.f13468c;
                        bb bbVar6 = (bb) igVar.H(5);
                        bbVar6.z(igVar);
                        ie ieVar = (ie) bbVar6;
                        if (((ig) ieVar.f15117b).f14154c.size() > 0) {
                            while (((ig) ieVar.f15117b).f14154c.size() > 0 && ieVar.c(0).f14002c < i11) {
                                ieVar.e();
                            }
                            if (((ig) ieVar.f15117b).f14154c.size() > 0) {
                                long j7 = ieVar.c(0).f14003d;
                                int i12 = 0;
                                while (i12 < ((ig) ieVar.f15117b).f14154c.size()) {
                                    gt gtVarC = ieVar.c(i12);
                                    bb bbVar7 = (bb) gtVarC.H(5);
                                    bbVar7.z(gtVarC);
                                    gq gqVar = (gq) bbVar7;
                                    bi biVar3 = gqVar.f15117b;
                                    int i13 = ((gt) biVar3).f14002c - i11;
                                    if (!biVar3.G()) {
                                        gqVar.x();
                                    }
                                    bi biVar4 = gqVar.f15117b;
                                    int i14 = i11;
                                    gt gtVar = (gt) biVar4;
                                    bd bdVar3 = bdVar2;
                                    gtVar.f14001b |= 1;
                                    gtVar.f14002c = i13;
                                    Context context3 = context2;
                                    long j8 = ((gt) biVar4).f14003d - j7;
                                    if (!biVar4.G()) {
                                        gqVar.x();
                                    }
                                    gt gtVar2 = (gt) gqVar.f15117b;
                                    gtVar2.f14001b |= 2;
                                    gtVar2.f14003d = j8;
                                    ieVar.f(i12, gqVar);
                                    i12++;
                                    context2 = context3;
                                    i11 = i14;
                                    bdVar2 = bdVar3;
                                }
                            }
                        }
                        bdVar = bdVar2;
                        context = context2;
                        if (!ieVar.f15117b.G()) {
                            ieVar.x();
                        }
                        bi biVar5 = ieVar.f15117b;
                        dj djVar = dj.f15216a;
                        ((ig) biVar5).f14156e = djVar;
                        if (!biVar5.G()) {
                            ieVar.x();
                        }
                        bi biVar6 = ieVar.f15117b;
                        ((ig) biVar6).f14157f = djVar;
                        if (!biVar6.G()) {
                            ieVar.x();
                        }
                        bi biVar7 = ieVar.f15117b;
                        ((ig) biVar7).f14158g = djVar;
                        if (!biVar7.G()) {
                            ieVar.x();
                        }
                        bi biVar8 = ieVar.f15117b;
                        ig igVar2 = (ig) biVar8;
                        igVar2.f14160i = null;
                        igVar2.f14153b &= -17;
                        if (!biVar8.G()) {
                            ieVar.x();
                        }
                        ig igVar3 = (ig) ieVar.f15117b;
                        igVar3.f14153b &= -33;
                        igVar3.f14161j = 0;
                        ig igVar4 = (ig) ieVar.v();
                        if (!jzVar.f15117b.G()) {
                            jzVar.x();
                        }
                        bi biVar9 = jzVar.f15117b;
                        kg kgVar2 = (kg) biVar9;
                        kgVar2.f14348i = null;
                        kgVar2.f14341b &= -33;
                        if (!biVar9.G()) {
                            jzVar.x();
                        }
                        kg kgVar3 = (kg) jzVar.f15117b;
                        igVar4.getClass();
                        kgVar3.f14348i = igVar4;
                        kgVar3.f14341b |= 32;
                        id idVar3 = ((kg) jzVar.f15117b).f14346g;
                        if (idVar3 == null) {
                            idVar3 = id.f14135a;
                        }
                        bm bmVar6 = idVar3.f14140e;
                        if (bmVar6 == null) {
                            bmVar6 = bm.f13465a;
                        }
                        com.google.android.libraries.navigation.internal.zp.d dVar = idVar3.f14141f;
                        if (dVar == null) {
                            dVar = com.google.android.libraries.navigation.internal.zp.d.f42550a;
                        }
                        bb bbVar8 = (bb) idVar3.H(5);
                        bbVar8.z(idVar3);
                        ic icVar = (ic) bbVar8;
                        bb bbVar9 = (bb) bmVar6.H(5);
                        bbVar9.z(bmVar6);
                        bk bkVar2 = (bk) bbVar9;
                        int i15 = bmVar6.f13468c;
                        bm bmVar7 = idVar2.f14140e;
                        if (bmVar7 == null) {
                            bmVar7 = bm.f13465a;
                        }
                        int i16 = i15 - bmVar7.f13468c;
                        if (!bkVar2.f15117b.G()) {
                            bkVar2.x();
                        }
                        bm bmVar8 = (bm) bkVar2.f15117b;
                        bmVar8.f13467b |= 1;
                        bmVar8.f13468c = i16;
                        if (!icVar.f15117b.G()) {
                            icVar.x();
                        }
                        id idVar4 = (id) icVar.f15117b;
                        bm bmVar9 = (bm) bkVar2.v();
                        bmVar9.getClass();
                        idVar4.f14140e = bmVar9;
                        idVar4.f14137b |= 4;
                        bb bbVar10 = (bb) dVar.H(5);
                        bbVar10.z(dVar);
                        com.google.android.libraries.navigation.internal.zp.c cVar = (com.google.android.libraries.navigation.internal.zp.c) bbVar10;
                        int i17 = dVar.f42553c;
                        com.google.android.libraries.navigation.internal.zp.d dVar2 = idVar2.f14141f;
                        if (dVar2 == null) {
                            dVar2 = com.google.android.libraries.navigation.internal.zp.d.f42550a;
                        }
                        int i18 = i17 - dVar2.f42553c;
                        if (!cVar.f15117b.G()) {
                            cVar.x();
                        }
                        com.google.android.libraries.navigation.internal.zp.d dVar3 = (com.google.android.libraries.navigation.internal.zp.d) cVar.f15117b;
                        dVar3.f42552b |= 1;
                        dVar3.f42553c = i18;
                        if (!icVar.f15117b.G()) {
                            icVar.x();
                        }
                        id idVar5 = (id) icVar.f15117b;
                        com.google.android.libraries.navigation.internal.zp.d dVar4 = (com.google.android.libraries.navigation.internal.zp.d) cVar.v();
                        dVar4.getClass();
                        idVar5.f14141f = dVar4;
                        idVar5.f14137b |= 8;
                        if ((idVar3.f14137b & 256) == 0 || (idVar2.f14137b & 256) == 0) {
                            if (!icVar.f15117b.G()) {
                                icVar.x();
                            }
                            id idVar6 = (id) icVar.f15117b;
                            idVar6.f14144i = null;
                            idVar6.f14137b &= -257;
                        } else {
                            cm cmVar = idVar3.f14144i;
                            if (cmVar == null) {
                                cmVar = cm.f13573a;
                            }
                            cm cmVar2 = idVar2.f14144i;
                            if (cmVar2 == null) {
                                cmVar2 = cm.f13573a;
                            }
                            bb bbVar11 = (bb) cmVar.H(5);
                            bbVar11.z(cmVar);
                            com.google.android.libraries.navigation.internal.aco.bz bzVar3 = (com.google.android.libraries.navigation.internal.aco.bz) bbVar11;
                            if ((cmVar.f13575b & 1) == 0 || (cmVar2.f13575b & 1) == 0) {
                                if (!bzVar3.f15117b.G()) {
                                    bzVar3.x();
                                }
                                cm cmVar3 = (cm) bzVar3.f15117b;
                                cmVar3.f13576c = null;
                                cmVar3.f13575b &= -2;
                            } else {
                                com.google.android.libraries.navigation.internal.zp.d dVar5 = cmVar.f13576c;
                                int i19 = (dVar5 == null ? com.google.android.libraries.navigation.internal.zp.d.f42550a : dVar5).f42553c;
                                com.google.android.libraries.navigation.internal.zp.d dVar6 = cmVar2.f13576c;
                                if (dVar6 == null) {
                                    dVar6 = com.google.android.libraries.navigation.internal.zp.d.f42550a;
                                }
                                int i20 = i19 - dVar6.f42553c;
                                if (dVar5 == null) {
                                    dVar5 = com.google.android.libraries.navigation.internal.zp.d.f42550a;
                                }
                                bb bbVar12 = (bb) dVar5.H(5);
                                bbVar12.z(dVar5);
                                com.google.android.libraries.navigation.internal.zp.c cVar2 = (com.google.android.libraries.navigation.internal.zp.c) bbVar12;
                                if (!cVar2.f15117b.G()) {
                                    cVar2.x();
                                }
                                com.google.android.libraries.navigation.internal.zp.d dVar7 = (com.google.android.libraries.navigation.internal.zp.d) cVar2.f15117b;
                                dVar7.f42552b |= 1;
                                dVar7.f42553c = i20;
                                if (!bzVar3.f15117b.G()) {
                                    bzVar3.x();
                                }
                                cm cmVar4 = (cm) bzVar3.f15117b;
                                com.google.android.libraries.navigation.internal.zp.d dVar8 = (com.google.android.libraries.navigation.internal.zp.d) cVar2.v();
                                dVar8.getClass();
                                cmVar4.f13576c = dVar8;
                                cmVar4.f13575b |= 1;
                            }
                            if (!bzVar3.f15117b.G()) {
                                bzVar3.x();
                            }
                            bi biVar10 = bzVar3.f15117b;
                            cm cmVar5 = (cm) biVar10;
                            cmVar5.f13578e = null;
                            cmVar5.f13575b &= -9;
                            if (!biVar10.G()) {
                                bzVar3.x();
                            }
                            bi biVar11 = bzVar3.f15117b;
                            cm cmVar6 = (cm) biVar11;
                            cmVar6.f13580g = null;
                            cmVar6.f13575b &= -33;
                            if (!biVar11.G()) {
                                bzVar3.x();
                            }
                            bi biVar12 = bzVar3.f15117b;
                            cm cmVar7 = (cm) biVar12;
                            cmVar7.f13579f = null;
                            cmVar7.f13575b &= -17;
                            if (!biVar12.G()) {
                                bzVar3.x();
                            }
                            cm cmVar8 = (cm) bzVar3.f15117b;
                            cmVar8.f13582i = null;
                            cmVar8.f13575b &= -129;
                            cm cmVar9 = (cm) bzVar3.v();
                            if (!icVar.f15117b.G()) {
                                icVar.x();
                            }
                            id idVar7 = (id) icVar.f15117b;
                            cmVar9.getClass();
                            idVar7.f14144i = cmVar9;
                            idVar7.f14137b |= 256;
                        }
                        if (!icVar.f15117b.G()) {
                            icVar.x();
                        }
                        id idVar8 = (id) icVar.f15117b;
                        idVar8.f14137b &= -3;
                        idVar8.f14139d = id.f14135a.f14139d;
                        id idVarV = icVar.v();
                        if (!jzVar.f15117b.G()) {
                            jzVar.x();
                        }
                        kg kgVar4 = (kg) jzVar.f15117b;
                        idVarV.getClass();
                        kgVar4.f14346g = idVarV;
                        kgVar4.f14341b |= 16;
                        jzVar.d();
                        int i21 = -1;
                        for (int i22 = 0; i22 < ((kg) jzVar.f15117b).f14347h.size(); i22++) {
                            gh ghVarC = jzVar.c(i22);
                            bb bbVar13 = (bb) ghVarC.H(5);
                            bbVar13.z(ghVarC);
                            gg ggVar = (gg) bbVar13;
                            for (int i23 = 0; i23 < ((gh) ggVar.f15117b).f13943e.size(); i23++) {
                                hz hzVarC = ggVar.c(i23);
                                bb bbVar14 = (bb) hzVarC.H(5);
                                bbVar14.z(hzVarC);
                                hu huVar = (hu) bbVar14;
                                for (int i24 = 0; i24 < ((hz) huVar.f15117b).f14122d.size(); i24++) {
                                    ht htVarC = huVar.c(i24);
                                    bb bbVar15 = (bb) htVarC.H(5);
                                    bbVar15.z(htVarC);
                                    gu guVar = (gu) bbVar15;
                                    if (i21 < 0) {
                                        i21 = ((ht) guVar.f15117b).f14101s;
                                    }
                                    bi biVar13 = guVar.f15117b;
                                    int i25 = ((ht) biVar13).f14101s - i21;
                                    if (!biVar13.G()) {
                                        guVar.x();
                                    }
                                    ht htVar = (ht) guVar.f15117b;
                                    htVar.f14084b |= 8192;
                                    htVar.f14101s = i25;
                                    huVar.d(i24, guVar);
                                }
                                ggVar.d(i23, huVar);
                            }
                            jzVar.e(i22, ggVar);
                        }
                        if (((kg) jzVar.f15117b).f14351l < ((hl) hfVar.f15117b).f17099i.size()) {
                            he heVarD = hfVar.d(((kg) jzVar.f15117b).f14351l);
                            if (!hfVar.f15117b.G()) {
                                hfVar.x();
                            }
                            ((hl) hfVar.f15117b).f17099i = dj.f15216a;
                            hd hdVar = (hd) he.f17076a.q();
                            int i26 = heVarD.f17081e;
                            if (!hdVar.f15117b.G()) {
                                hdVar.x();
                            }
                            he heVar2 = (he) hdVar.f15117b;
                            heVar2.f17078b |= 1;
                            heVar2.f17081e = i26;
                            int size = heVarD.f17079c.size() - 1;
                            if (i21 > size) {
                                ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.cf.a.f21557a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(111)).t("index (%d) must not be greater than size (%d) b/193847656", i21, size);
                                heVar = (he) hdVar.v();
                            } else {
                                int iD = 0;
                                int iD2 = 0;
                                for (int i27 = 0; i27 <= i21; i27++) {
                                    iD += heVarD.f17079c.d(i27);
                                    iD2 += heVarD.f17080d.d(i27);
                                }
                                hdVar.c(iD);
                                hdVar.d(iD2);
                                for (int i28 = i21 + 1; i28 < heVarD.f17079c.size(); i28++) {
                                    hdVar.c(heVarD.f17079c.d(i28));
                                    hdVar.d(heVarD.f17080d.d(i28));
                                }
                                heVar = (he) hdVar.v();
                            }
                            hfVar.e(heVar);
                            if (!jzVar.f15117b.G()) {
                                jzVar.x();
                            }
                            kg kgVar5 = (kg) jzVar.f15117b;
                            kgVar5.f14341b |= 512;
                            kgVar5.f14351l = 0;
                        } else {
                            ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.cf.a.f21557a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F('p')).p("Trip compact polyline index is larger than the number of polylines.");
                        }
                        List<kf> listUnmodifiableList2 = Collections.unmodifiableList(((kg) jzVar.f15117b).f14365z);
                        ArrayList arrayList2 = new ArrayList();
                        for (kf kfVar : listUnmodifiableList2) {
                            int i29 = kfVar.f14338c;
                            if (i29 != 0) {
                                bb bbVar16 = (bb) kfVar.H(5);
                                bbVar16.z(kfVar);
                                int i30 = i29 - 1;
                                ke keVar = (ke) bbVar16;
                                if (!keVar.f15117b.G()) {
                                    keVar.x();
                                }
                                kf kfVar2 = (kf) keVar.f15117b;
                                kfVar2.f14337b |= 1;
                                kfVar2.f14338c = i30;
                                arrayList2.add((kf) keVar.v());
                            }
                        }
                        if (!jzVar.f15117b.G()) {
                            jzVar.x();
                        }
                        bi biVar14 = jzVar.f15117b;
                        ((kg) biVar14).f14365z = dj.f15216a;
                        if (!biVar14.G()) {
                            jzVar.x();
                        }
                        kg kgVar6 = (kg) jzVar.f15117b;
                        bz bzVar4 = kgVar6.f14365z;
                        if (!bzVar4.c()) {
                            kgVar6.f14365z = bi.y(bzVar4);
                        }
                        com.google.android.libraries.navigation.internal.adh.b.n(arrayList2, kgVar6.f14365z);
                    }
                    if (!hfVar.f15117b.G()) {
                        hfVar.x();
                    }
                    ((hl) hfVar.f15117b).f17094d = dj.f15216a;
                    hfVar.f(jzVar);
                    if (!hfVar.f15117b.G()) {
                        hfVar.x();
                    }
                    hl hlVar4 = (hl) hfVar.f15117b;
                    hlVar4.f17092b |= 2;
                    hlVar4.f17096f = 0;
                } else {
                    bdVar = bdVar2;
                    context = context2;
                    ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.cf.a.f21557a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F('n')).p("Selected trip index is larger than the number of directions.");
                    jzVar = null;
                }
                if (jzVar != null) {
                    id idVar9 = ((kg) jzVar.f15117b).f14346g;
                    if (idVar9 == null) {
                        idVar9 = id.f14135a;
                    }
                    alVarB = al.b(idVar9.f14138c);
                    if (alVarB == null) {
                        alVarB = al.DRIVE;
                    }
                } else {
                    alVarB = null;
                }
                ae aeVar = new ae();
                com.google.android.libraries.navigation.internal.aef.ig igVar5 = (com.google.android.libraries.navigation.internal.aef.ig) ij.f17216a.r(afVar.f20899a.f20879a);
                hp hpVar2 = hp.f17126a;
                ho hoVar = (ho) hpVar2.q();
                if (!hoVar.f15117b.G()) {
                    hoVar.x();
                }
                hp hpVar3 = (hp) hoVar.f15117b;
                hl hlVar5 = (hl) hfVar.v();
                hlVar5.getClass();
                hpVar3.f17129c = hlVar5;
                hpVar3.f17128b |= 1;
                hp hpVar4 = afVar.f20899a.f20879a.f17219c;
                if (hpVar4 != null) {
                    hpVar2 = hpVar4;
                }
                bz bzVar5 = hpVar2.f17133g;
                if (!hoVar.f15117b.G()) {
                    hoVar.x();
                }
                hp hpVar5 = (hp) hoVar.f15117b;
                bz bzVar6 = hpVar5.f17133g;
                if (!bzVar6.c()) {
                    hpVar5.f17133g = bi.y(bzVar6);
                }
                com.google.android.libraries.navigation.internal.adh.b.n(bzVar5, hpVar5.f17133g);
                if (!igVar5.f15117b.G()) {
                    igVar5.x();
                }
                ij ijVar = (ij) igVar5.f15117b;
                hp hpVar6 = (hp) hoVar.v();
                hpVar6.getClass();
                ijVar.f17219c = hpVar6;
                ijVar.f17218b |= 1;
                aeVar.f20887a = new ac((ij) igVar5.v());
                er erVar = afVar.f20901c;
                aeVar.d(erVar.subList(1, erVar.size()));
                aeVar.c(afVar.c());
                aeVar.f20893g = afVar.f20905g;
                if (alVarB != null) {
                    aeVar.f20888b = alVarB;
                }
                eVarB = com.google.android.libraries.navigation.internal.rl.e.b(new af(aeVar), context);
            }
            this.f34166k = eVarB;
            if (eVarB.d()) {
                q(this.f34166k, bdVar, this.f34168m);
            } else {
                q(com.google.android.libraries.navigation.internal.rl.e.f34120a, bdVar, this.f34168m);
            }
            if (!this.f34166k.d()) {
                p();
                return null;
            }
            if (this.f34162g) {
                if (!this.f34164i) {
                    com.google.android.libraries.navigation.internal.hp.m.a(5, "Warning: It looks like NavGuidanceController.continueToNextDestination() was called immediately after NavGuidanceController.startGuidance(). In order to start navigating to the next waypoint, continueToNextDestination() should be called first. Did you mean to call them in the opposite order?");
                }
                n();
            }
            this.f34163h = false;
            return this.f34166k.a();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.uu.d
    public final synchronized com.google.android.libraries.navigation.internal.rl.e b() {
        return this.f34166k;
    }

    public final synchronized com.google.android.libraries.navigation.internal.rl.j c() {
        if (!this.f34166k.d()) {
            return null;
        }
        if (!this.f34165j.e()) {
            com.google.android.libraries.navigation.internal.rl.e eVar = this.f34166k;
            ar.q(eVar.f34124e);
            int[] iArrX = eVar.f34124e.X(0.0d);
            ig.a aVarI = eVar.f34124e.I();
            return new com.google.android.libraries.navigation.internal.rl.j(iArrX[0], eVar.f34124e.W(0.0d)[0], aVarI.f14168e);
        }
        m mVar = this.f34165j;
        ar.r(mVar.f34192e, "hasRemainingRoute is false.");
        double dA = mVar.f34192e.a();
        bd bdVar = mVar.f34192e.f34054b;
        return new com.google.android.libraries.navigation.internal.rl.j(bdVar.X(dA)[0], bdVar.W(dA)[0], bdVar.I().f14168e);
    }

    public final synchronized m d() {
        return this.f34165j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized com.google.android.libraries.navigation.internal.uz.a e() {
        if (!this.f34166k.d()) {
            return null;
        }
        if (this.f34165j.e()) {
            return new com.google.android.libraries.navigation.internal.uz.a(this.f34166k.a(), this.f34165j.b());
        }
        com.google.android.libraries.navigation.internal.rl.e eVar = this.f34166k;
        ar.q(eVar.f34124e);
        return new com.google.android.libraries.navigation.internal.uz.a((cg) eVar.f34122c.get(0), com.google.android.libraries.navigation.internal.rl.e.c((au) eVar.f34124e.M().get(0)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized List f() {
        if (!this.f34166k.d()) {
            return new ArrayList();
        }
        com.google.android.libraries.navigation.internal.rl.e eVar = this.f34166k;
        ar.q(eVar.f34124e);
        List listM = eVar.f34124e.M();
        int size = eVar.f34122c.size();
        ar.l(listM.size() == size, "The number of subPolylines does not match the number of destinations.");
        ArrayList arrayList = new ArrayList(size);
        for (int i7 = 0; i7 < size; i7++) {
            arrayList.add(new com.google.android.libraries.navigation.internal.uz.a((cg) eVar.f34122c.get(i7), com.google.android.libraries.navigation.internal.rl.e.c((au) listM.get(i7))));
        }
        if (this.f34165j.e()) {
            arrayList.set(0, new com.google.android.libraries.navigation.internal.uz.a(this.f34166k.a(), this.f34165j.b()));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized List g() {
        if (!this.f34166k.d()) {
            return new ArrayList();
        }
        int i7 = 0;
        if (!this.f34165j.e()) {
            com.google.android.libraries.navigation.internal.rl.e eVar = this.f34166k;
            ar.q(eVar.f34124e);
            int[] iArrX = eVar.f34124e.X(0.0d);
            int[] iArrW = eVar.f34124e.W(0.0d);
            er erVar = eVar.f34124e.G;
            ArrayList arrayList = new ArrayList(iArrX.length);
            while (i7 < iArrX.length) {
                arrayList.add(new com.google.android.libraries.navigation.internal.rl.j(iArrX[i7], iArrW[i7], ((ig.a) erVar.get(i7)).f14168e));
                i7++;
            }
            return arrayList;
        }
        m mVar = this.f34165j;
        ar.r(mVar.f34192e, "hasRemainingRoute is false.");
        double dA = mVar.f34192e.a();
        bd bdVar = mVar.f34192e.f34054b;
        int[] iArrX2 = bdVar.X(dA);
        int[] iArrW2 = bdVar.W(dA);
        er erVar2 = bdVar.G;
        int length = iArrX2.length;
        int length2 = iArrW2.length;
        boolean z6 = length == length2 && length2 == ((lr) erVar2).f40144c;
        Integer numValueOf = Integer.valueOf(length);
        Integer numValueOf2 = Integer.valueOf(length2);
        if (!z6) {
            throw new IllegalStateException(com.google.android.libraries.navigation.internal.ya.bq.a("ETA array size = %s Distance array size = %s Delay category list size = %s", numValueOf, numValueOf2, erVar2));
        }
        ArrayList arrayList2 = new ArrayList(length);
        while (i7 < iArrX2.length) {
            arrayList2.add(new com.google.android.libraries.navigation.internal.rl.j(iArrX2[i7], iArrW2[i7], ((ig.a) erVar2.get(i7)).f14168e));
            i7++;
        }
        return arrayList2;
    }

    public final synchronized List h() {
        ArrayList arrayList;
        try {
            m mVar = this.f34165j;
            ak akVarL = ak.l(mVar.f34191d);
            if (!mVar.f34191d.isEmpty()) {
                float fE = (float) ((z) mVar.f34191d.get(0)).e();
                if (akVarL.f3637b.length > 4) {
                    float f7 = fE * 4.0f;
                    int iE = akVarL.e();
                    boolean[] zArr = new boolean[iE];
                    zArr[0] = true;
                    int i7 = iE - 1;
                    zArr[i7] = true;
                    int iH = akVarL.h(f7 * f7, 0, i7, new z(), new z(), new z(), new z(), zArr) + 2;
                    if (iH != iE) {
                        int[] iArr = new int[iH + iH];
                        int i8 = 0;
                        for (int i9 = 0; i9 < iE; i9++) {
                            if (zArr[i9]) {
                                int i10 = i9 + i9;
                                int[] iArr2 = akVarL.f3637b;
                                iArr[i8] = iArr2[i10];
                                i8 += 2;
                                iArr[i8 + 1] = iArr2[i10 + 1];
                            }
                        }
                        akVarL = new ak(iArr, akVarL.f3640e, akVarL.f3638c, akVarL.f3639d, akVarL.f3641f);
                    }
                }
            }
            arrayList = new ArrayList(akVarL.e());
            Iterator it = akVarL.p().iterator();
            while (it.hasNext()) {
                arrayList.add(m.a((z) it.next()));
            }
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    public final synchronized void i() {
        k();
        this.f34157b.d(this.L);
    }

    public final synchronized void j() {
        this.f34179x.a();
        com.google.android.libraries.navigation.internal.rl.e eVar = com.google.android.libraries.navigation.internal.rl.e.f34120a;
        C(eVar, this.f34166k.f34124e, this.f34168m, true);
        this.f34166k = eVar;
        this.D = null;
        p();
    }

    public final synchronized void k() {
        this.f34179x.a();
        this.D = null;
        this.f34174s = null;
        this.f34176u = null;
        this.f34177v = null;
        this.f34178w = null;
        this.f34175t = null;
        this.f34165j.f34194g = null;
        com.google.android.libraries.navigation.internal.uu.i iVar = this.f34161f;
        if (iVar != null) {
            iVar.h();
        }
    }

    public final synchronized void l(int i7) {
        m(i7);
    }

    public final synchronized void m(int i7) {
        try {
            ap.UI_THREAD.f();
            this.B.f34703a = 1 == (i7 & 1);
            if ((i7 & 4) != 0) {
                this.f34180y.d(com.google.android.libraries.navigation.internal.rp.l.UNMUTED);
            } else if ((i7 & 2) != 0) {
                this.f34180y.d(com.google.android.libraries.navigation.internal.rp.l.MINIMAL);
            } else {
                this.f34180y.d(com.google.android.libraries.navigation.internal.rp.l.MUTED);
            }
            this.f34181z.n(y.aK, (i7 & 8) != 0);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void n() {
        try {
            if (this.f34166k.d()) {
                af afVar = this.f34166k.f34123d;
                com.google.android.libraries.navigation.internal.rt.c cVar = new com.google.android.libraries.navigation.internal.rt.c();
                cVar.f34798a = com.google.android.libraries.navigation.internal.rl.f.GUIDED_NAV;
                cVar.f34799b = afVar;
                cVar.f34801d = ((com.google.android.libraries.navigation.internal.rl.b) this.f34168m).f34119a;
                cVar.f34800c = ((com.google.android.libraries.navigation.internal.bs.l) this.f34166k.f34121b).f21122a;
                cVar.f34804g = afVar.c().f17148d == 64;
                this.f34173r.e(new com.google.android.libraries.navigation.internal.rt.d(cVar), this.E);
            }
            if (!this.f34162g) {
                this.f34165j.d();
                com.google.android.libraries.navigation.internal.ir.e eVar = this.f34156a;
                i iVar = this.K;
                fv fvVar = new fv();
                ap apVar = ap.UI_THREAD;
                fvVar.b(com.google.android.libraries.navigation.internal.rw.o.class, new k(0, com.google.android.libraries.navigation.internal.rw.o.class, iVar, apVar));
                fvVar.b(com.google.android.libraries.navigation.internal.rw.d.class, new k(1, com.google.android.libraries.navigation.internal.rw.d.class, iVar, apVar));
                eVar.c(iVar, fvVar.a());
                this.F.a(this.I, this.H);
                this.G.c(this.J, this.H);
            }
            this.f34162g = true;
            this.f34163h = false;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void o(Intent intent) {
        this.E = intent;
        n();
    }

    public final synchronized void p() {
        if (this.f34162g) {
            this.f34162g = false;
            this.f34163h = true;
            this.f34164i = false;
            this.f34173r.f();
            this.f34156a.e(this.K);
            this.F.b(this.I);
            this.G.d(this.J);
        }
    }

    public final synchronized void q(com.google.android.libraries.navigation.internal.rl.e eVar, bd bdVar, com.google.android.libraries.navigation.internal.rl.d dVar) {
        C(eVar, bdVar, dVar, false);
    }

    public final void r() {
        boolean z6 = true;
        if (!this.f34170o && this.f34169n) {
            z6 = false;
        }
        this.f34156a.a(z6 ? com.google.android.libraries.navigation.internal.sp.b.f36020a : com.google.android.libraries.navigation.internal.sp.b.f36021b);
    }

    public final void s(be beVar) {
        synchronized (this) {
            try {
                af afVar = this.f34166k.f34123d;
                if (afVar != null) {
                    com.google.android.libraries.navigation.internal.ye.j jVar = bd.f20973a;
                    ar.a(beVar.k());
                    bd bdVarF = beVar.f();
                    ar.q(bdVarF);
                    hp hpVar = bdVarF.f20975c.f17219c;
                    if (hpVar == null) {
                        hpVar = hp.f17126a;
                    }
                    hl hlVar = hpVar.f17129c;
                    if (hlVar == null) {
                        hlVar = hl.f17090a;
                    }
                    hf hfVar = (hf) hl.f17090a.r(hlVar);
                    if (!hfVar.f15117b.G()) {
                        hfVar.x();
                    }
                    bi biVar = hfVar.f15117b;
                    dj djVar = dj.f15216a;
                    ((hl) biVar).f17094d = djVar;
                    if (!biVar.G()) {
                        hfVar.x();
                    }
                    ((hl) hfVar.f15117b).f17099i = djVar;
                    HashSet hashSet = new HashSet();
                    Iterator it = beVar.iterator();
                    int i7 = 0;
                    int i8 = 0;
                    while (it.hasNext()) {
                        bd bdVar = (bd) it.next();
                        hashSet.addAll(bdVar.f20975c.f17220d);
                        hp hpVar2 = bdVar.f20975c.f17219c;
                        if (hpVar2 == null) {
                            hpVar2 = hp.f17126a;
                        }
                        hl hlVar2 = hpVar2.f17129c;
                        if (hlVar2 == null) {
                            hlVar2 = hl.f17090a;
                        }
                        kg kgVar = (kg) hlVar2.f17094d.get(bdVar.f20976d);
                        bb bbVar = (bb) kgVar.H(5);
                        bbVar.z(kgVar);
                        jz jzVar = (jz) bbVar;
                        ig igVar = bdVar.f20991s;
                        if (igVar == null || igVar.equals(ig.f14151a)) {
                            if (!jzVar.f15117b.G()) {
                                jzVar.x();
                            }
                            kg kgVar2 = (kg) jzVar.f15117b;
                            kg kgVar3 = kg.f14340a;
                            kgVar2.f14348i = null;
                            kgVar2.f14341b &= -33;
                        } else {
                            if (!jzVar.f15117b.G()) {
                                jzVar.x();
                            }
                            kg kgVar4 = (kg) jzVar.f15117b;
                            kg kgVar5 = kg.f14340a;
                            kgVar4.f14348i = igVar;
                            kgVar4.f14341b |= 32;
                        }
                        je jeVar = bdVar.C;
                        if (jeVar != null) {
                            if (!jzVar.f15117b.G()) {
                                jzVar.x();
                            }
                            kg kgVar6 = (kg) jzVar.f15117b;
                            kgVar6.f14356q = jeVar;
                            kgVar6.f14341b |= 131072;
                        } else {
                            if (!jzVar.f15117b.G()) {
                                jzVar.x();
                            }
                            kg kgVar7 = (kg) jzVar.f15117b;
                            kgVar7.f14356q = null;
                            kgVar7.f14341b &= -131073;
                        }
                        if ((kgVar.f14341b & 512) != 0) {
                            hfVar.e((he) hlVar2.f17099i.get(kgVar.f14351l));
                            if (!jzVar.f15117b.G()) {
                                jzVar.x();
                            }
                            kg kgVar8 = (kg) jzVar.f15117b;
                            kgVar8.f14341b |= 512;
                            kgVar8.f14351l = i7;
                            i7++;
                        }
                        if (bdVar == bdVarF) {
                            if (!hfVar.f15117b.G()) {
                                hfVar.x();
                            }
                            hl hlVar3 = (hl) hfVar.f15117b;
                            hlVar3.f17092b |= 2;
                            hlVar3.f17096f = i8;
                        }
                        i8++;
                        hfVar.g((kg) jzVar.v());
                    }
                    hp hpVar3 = hp.f17126a;
                    ho hoVar = (ho) hpVar3.q();
                    if (!hoVar.f15117b.G()) {
                        hoVar.x();
                    }
                    hp hpVar4 = (hp) hoVar.f15117b;
                    hl hlVar4 = (hl) hfVar.v();
                    hlVar4.getClass();
                    hpVar4.f17129c = hlVar4;
                    hpVar4.f17128b |= 1;
                    hp hpVar5 = bdVarF.f20975c.f17219c;
                    if (hpVar5 == null) {
                        hpVar5 = hpVar3;
                    }
                    com.google.android.libraries.navigation.internal.aba.b bVar = hpVar5.f17130d;
                    if (bVar == null) {
                        bVar = com.google.android.libraries.navigation.internal.aba.b.f8420a;
                    }
                    if (!hoVar.f15117b.G()) {
                        hoVar.x();
                    }
                    hp hpVar6 = (hp) hoVar.f15117b;
                    bVar.getClass();
                    hpVar6.f17130d = bVar;
                    hpVar6.f17128b |= 4;
                    hp hpVar7 = bdVarF.f20975c.f17219c;
                    if (hpVar7 != null) {
                        hpVar3 = hpVar7;
                    }
                    String str = hpVar3.f17131e;
                    if (!hoVar.f15117b.G()) {
                        hoVar.x();
                    }
                    hp hpVar8 = (hp) hoVar.f15117b;
                    str.getClass();
                    hpVar8.f17128b |= 16;
                    hpVar8.f17131e = str;
                    com.google.android.libraries.navigation.internal.aef.ig igVar2 = (com.google.android.libraries.navigation.internal.aef.ig) ij.f17216a.q();
                    hp hpVar9 = (hp) hoVar.v();
                    if (!igVar2.f15117b.G()) {
                        igVar2.x();
                    }
                    ij ijVar = (ij) igVar2.f15117b;
                    hpVar9.getClass();
                    ijVar.f17219c = hpVar9;
                    ijVar.f17218b |= 1;
                    if (!igVar2.f15117b.G()) {
                        igVar2.x();
                    }
                    ij ijVar2 = (ij) igVar2.f15117b;
                    bz bzVar = ijVar2.f17220d;
                    if (!bzVar.c()) {
                        ijVar2.f17220d = bi.y(bzVar);
                    }
                    com.google.android.libraries.navigation.internal.adh.b.n(hashSet, ijVar2.f17220d);
                    ac acVar = new ac((ij) igVar2.v());
                    bd bdVarF2 = beVar.f();
                    ae aeVar = new ae(afVar);
                    aeVar.f20887a = acVar;
                    aeVar.d(bdVarF2.F());
                    aeVar.f20890d = bdVarF2.f20987o;
                    this.f34166k = com.google.android.libraries.navigation.internal.rl.e.b(new af(aeVar), this.f34159d);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized void t(bd bdVar) {
        try {
            if (!this.f34162g) {
                ak akVar = !this.f34166k.f34121b.l() ? this.f34166k.f34121b.f().f20983k : null;
                if (akVar != null && !akVar.equals(bdVar.f20983k)) {
                    be beVar = this.f34166k.f34121b;
                    ak akVar2 = bdVar.f20983k;
                    er erVarB = beVar.b();
                    int i7 = 0;
                    while (true) {
                        if (i7 >= erVarB.size()) {
                            i7 = -1;
                            break;
                        }
                        ak akVar3 = ((bd) erVarB.get(i7)).f20983k;
                        if (((bd) erVarB.get(i7)).f20983k.equals(akVar2)) {
                            break;
                        } else {
                            i7++;
                        }
                    }
                    if (i7 >= 0) {
                        com.google.android.libraries.navigation.internal.rl.e eVar = this.f34166k;
                        bd bdVar2 = eVar.f34124e;
                        s(eVar.f34121b.j(i7));
                        q(this.f34166k, bdVar2, this.f34168m);
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0076, code lost:
    
        if (r8 == false) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized boolean u(com.google.android.libraries.navigation.internal.sn.h r8) {
        /*
            r7 = this;
            monitor-enter(r7)
            boolean r0 = r8.f35872h     // Catch: java.lang.Throwable -> L2e
            if (r0 == 0) goto L7b
            com.google.android.libraries.navigation.internal.rl.e r0 = r7.f34166k     // Catch: java.lang.Throwable -> L2e
            com.google.android.libraries.navigation.internal.bs.cg r0 = r0.a()     // Catch: java.lang.Throwable -> L2e
            com.google.android.libraries.navigation.internal.rg.b r8 = r8.c()     // Catch: java.lang.Throwable -> L2e
            com.google.android.libraries.navigation.internal.bs.bd r8 = r8.f34054b     // Catch: java.lang.Throwable -> L2e
            com.google.android.libraries.navigation.internal.bs.cg r8 = r8.y()     // Catch: java.lang.Throwable -> L2e
            boolean r1 = r0.V()     // Catch: java.lang.Throwable -> L2e
            if (r1 == 0) goto L30
            boolean r1 = r8.V()     // Catch: java.lang.Throwable -> L2e
            if (r1 == 0) goto L30
            com.google.android.libraries.geo.mapcore.api.model.j r0 = r0.m()     // Catch: java.lang.Throwable -> L2e
            com.google.android.libraries.geo.mapcore.api.model.j r8 = r8.m()     // Catch: java.lang.Throwable -> L2e
            boolean r8 = r0.equals(r8)     // Catch: java.lang.Throwable -> L2e
            goto L76
        L2e:
            r8 = move-exception
            goto L7e
        L30:
            boolean r1 = r0.W()     // Catch: java.lang.Throwable -> L2e
            if (r1 == 0) goto L64
            boolean r1 = r8.W()     // Catch: java.lang.Throwable -> L2e
            if (r1 == 0) goto L64
            com.google.android.libraries.geo.mapcore.api.model.r r0 = r0.n()     // Catch: java.lang.Throwable -> L2e
            com.google.android.libraries.geo.mapcore.api.model.r r8 = r8.n()     // Catch: java.lang.Throwable -> L2e
            double r1 = r0.f3765a     // Catch: java.lang.Throwable -> L2e
            double r3 = r8.f3765a     // Catch: java.lang.Throwable -> L2e
            double r1 = r1 - r3
            double r1 = java.lang.Math.abs(r1)     // Catch: java.lang.Throwable -> L2e
            r3 = 4502148214488346440(0x3e7ad7f29abcaf48, double:1.0E-7)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 >= 0) goto L78
            double r0 = r0.f3766b     // Catch: java.lang.Throwable -> L2e
            double r5 = r8.f3766b     // Catch: java.lang.Throwable -> L2e
            double r0 = r0 - r5
            double r0 = java.lang.Math.abs(r0)     // Catch: java.lang.Throwable -> L2e
            int r8 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r8 >= 0) goto L78
            goto L7b
        L64:
            java.lang.String r1 = r0.w()     // Catch: java.lang.Throwable -> L2e
            if (r1 == 0) goto L78
            java.lang.String r0 = r0.w()     // Catch: java.lang.Throwable -> L2e
            java.lang.String r8 = r8.w()     // Catch: java.lang.Throwable -> L2e
            boolean r8 = r0.equals(r8)     // Catch: java.lang.Throwable -> L2e
        L76:
            if (r8 != 0) goto L7b
        L78:
            monitor-exit(r7)
            r8 = 1
            return r8
        L7b:
            monitor-exit(r7)
            r8 = 0
            return r8
        L7e:
            monitor-exit(r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.libraries.navigation.internal.rm.j.u(com.google.android.libraries.navigation.internal.sn.h):boolean");
    }

    public final synchronized boolean v() {
        return this.f34162g && this.f34166k.d();
    }

    public final synchronized com.google.android.libraries.navigation.internal.uv.b w(List list, hv hvVar, com.google.android.libraries.navigation.internal.rl.d dVar, long j7, as asVar) {
        int i7 = er.f39868d;
        return x(list, lr.f40142a, hvVar, dVar, j7, asVar);
    }

    public final synchronized com.google.android.libraries.navigation.internal.uv.b x(List list, List list2, hv hvVar, com.google.android.libraries.navigation.internal.rl.d dVar, long j7, as asVar) {
        com.google.android.libraries.navigation.internal.uv.b bVarA;
        try {
            String string = UUID.randomUUID().toString();
            this.D = string;
            this.f34171p = this.f34158c.c();
            ar.b(!list.isEmpty(), "Tried to set an empty destination list.");
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ar.r((cg) it.next(), "Tried to set a null destination.");
            }
            bVarA = com.google.android.libraries.navigation.internal.uv.b.a();
            this.f34168m = dVar;
            d dVar2 = new d(this, asVar, string, dVar, bVarA, list, hvVar, j7);
            e eVar = new e(this, string);
            f fVar = new f(this, string);
            ArrayList arrayList = new ArrayList(list.size());
            arrayList.addAll(list);
            this.f34179x.c(arrayList, list2, hvVar, j7, dVar2, eVar, fVar);
            B(string, bp.f41087d, this.f34158c.c() - this.f34171p, null);
        } catch (Throwable th) {
            throw th;
        }
        return bVarA;
    }

    public final synchronized void y(int i7, int i8, fa faVar) {
        this.f34165j.f34193f.add(new l(i7, i8, faVar));
    }

    public final synchronized void z(fa faVar) {
        try {
            ArrayList arrayList = new ArrayList();
            m mVar = this.f34165j;
            for (l lVar : mVar.f34193f) {
                if (lVar.f34187e.equals(faVar)) {
                    arrayList.add(lVar);
                }
            }
            mVar.f34193f.removeAll(arrayList);
        } catch (Throwable th) {
            throw th;
        }
    }
}

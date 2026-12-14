package com.google.android.libraries.navigation.internal.ow;

import com.google.android.libraries.navigation.internal.ace.hk;
import com.google.android.libraries.navigation.internal.ace.jn;
import java.io.IOException;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes4.dex */
public class di implements com.google.android.libraries.navigation.internal.nu.ag, com.google.android.libraries.navigation.internal.pf.ad {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f30581n = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.ow.di");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final he f30582a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final de f30583b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dh f30584c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dg f30585d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final cx f30586e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.pf.cb f30587f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f30588g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ag f30589h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final cn f30590i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final cw f30591j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public volatile com.google.android.libraries.navigation.internal.ph.d f30592k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.ps.aq f30593l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final gn f30594m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Set f30595o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Map f30596p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final AtomicLong f30597q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final AtomicBoolean f30598r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final ga f30599s;

    public di(he heVar, com.google.android.libraries.navigation.internal.pk.g gVar, ga gaVar, Map map, float f7, ag agVar, gn gnVar, boolean z6, boolean z7) {
        cx cxVar = new cx();
        this.f30586e = cxVar;
        cw cwVar = new cw(this);
        this.f30591j = cwVar;
        this.f30597q = new AtomicLong(0L);
        this.f30592k = com.google.android.libraries.navigation.internal.ph.d.f31893a;
        this.f30593l = com.google.android.libraries.navigation.internal.ps.aq.f32416a;
        this.f30598r = new AtomicBoolean(false);
        this.f30582a = heVar;
        this.f30594m = gnVar;
        de deVar = new de();
        this.f30583b = deVar;
        this.f30584c = new dh();
        this.f30585d = new dg();
        this.f30595o = new HashSet();
        this.f30599s = gaVar;
        this.f30596p = map;
        this.f30588g = f7;
        this.f30589h = agVar;
        cn cnVar = new cn(heVar, gVar, cxVar, z6, z7);
        this.f30590i = cnVar;
        heVar.j(cnVar);
        deVar.f(cwVar.f30544g);
    }

    private final bc s(final com.google.android.libraries.navigation.internal.ace.ed edVar, jn jnVar, gt gtVar, com.google.android.libraries.navigation.internal.of.b bVar) {
        com.google.android.libraries.navigation.internal.ps.c cVarA;
        com.google.android.libraries.navigation.internal.ps.c cVarA2;
        u(bVar);
        if ((edVar.f11868b & 16) != 0) {
            throw new UnsupportedOperationException("Cannot create point label from line label proto");
        }
        if (!w(edVar, this.f30599s, gtVar.f30839d)) {
            com.google.android.libraries.geo.mapcore.api.model.o oVar = (com.google.android.libraries.geo.mapcore.api.model.o) this.f30596p.get(jnVar);
            com.google.android.libraries.navigation.internal.ya.ar.q(oVar);
            try {
                com.google.android.libraries.navigation.internal.ace.d dVar = edVar.f11871e;
                if (dVar == null) {
                    dVar = com.google.android.libraries.navigation.internal.ace.d.f11756a;
                }
                cVarA = com.google.android.libraries.navigation.internal.ps.c.b(dVar, oVar);
                com.google.android.libraries.navigation.internal.ps.ad.b(edVar, cVarA);
            } catch (IOException unused) {
                cVarA = com.google.android.libraries.navigation.internal.ps.c.a(new com.google.android.libraries.geo.mapcore.api.model.z());
            }
            final bc bcVar = new bc(cVarA, this.f30583b, this.f30589h, this.f30584c, edVar, gtVar.f30839d, this, null);
            this.f30599s.a(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ow.cr
                @Override // java.lang.Runnable
                public final void run() {
                    bc bcVar2 = bcVar;
                    bcVar2.u();
                    this.f30529a.f30586e.c(edVar, bcVar2);
                }
            });
            return bcVar;
        }
        com.google.android.libraries.geo.mapcore.api.model.o oVar2 = (com.google.android.libraries.geo.mapcore.api.model.o) this.f30596p.get(jnVar);
        com.google.android.libraries.navigation.internal.ya.ar.q(oVar2);
        try {
            com.google.android.libraries.navigation.internal.ace.d dVar2 = edVar.f11871e;
            if (dVar2 == null) {
                dVar2 = com.google.android.libraries.navigation.internal.ace.d.f11756a;
            }
            cVarA2 = com.google.android.libraries.navigation.internal.ps.c.b(dVar2, oVar2);
            com.google.android.libraries.navigation.internal.ps.ad.b(edVar, cVarA2);
        } catch (IOException unused2) {
            cVarA2 = com.google.android.libraries.navigation.internal.ps.c.a(new com.google.android.libraries.geo.mapcore.api.model.z());
        }
        com.google.android.libraries.navigation.internal.ps.c cVar = cVarA2;
        bc bcVar2 = new bc(cVar, this.f30583b, this.f30589h, this.f30584c, edVar, gtVar.f30839d, this);
        this.f30586e.c(edVar, bcVar2);
        return bcVar2;
    }

    private static com.google.android.libraries.navigation.internal.ox.a t(com.google.android.libraries.navigation.internal.nu.o oVar) {
        com.google.android.libraries.navigation.internal.ya.ar.k(oVar instanceof com.google.android.libraries.navigation.internal.ox.a);
        return (com.google.android.libraries.navigation.internal.ox.a) oVar;
    }

    private final void u(com.google.android.libraries.navigation.internal.of.b bVar) {
        if (this.f30598r.get() && bVar.ordinal() == 0) {
            ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.of.b.f29899c.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).h(com.google.android.libraries.navigation.internal.ye.an.SMALL)).F(792)).p("Unported legacy label creation; crashing app.");
        }
    }

    private static boolean v(com.google.android.libraries.navigation.internal.ace.dt dtVar) {
        com.google.android.libraries.navigation.internal.adh.bh bhVarS = com.google.android.libraries.navigation.internal.adh.bi.s(com.google.android.libraries.navigation.internal.ace.er.f11942d);
        dtVar.h(bhVarS);
        if (dtVar.A.n(bhVarS.f15126d)) {
            return true;
        }
        for (com.google.android.libraries.navigation.internal.ace.dp dpVar : dtVar.f11818c) {
            com.google.android.libraries.navigation.internal.adh.bh bhVarS2 = com.google.android.libraries.navigation.internal.adh.bi.s(com.google.android.libraries.navigation.internal.ace.er.f11943e);
            dpVar.h(bhVarS2);
            if (dpVar.A.n(bhVarS2.f15126d)) {
                return true;
            }
        }
        return false;
    }

    private static boolean w(com.google.android.libraries.navigation.internal.ace.ed edVar, ga gaVar, int i7) {
        if (edVar == null) {
            return false;
        }
        if (gaVar.b()) {
            return true;
        }
        com.google.android.libraries.navigation.internal.nu.an anVar = he.f30858b;
        if (i7 == 2) {
            return false;
        }
        com.google.android.libraries.navigation.internal.adh.bh bhVarS = com.google.android.libraries.navigation.internal.adh.bi.s(com.google.android.libraries.navigation.internal.ace.er.f11941c);
        edVar.h(bhVarS);
        if (edVar.A.n(bhVarS.f15126d)) {
            return false;
        }
        if ((edVar.f11868b & 1) != 0) {
            com.google.android.libraries.navigation.internal.ace.dt dtVar = edVar.f11869c;
            if (dtVar == null) {
                dtVar = com.google.android.libraries.navigation.internal.ace.dt.f11815a;
            }
            if (v(dtVar)) {
                return false;
            }
        }
        if ((2 & edVar.f11868b) != 0) {
            com.google.android.libraries.navigation.internal.ace.dt dtVar2 = edVar.f11870d;
            if (dtVar2 == null) {
                dtVar2 = com.google.android.libraries.navigation.internal.ace.dt.f11815a;
            }
            if (v(dtVar2)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.nu.ag
    public final /* bridge */ /* synthetic */ com.google.android.libraries.navigation.internal.nu.n a(com.google.android.libraries.navigation.internal.ace.ed edVar, jn jnVar, com.google.android.libraries.navigation.internal.nu.as asVar) {
        return m(edVar, jnVar, asVar, com.google.android.libraries.navigation.internal.of.b.FROM_MODERN);
    }

    @Override // com.google.android.libraries.navigation.internal.nu.ag
    public final com.google.android.libraries.navigation.internal.nu.af c(long j7, double d7, double d8) {
        ci ciVar = new ci(j7);
        com.google.android.libraries.navigation.internal.ace.hj hjVar = (com.google.android.libraries.navigation.internal.ace.hj) hk.f12232a.q();
        if (!hjVar.f15117b.G()) {
            hjVar.x();
        }
        hk hkVar = (hk) hjVar.f15117b;
        hkVar.f12234b |= 1;
        hkVar.f12235c = j7;
        hk hkVar2 = (hk) hjVar.v();
        com.google.android.libraries.geo.mapcore.api.model.z zVarA = com.google.android.libraries.geo.mapcore.api.model.z.A(d7, d8);
        com.google.android.libraries.navigation.internal.ace.hc hcVar = cn.f30515b;
        com.google.android.libraries.navigation.internal.adh.bb bbVar = (com.google.android.libraries.navigation.internal.adh.bb) hcVar.H(5);
        bbVar.z(hcVar);
        com.google.android.libraries.navigation.internal.ace.hb hbVar = (com.google.android.libraries.navigation.internal.ace.hb) bbVar;
        if (!hbVar.f15117b.G()) {
            hbVar.x();
        }
        cn cnVar = this.f30590i;
        com.google.android.libraries.navigation.internal.ace.hc hcVar2 = (com.google.android.libraries.navigation.internal.ace.hc) hbVar.f15117b;
        com.google.android.libraries.navigation.internal.ace.hc hcVar3 = com.google.android.libraries.navigation.internal.ace.hc.f12202a;
        hkVar2.getClass();
        hcVar2.f12205c = hkVar2;
        hcVar2.f12204b |= 1;
        return new ck(cnVar, ciVar, new cm(cnVar, zVarA, null), (com.google.android.libraries.navigation.internal.ace.hc) hbVar.v());
    }

    @Override // com.google.android.libraries.navigation.internal.nu.ag
    public final com.google.android.libraries.navigation.internal.nu.af d(com.google.android.libraries.geo.mapcore.api.model.z zVar) {
        cj cjVar = new cj(zVar);
        cn cnVar = this.f30590i;
        return new ck(cnVar, cjVar, new cm(cnVar, zVar, null), null);
    }

    @Override // com.google.android.libraries.navigation.internal.nu.ag
    public final void e(com.google.android.libraries.navigation.internal.ya.as asVar) {
        boolean zB;
        de deVar = this.f30583b;
        synchronized (deVar) {
            zB = deVar.f30559b.b(asVar);
        }
        if (zB) {
            deVar.g();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.nu.ag
    public final void f(com.google.android.libraries.navigation.internal.nu.o oVar) {
        com.google.android.libraries.navigation.internal.ox.a aVarT = t(oVar);
        h(aVarT);
        aVarT.h();
        this.f30586e.d((com.google.android.libraries.navigation.internal.ace.ed) oVar.r());
        if (aVarT instanceof bc) {
            this.f30585d.a((bc) aVarT);
        }
        if (aVarT instanceof ab) {
            de deVar = this.f30583b;
            ab abVar = (ab) aVarT;
            synchronized (deVar) {
                deVar.f30561d.remove(abVar.f30301c);
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.nu.ag
    public final void g() {
        this.f30583b.g();
    }

    @Override // com.google.android.libraries.navigation.internal.nu.ag
    public final void h(com.google.android.libraries.navigation.internal.nu.o oVar) {
        boolean zRemove;
        com.google.android.libraries.navigation.internal.ox.a aVarT = t(oVar);
        synchronized (this) {
            zRemove = this.f30595o.remove(aVarT);
        }
        if (zRemove) {
            aVarT.aq();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.nu.ag
    public final void i(com.google.android.libraries.navigation.internal.ya.as asVar) {
        boolean zC;
        de deVar = this.f30583b;
        synchronized (deVar) {
            zC = deVar.f30559b.c(asVar);
        }
        if (zC) {
            deVar.g();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.nu.ag
    public final void j(com.google.android.libraries.navigation.internal.nu.af afVar) {
        de deVar = this.f30583b;
        synchronized (deVar) {
            try {
                if (afVar != deVar.f30563f) {
                    deVar.f30563f = afVar;
                    com.google.android.libraries.navigation.internal.pf.bk bkVar = deVar.f30562e;
                    if (bkVar != null) {
                        bkVar.i(afVar);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.nu.ag
    public final void k(com.google.android.libraries.navigation.internal.nu.o oVar) {
        boolean zAdd;
        com.google.android.libraries.navigation.internal.ox.a aVarT = t(oVar);
        synchronized (this) {
            zAdd = this.f30595o.add(aVarT);
        }
        if (zAdd) {
            aVarT.j();
        }
    }

    public final ab l(com.google.android.libraries.navigation.internal.ace.ed edVar, jn jnVar) {
        return m(edVar, jnVar, this.f30582a.f30863f, com.google.android.libraries.navigation.internal.of.b.FROM_LEGACY);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0039  */
    public final ab m(com.google.android.libraries.navigation.internal.ace.ed edVar, jn jnVar, com.google.android.libraries.navigation.internal.nu.as asVar, com.google.android.libraries.navigation.internal.of.b bVar) {
        com.google.android.libraries.geo.mapcore.api.model.z zVarG;
        u(bVar);
        if (asVar == null) {
            asVar = this.f30582a.f30863f;
        }
        com.google.android.libraries.geo.mapcore.api.model.o oVar = (com.google.android.libraries.geo.mapcore.api.model.o) this.f30596p.get(jnVar);
        com.google.android.libraries.navigation.internal.ace.b bVarB = null;
        if (oVar == null) {
            zVarG = null;
        } else {
            com.google.android.libraries.navigation.internal.ace.d dVar = edVar.f11871e;
            com.google.android.libraries.navigation.internal.ace.f fVar = (dVar == null ? com.google.android.libraries.navigation.internal.ace.d.f11756a : dVar).f11759c;
            if (fVar == null) {
                fVar = com.google.android.libraries.navigation.internal.ace.f.f11996a;
            }
            if ((fVar.f11998b & 1) != 0) {
                if (dVar == null) {
                    try {
                        dVar = com.google.android.libraries.navigation.internal.ace.d.f11756a;
                    } catch (IOException unused) {
                        zVarG = null;
                    }
                }
                com.google.android.libraries.navigation.internal.ace.f fVar2 = dVar.f11759c;
                if (fVar2 == null) {
                    fVar2 = com.google.android.libraries.navigation.internal.ace.f.f11996a;
                }
                zVarG = oVar.g(fVar2.f11999c);
            } else {
                zVarG = null;
            }
        }
        de deVar = this.f30583b;
        ag agVar = this.f30589h;
        gt gtVar = (gt) asVar;
        com.google.android.libraries.navigation.internal.pf.eo eoVarAr = com.google.android.libraries.navigation.internal.pf.eo.ar(edVar, null, gtVar.f30839d, zVarG == null ? com.google.android.libraries.navigation.internal.pf.ch.f() : com.google.android.libraries.navigation.internal.pf.ch.d(zVarG));
        com.google.android.libraries.navigation.internal.ny.a aVar = new com.google.android.libraries.navigation.internal.ny.a(this.f30597q.incrementAndGet());
        if ((edVar.f11868b & 8) != 0) {
            com.google.android.libraries.navigation.internal.ace.d dVar2 = edVar.f11871e;
            if (dVar2 == null) {
                dVar2 = com.google.android.libraries.navigation.internal.ace.d.f11756a;
            }
            bVarB = com.google.android.libraries.navigation.internal.ace.b.b(dVar2.f11760d);
            if (bVarB == null) {
                bVarB = com.google.android.libraries.navigation.internal.ace.b.CENTER;
            }
        }
        final ab abVar = new ab(deVar, agVar, eoVarAr, aVar, bVarB, this);
        final Runnable runnable = new Runnable() { // from class: com.google.android.libraries.navigation.internal.ow.cs
            @Override // java.lang.Runnable
            public final void run() {
                di diVar = this.f30532a;
                com.google.android.libraries.navigation.internal.pf.cb cbVar = diVar.f30587f;
                com.google.android.libraries.navigation.internal.ya.ar.q(cbVar);
                abVar.A(cbVar, diVar.f30588g, diVar.f30592k, diVar.f30593l);
            }
        };
        if (w(edVar, this.f30599s, gtVar.f30839d)) {
            this.f30591j.a(runnable);
        } else {
            this.f30599s.a(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ow.ct
                @Override // java.lang.Runnable
                public final void run() {
                    this.f30534a.r(runnable);
                }
            });
        }
        cw cwVar = this.f30591j;
        synchronized (cwVar.f30538a) {
            cwVar.f30541d.add(abVar);
        }
        de deVar2 = this.f30583b;
        synchronized (deVar2) {
            deVar2.f30561d.add(abVar.f30301c);
        }
        return abVar;
    }

    public final ah n(com.google.android.libraries.navigation.internal.ace.ed edVar, jn jnVar) {
        return o(edVar, jnVar, null, com.google.android.libraries.navigation.internal.of.b.FROM_LEGACY);
    }

    public final ah o(com.google.android.libraries.navigation.internal.ace.ed edVar, jn jnVar, com.google.android.libraries.navigation.internal.nu.as asVar, com.google.android.libraries.navigation.internal.of.b bVar) {
        com.google.android.libraries.geo.mapcore.api.model.ak akVarH;
        com.google.android.libraries.geo.mapcore.api.model.ak akVarH2;
        if (asVar == null) {
            asVar = this.f30582a.f30863f;
        }
        if (jnVar == jn.WORLD_ENCODING_UNKNOWN) {
            throw new IllegalArgumentException("Attempting to create a client-inject label with an unknown vertex encoding");
        }
        if ((edVar.f11868b & 8) != 0) {
            return s(edVar, jnVar, (gt) asVar, bVar);
        }
        u(bVar);
        if ((edVar.f11868b & 8) != 0) {
            throw new UnsupportedOperationException("Cannot create line label from point label proto");
        }
        gt gtVar = (gt) asVar;
        if (w(edVar, this.f30599s, gtVar.f30839d)) {
            com.google.android.libraries.geo.mapcore.api.model.o oVar = (com.google.android.libraries.geo.mapcore.api.model.o) this.f30596p.get(jnVar);
            com.google.android.libraries.navigation.internal.ya.ar.q(oVar);
            try {
                com.google.android.libraries.navigation.internal.ace.gm gmVar = edVar.f11872f;
                com.google.android.libraries.navigation.internal.adh.x xVar = (gmVar == null ? com.google.android.libraries.navigation.internal.ace.gm.f12156a : gmVar).f12158b;
                if (gmVar == null) {
                    gmVar = com.google.android.libraries.navigation.internal.ace.gm.f12156a;
                }
                akVarH2 = oVar.h(xVar, gmVar.f12159c);
            } catch (IOException unused) {
                akVarH2 = com.google.android.libraries.geo.mapcore.api.model.ak.f3635a;
            }
            return new ap(akVarH2, this.f30583b, this.f30589h, edVar, gtVar.f30839d, this);
        }
        com.google.android.libraries.geo.mapcore.api.model.o oVar2 = (com.google.android.libraries.geo.mapcore.api.model.o) this.f30596p.get(jnVar);
        com.google.android.libraries.navigation.internal.ya.ar.q(oVar2);
        try {
            com.google.android.libraries.navigation.internal.ace.gm gmVar2 = edVar.f11872f;
            com.google.android.libraries.navigation.internal.adh.x xVar2 = (gmVar2 == null ? com.google.android.libraries.navigation.internal.ace.gm.f12156a : gmVar2).f12158b;
            if (gmVar2 == null) {
                gmVar2 = com.google.android.libraries.navigation.internal.ace.gm.f12156a;
            }
            akVarH = oVar2.h(xVar2, gmVar2.f12159c);
        } catch (IOException unused2) {
            akVarH = com.google.android.libraries.geo.mapcore.api.model.ak.f3635a;
        }
        final ap apVar = new ap(akVarH, this.f30583b, this.f30589h, edVar, gtVar.f30839d, this, null);
        this.f30599s.a(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ow.cu
            @Override // java.lang.Runnable
            public final void run() {
                apVar.u();
            }
        });
        return apVar;
    }

    @Override // com.google.android.libraries.navigation.internal.nu.ag
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public final bc b(com.google.android.libraries.navigation.internal.ace.ed edVar, jn jnVar) {
        return s(edVar, jnVar, this.f30582a.f30863f, com.google.android.libraries.navigation.internal.of.b.FROM_LEGACY);
    }

    public final bc q(com.google.android.libraries.navigation.internal.ace.ed edVar) {
        return this.f30586e.a(edVar);
    }

    final /* synthetic */ void r(Runnable runnable) {
        this.f30591j.a(runnable);
    }
}

package com.google.android.libraries.navigation.internal.qd;

import android.content.res.Resources;
import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.aef.Cdo;
import com.google.android.libraries.navigation.internal.aeg.dd;
import com.google.android.libraries.navigation.internal.yc.em;
import com.google.android.libraries.navigation.internal.yc.er;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public final class ce implements com.google.android.libraries.navigation.internal.qe.j {
    private final com.google.android.libraries.navigation.internal.aef.ce A;
    private final HashSet B;
    private final bt C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f33490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.geo.mapcore.api.model.ax f33491b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.qe.a f33492c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.gb.f f33493d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aff.a f33494e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.mb.b f33495f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ze.bl f33496g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ze.bl f33497h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ya.br f33498i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.gk.q f33499j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final List f33500k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Map f33501l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final AtomicInteger f33502m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Map f33503n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final com.google.android.libraries.geo.mapcore.api.model.ba f33504o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.py.ah f33505p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Resources f33506q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f33507r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f33508s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f33509t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.kc.b f33510u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Runnable f33511v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ou.c f33512w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ya.br f33513x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.abd.m f33514y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.abd.k f33515z;

    public ce(Resources resources, com.google.android.libraries.geo.mapcore.api.model.ba baVar, com.google.android.libraries.navigation.internal.qe.a aVar, Map map, com.google.android.libraries.navigation.internal.aei.a aVar2, com.google.android.libraries.navigation.internal.gb.f fVar, com.google.android.libraries.navigation.internal.kc.b bVar, com.google.android.libraries.navigation.internal.aff.a aVar3, Runnable runnable, com.google.android.libraries.navigation.internal.ou.c cVar, com.google.android.libraries.navigation.internal.mb.b bVar2, com.google.android.libraries.navigation.internal.ze.bl blVar, com.google.android.libraries.navigation.internal.ze.bl blVar2, com.google.android.libraries.navigation.internal.ya.br brVar, com.google.android.libraries.navigation.internal.ya.br brVar2, com.google.android.libraries.navigation.internal.aei.a aVar4, com.google.android.libraries.navigation.internal.aei.a aVar5, bt btVar, com.google.android.libraries.navigation.internal.abd.m mVar, com.google.android.libraries.navigation.internal.abd.k kVar, com.google.android.libraries.navigation.internal.aef.ce ceVar, com.google.android.libraries.navigation.internal.gk.q qVar) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(com.google.android.libraries.navigation.internal.acg.an.values().length);
        ConcurrentHashMap concurrentHashMap2 = new ConcurrentHashMap(com.google.android.libraries.navigation.internal.acg.an.values().length);
        this.f33502m = new AtomicInteger(0);
        this.f33505p = new com.google.android.libraries.navigation.internal.py.ah();
        this.f33500k = new ArrayList();
        this.B = new HashSet();
        this.f33506q = resources;
        this.f33504o = baVar;
        this.f33491b = new com.google.android.libraries.geo.mapcore.api.model.ax(baVar);
        this.f33492c = aVar;
        this.f33507r = aVar2;
        this.f33493d = fVar;
        this.f33510u = bVar;
        this.f33494e = aVar3;
        this.f33511v = runnable;
        this.f33512w = cVar;
        this.f33495f = bVar2;
        this.f33496g = blVar;
        this.f33497h = blVar2;
        this.f33508s = aVar4;
        this.f33509t = aVar5;
        this.C = btVar;
        this.f33514y = mVar;
        this.f33515z = kVar;
        this.A = ceVar;
        this.f33513x = brVar;
        this.f33498i = brVar2;
        this.f33490a = concurrentHashMap;
        this.f33501l = concurrentHashMap2;
        this.f33499j = qVar;
        this.f33503n = map;
    }

    public static int a(com.google.android.libraries.navigation.internal.ya.br brVar, com.google.android.libraries.navigation.internal.acg.an anVar, boolean z6, com.google.android.libraries.navigation.internal.gk.q qVar) {
        Cdo cdo = qVar.f25036a;
        if (cdo.aD) {
            return cdo.aC;
        }
        if (z6 && anVar == com.google.android.libraries.navigation.internal.acg.an.GMM_VECTOR_BASE) {
            return 0;
        }
        return com.google.android.libraries.navigation.internal.za.i.a((((Integer) brVar.a()).intValue() >> 3) * 16, 32, 128);
    }

    private final com.google.android.libraries.navigation.internal.py.v h(com.google.android.libraries.navigation.internal.acg.an anVar, com.google.android.libraries.navigation.internal.ps.ca caVar, er erVar) {
        com.google.android.libraries.navigation.internal.acg.al alVarG = this.f33504o.g(anVar);
        com.google.android.libraries.navigation.internal.pw.a aVar = (alVarG.f12595b & 4) != 0 ? new com.google.android.libraries.navigation.internal.pw.a(alVarG.f12598e) : null;
        if (aVar == null) {
            aVar = new com.google.android.libraries.navigation.internal.pw.a(8);
        }
        return new com.google.android.libraries.navigation.internal.py.v((com.google.android.libraries.navigation.internal.hi.d) this.f33508s.a(), this.f33496g, (com.google.android.libraries.navigation.internal.gs.f) this.f33507r.a(), new com.google.android.libraries.navigation.internal.py.n(aVar, new com.google.android.libraries.navigation.internal.py.y(this.f33494e, caVar), erVar, this.f33509t), com.google.android.libraries.navigation.internal.go.k.f25088a, this.f33510u, this.f33494e);
    }

    private static com.google.android.libraries.navigation.internal.qe.g i(com.google.android.libraries.geo.mapcore.api.model.aw awVar, com.google.android.libraries.navigation.internal.gb.f fVar, com.google.android.libraries.navigation.internal.ya.br brVar, boolean z6, com.google.android.libraries.navigation.internal.gk.q qVar) {
        return new com.google.android.libraries.navigation.internal.qf.b(fVar, awVar, a(brVar, awVar.f3671c, z6, qVar));
    }

    public final com.google.android.libraries.navigation.internal.qe.k b(com.google.android.libraries.geo.mapcore.api.model.aw awVar, com.google.android.libraries.navigation.internal.ps.ca caVar) {
        return c(awVar, caVar, true);
    }

    /* JADX WARN: Code duplicated, block: B:74:0x0208 A[Catch: all -> 0x00ac, FALL_THROUGH, TryCatch #1 {all -> 0x00ac, blocks: (B:21:0x0048, B:115:0x03b4, B:120:0x03c0, B:121:0x03da, B:24:0x004f, B:26:0x0058, B:28:0x008f, B:32:0x00b0, B:34:0x011f, B:36:0x0127, B:39:0x0131, B:41:0x0139, B:43:0x016e, B:46:0x0179, B:48:0x0197, B:64:0x01d9, B:65:0x01dc, B:66:0x01df, B:67:0x01e2, B:89:0x0262, B:90:0x0265, B:92:0x028c, B:93:0x0292, B:69:0x01e7, B:70:0x01ee, B:71:0x01f5, B:72:0x01fc, B:73:0x0202, B:74:0x0208, B:75:0x020e, B:76:0x0218, B:77:0x021e, B:78:0x0224, B:79:0x022a, B:80:0x0230, B:81:0x0236, B:82:0x023e, B:83:0x0246, B:84:0x024c, B:85:0x0252, B:86:0x0258, B:87:0x025e, B:94:0x02bb, B:96:0x02f3, B:99:0x02fe, B:101:0x031c, B:103:0x0331, B:105:0x0336, B:107:0x033e, B:109:0x0348, B:111:0x035f, B:112:0x0367, B:122:0x03db, B:104:0x0334, B:123:0x03dc, B:124:0x03e3), top: B:136:0x0048, outer: #2 }] */
    public final com.google.android.libraries.navigation.internal.qe.k c(com.google.android.libraries.geo.mapcore.api.model.aw awVar, com.google.android.libraries.navigation.internal.ps.ca caVar, boolean z6) {
        boolean z7;
        com.google.android.libraries.geo.mapcore.internal.store.diskcache.a aVar;
        aa aaVar;
        com.google.android.libraries.geo.mapcore.internal.store.diskcache.a aVar2;
        com.google.android.libraries.navigation.internal.qe.k kVar = (com.google.android.libraries.navigation.internal.qe.k) this.f33490a.get(awVar);
        if (kVar != null) {
            if (z6 && !caVar.equals(kVar.D())) {
                z7 = true;
            }
            return kVar;
        }
        z7 = z6;
        synchronized (e(awVar)) {
            try {
                com.google.android.libraries.navigation.internal.qe.k kVar2 = (com.google.android.libraries.navigation.internal.qe.k) this.f33490a.get(awVar);
                if (kVar2 == null || (z7 && !caVar.equals(kVar2.D()))) {
                    com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("TileStoreFactory.createTileStore");
                    try {
                        com.google.android.libraries.navigation.internal.acg.an anVar = awVar.f3671c;
                        Object jVar = null;
                        kVar2 = null;
                        com.google.android.libraries.geo.mapcore.internal.store.diskcache.a aVar3 = null;
                        kVar2 = null;
                        if (anVar != null) {
                            com.google.android.libraries.navigation.internal.acg.an anVar2 = com.google.android.libraries.navigation.internal.acg.an.GMM_VECTOR_BASE;
                            if (anVar.equals(anVar2)) {
                                com.google.android.libraries.navigation.internal.qe.g gVarI = i(this.f33491b.a(anVar2), this.f33493d, this.f33498i, ((com.google.android.libraries.navigation.internal.nv.h) ((com.google.android.libraries.navigation.internal.nv.p) this.f33494e.a()).e()).f29640b, this.f33499j);
                                ch chVar = new ch(this.f33510u, this, false);
                                com.google.android.libraries.navigation.internal.aei.a aVar4 = (com.google.android.libraries.navigation.internal.aei.a) this.f33503n.get(anVar2);
                                com.google.android.libraries.navigation.internal.qe.d dVarC = this.f33492c.c(awVar, caVar, chVar);
                                if (aVar4 != null) {
                                    String str = ((com.google.android.libraries.navigation.internal.ps.b) caVar).f32487b;
                                    aVar3 = new com.google.android.libraries.geo.mapcore.internal.store.diskcache.a(awVar, this.f33510u, (com.google.android.libraries.navigation.internal.fh.b) aVar4.a());
                                    ((com.google.android.libraries.navigation.internal.fh.b) aVar4.a()).c();
                                }
                                cd cdVar = new cd(anVar2, gVarI, dVarC, aVar3, this.f33497h);
                                em emVar = new em();
                                emVar.h(new com.google.android.libraries.navigation.internal.py.h(this.f33513x));
                                emVar.h(new com.google.android.libraries.navigation.internal.py.g(caVar));
                                aaVar = new aa(awVar, caVar, cdVar, new ci(this.f33510u, this.f33494e, this, false), chVar, h(anVar2, caVar, emVar.g()), this.f33504o, this.f33510u, this.f33494e, this.f33511v, this.f33495f, this.f33496g, this.f33497h, this.f33502m.get(), this.C, new cg(this.f33495f, anVar2));
                            } else {
                                if (anVar.equals(com.google.android.libraries.navigation.internal.acg.an.GMM_API_TILE_OVERLAY)) {
                                    throw new IllegalStateException("Unable to create TileStore for API_TILE_OVERLAY without a TileProvider.");
                                }
                                if (!anVar.equals(com.google.android.libraries.navigation.internal.acg.an.GMM_ROAD_GRAPH)) {
                                    if (this.f33504o.r(anVar)) {
                                        com.google.android.libraries.navigation.internal.acg.an anVar3 = awVar.f3671c;
                                        com.google.android.libraries.navigation.internal.qe.g gVarI2 = i(awVar, this.f33493d, this.f33498i, ((com.google.android.libraries.navigation.internal.nv.h) ((com.google.android.libraries.navigation.internal.nv.p) this.f33494e.a()).e()).f29640b, this.f33499j);
                                        ch chVar2 = new ch(this.f33510u, this, false);
                                        com.google.android.libraries.navigation.internal.aei.a aVar5 = (com.google.android.libraries.navigation.internal.aei.a) this.f33503n.get(anVar3);
                                        com.google.android.libraries.navigation.internal.qe.d dVarC2 = this.f33504o.n(anVar3) ? this.f33492c.c(awVar, caVar, chVar2) : null;
                                        if (aVar5 != null) {
                                            String str2 = ((com.google.android.libraries.navigation.internal.ps.b) caVar).f32487b;
                                            com.google.android.libraries.geo.mapcore.internal.store.diskcache.a aVar6 = new com.google.android.libraries.geo.mapcore.internal.store.diskcache.a(awVar, this.f33510u, (com.google.android.libraries.navigation.internal.fh.b) aVar5.a());
                                            ((com.google.android.libraries.navigation.internal.fh.b) aVar5.a()).c();
                                            aVar2 = aVar6;
                                        } else {
                                            aVar2 = null;
                                        }
                                        cd cdVar2 = new cd(anVar3, gVarI2, dVarC2, aVar2, this.f33497h);
                                        em emVar2 = new em();
                                        emVar2.h(new com.google.android.libraries.navigation.internal.py.h(this.f33513x));
                                        emVar2.h(new com.google.android.libraries.navigation.internal.py.g(caVar));
                                        int iOrdinal = anVar3.ordinal();
                                        if (iOrdinal == 2) {
                                            jVar = this.f33505p;
                                        } else if (iOrdinal == 6) {
                                            jVar = new com.google.android.libraries.navigation.internal.py.j(caVar);
                                        } else if (iOrdinal == 22) {
                                            jVar = new com.google.android.libraries.navigation.internal.py.af(caVar);
                                        } else if (iOrdinal == 38) {
                                            jVar = new com.google.android.libraries.navigation.internal.py.a();
                                        } else if (iOrdinal == 28) {
                                            jVar = new com.google.android.libraries.navigation.internal.py.aj(caVar);
                                        } else if (iOrdinal == 29) {
                                            jVar = new com.google.android.libraries.navigation.internal.py.e(caVar, "lore-rec");
                                        } else if (iOrdinal == 54) {
                                            jVar = new com.google.android.libraries.navigation.internal.py.e(caVar, "maps-wayfinding");
                                        } else if (iOrdinal != 55) {
                                            switch (iOrdinal) {
                                                case 9:
                                                    jVar = new com.google.android.libraries.navigation.internal.py.ai();
                                                    break;
                                                case 10:
                                                    jVar = new com.google.android.libraries.navigation.internal.py.k();
                                                    break;
                                                case 11:
                                                    jVar = new com.google.android.libraries.navigation.internal.py.m(caVar);
                                                    break;
                                                default:
                                                    switch (iOrdinal) {
                                                        case 24:
                                                            jVar = new com.google.android.libraries.navigation.internal.py.l(caVar);
                                                            break;
                                                        case 25:
                                                            jVar = new com.google.android.libraries.navigation.internal.py.ag(this.f33514y, this.A);
                                                            break;
                                                        default:
                                                            switch (iOrdinal) {
                                                                default:
                                                                    switch (iOrdinal) {
                                                                        case 42:
                                                                            jVar = new com.google.android.libraries.navigation.internal.py.f();
                                                                            break;
                                                                        case 43:
                                                                            jVar = new com.google.android.libraries.navigation.internal.py.ak();
                                                                            break;
                                                                        case 44:
                                                                            jVar = new com.google.android.libraries.navigation.internal.py.b();
                                                                            break;
                                                                        case 45:
                                                                            jVar = new com.google.android.libraries.navigation.internal.py.d(caVar);
                                                                            break;
                                                                        case 46:
                                                                            jVar = new com.google.android.libraries.navigation.internal.py.ac(caVar);
                                                                            break;
                                                                    }
                                                                case 31:
                                                                case 32:
                                                                case 33:
                                                                case 34:
                                                                    jVar = new com.google.android.libraries.navigation.internal.py.ae(caVar);
                                                                    break;
                                                            }
                                                        case 26:
                                                            jVar = new com.google.android.libraries.navigation.internal.py.ae(caVar);
                                                            break;
                                                    }
                                                    break;
                                            }
                                        } else {
                                            jVar = new com.google.android.libraries.navigation.internal.py.i(caVar);
                                        }
                                        if (jVar != null) {
                                            emVar2.h(jVar);
                                        }
                                        com.google.android.libraries.navigation.internal.py.v vVarH = h(anVar3, caVar, emVar2.g());
                                        ci ciVar = new ci(this.f33510u, this.f33494e, this, false);
                                        com.google.android.libraries.geo.mapcore.api.model.ba baVar = this.f33504o;
                                        aaVar = new aa(awVar, caVar, cdVar2, ciVar, chVar2, vVarH, baVar, this.f33510u, this.f33494e, this.f33511v, this.f33495f, this.f33496g, this.f33497h, baVar.t(anVar3) ? this.f33502m.get() : 0, this.C, new cg(this.f33495f, anVar3));
                                    } else {
                                        com.google.android.libraries.navigation.internal.acg.an anVar4 = awVar.f3671c;
                                        com.google.android.libraries.navigation.internal.qe.g gVarI3 = i(awVar, this.f33493d, this.f33498i, ((com.google.android.libraries.navigation.internal.nv.h) ((com.google.android.libraries.navigation.internal.nv.p) this.f33494e.a()).e()).f29640b, this.f33499j);
                                        bo boVar = new bo(new ab());
                                        com.google.android.libraries.navigation.internal.aei.a aVar7 = (com.google.android.libraries.navigation.internal.aei.a) this.f33503n.get(anVar4);
                                        com.google.android.libraries.navigation.internal.qe.d dVarC3 = this.f33504o.n(anVar4) ? this.f33492c.c(awVar, caVar, boVar) : null;
                                        if (aVar7 != null) {
                                            String str3 = ((com.google.android.libraries.navigation.internal.ps.b) caVar).f32487b;
                                            com.google.android.libraries.geo.mapcore.internal.store.diskcache.a aVar8 = new com.google.android.libraries.geo.mapcore.internal.store.diskcache.a(awVar, this.f33510u, (com.google.android.libraries.navigation.internal.fh.b) aVar7.a());
                                            ((com.google.android.libraries.navigation.internal.fh.b) aVar7.a()).c();
                                            aVar = aVar8;
                                        } else {
                                            aVar = null;
                                        }
                                        cd cdVar3 = new cd(anVar4, gVarI3, dVarC3, aVar, this.f33497h);
                                        int i7 = this.f33506q.getDisplayMetrics().densityDpi > 160 ? dd.f18022d : dd.f18020b;
                                        if (this.f33504o.s(anVar4)) {
                                            float f7 = this.f33506q.getDisplayMetrics().density;
                                        }
                                        if (i7 == 0) {
                                            throw null;
                                        }
                                        em emVar3 = new em();
                                        emVar3.h(new com.google.android.libraries.navigation.internal.py.h(this.f33513x));
                                        if (!anVar4.equals(com.google.android.libraries.navigation.internal.acg.an.GMM_SATELLITE)) {
                                            emVar3.h(new com.google.android.libraries.navigation.internal.py.g(caVar));
                                        }
                                        aaVar = new aa(awVar, caVar, cdVar3, new bp(new br()), boVar, h(anVar4, caVar, emVar3.g()), this.f33504o, this.f33510u, this.f33494e, this.f33511v, this.f33495f, this.f33496g, this.f33497h, 0, this.C, new cg(this.f33495f, anVar4));
                                    }
                                }
                            }
                            kVar2 = aaVar;
                        }
                        if (kVar2 == null) {
                            throw new IllegalStateException("Unable to create TileStore for tile layer id: " + String.valueOf(awVar));
                        }
                        f(awVar, kVar2);
                        if (dVarB != null) {
                            Trace.endSection();
                        }
                    } catch (Throwable th) {
                        if (dVarB == null) {
                            throw th;
                        }
                        try {
                            Trace.endSection();
                            throw th;
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                            throw th;
                        }
                    }
                }
                kVar = kVar2;
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return kVar;
    }

    @Override // com.google.android.libraries.navigation.internal.qe.j
    public final Iterable d() {
        return this.B;
    }

    public final synchronized Object e(com.google.android.libraries.geo.mapcore.api.model.aw awVar) {
        Object obj = this.f33501l.get(awVar);
        if (obj != null) {
            return obj;
        }
        Object obj2 = new Object();
        this.f33501l.put(awVar, obj2);
        return obj2;
    }

    public final void f(com.google.android.libraries.geo.mapcore.api.model.aw awVar, com.google.android.libraries.navigation.internal.qe.k kVar) {
        this.f33493d.c(kVar, com.google.android.libraries.navigation.internal.wo.b.e(awVar.f3671c));
        this.f33490a.put(awVar, kVar);
    }

    public final synchronized void g(int i7) {
        try {
            this.f33502m.set(i7);
            for (com.google.android.libraries.geo.mapcore.api.model.aw awVar : this.f33501l.keySet()) {
                com.google.android.libraries.navigation.internal.acg.an anVar = awVar.f3671c;
                if (anVar == null || this.f33504o.t(anVar)) {
                    synchronized (e(awVar)) {
                        try {
                            com.google.android.libraries.navigation.internal.qe.k kVar = (com.google.android.libraries.navigation.internal.qe.k) this.f33490a.get(awVar);
                            if (kVar instanceof aa) {
                                ((aa) kVar).f33251i = i7;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}

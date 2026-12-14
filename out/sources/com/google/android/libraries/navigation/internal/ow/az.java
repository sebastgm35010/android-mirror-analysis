package com.google.android.libraries.navigation.internal.ow;

import androidx.tracing.Trace;
import com.google.android.libraries.geo.mapcore.internal.vector.gl.GeometryUtil;
import com.google.android.libraries.navigation.internal.yc.lr;
import com.google.android.libraries.navigation.internal.yc.nk;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class az extends b implements com.google.android.libraries.navigation.internal.ox.c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int f30359c;
    private final Set A;
    private final com.google.android.libraries.navigation.internal.ace.fg B;
    private final Set C;
    private final com.google.android.libraries.navigation.internal.pz.u D;
    private final com.google.android.libraries.navigation.internal.nu.ai E;
    private final com.google.android.libraries.navigation.internal.nu.g F;
    private final Runnable G;
    private final Runnable H;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.pz.j f30360d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.pz.p f30361e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.libraries.geo.mapcore.internal.vector.gl.p f30362f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f30363g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.google.android.libraries.geo.mapcore.renderer.ax f30364h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f30365i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.oj.t f30366j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f30367k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f30368l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f30369m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f30370n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final com.google.android.libraries.geo.mapcore.renderer.ag f30371o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final ax f30372p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f30373q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f30374r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f30375s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f30376t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f30377u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f30378v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final com.google.android.libraries.navigation.internal.yc.er f30379w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Runnable f30380x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final gn f30381y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.ox.h f30382z;

    /* JADX WARN: Code duplicated, block: B:44:0x0172  */
    public az(com.google.android.libraries.navigation.internal.nu.ai aiVar, com.google.android.libraries.geo.mapcore.internal.vector.gl.p pVar, com.google.android.libraries.geo.mapcore.renderer.ax axVar, gn gnVar, com.google.android.libraries.navigation.internal.oq.s sVar, com.google.android.libraries.navigation.internal.oj.t tVar, float f7, com.google.android.libraries.navigation.internal.ace.fg fgVar, com.google.android.libraries.navigation.internal.nu.g gVar, com.google.android.libraries.navigation.internal.ox.h hVar, com.google.android.libraries.geo.mapcore.api.model.o oVar) {
        com.google.android.libraries.navigation.internal.yc.er erVarG;
        int i7;
        long j7;
        com.google.android.libraries.navigation.internal.nu.an anVarC;
        super(gnVar);
        this.A = new HashSet();
        this.C = new HashSet();
        this.f30365i = false;
        this.f30367k = new Object();
        this.f30368l = false;
        this.f30372p = new ax();
        this.f30373q = 1.0f;
        this.f30374r = 1.0f;
        this.f30378v = true;
        this.G = new as(this);
        this.f30380x = new at(this);
        this.H = new au(this);
        this.E = aiVar;
        this.f30362f = pVar;
        this.f30364h = axVar;
        this.f30381y = gnVar;
        this.f30366j = tVar;
        this.B = fgVar;
        float f8 = tVar.u().f30062k;
        this.f30375s = f8;
        this.f30376t = (int) Math.floor(f8);
        this.f30377u = f8;
        this.f30382z = hVar;
        this.F = gVar;
        if (gVar != null) {
            this.f30369m = true;
            this.f30371o = ((com.google.android.libraries.navigation.internal.pz.h) ((y) gVar).f30921g).f33125d;
        } else {
            this.f30369m = false;
            this.f30371o = com.google.android.libraries.geo.mapcore.renderer.cc.CLIENT_INJECTED_DRAW_ORDER;
        }
        this.f30363g = f7;
        com.google.android.libraries.navigation.internal.adh.bz bzVar = fgVar.f12035b;
        ArrayList arrayList = new ArrayList();
        for (int i8 = 0; i8 < bzVar.size(); i8++) {
            try {
                int[] iArrN = oVar.n(((com.google.android.libraries.navigation.internal.ace.fe) bzVar.get(i8)).f12017c, 0);
                if (iArrN.length != 0) {
                    arrayList.add(new com.google.android.libraries.geo.mapcore.api.model.ak(iArrN, 0, 0, 0));
                }
            } catch (IOException e7) {
                ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 815)).s("ClientLinesImpl Encountered an error while parsing Polylines for picking. %s", e7.getMessage());
            }
        }
        this.f30370n = !(oVar instanceof com.google.android.libraries.geo.mapcore.api.model.at);
        ay ayVar = new ay(this, oVar);
        if (fgVar.f12035b.size() == 0) {
            int i9 = com.google.android.libraries.navigation.internal.yc.er.f39868d;
            erVarG = lr.f40142a;
        } else {
            ArrayList arrayList2 = new ArrayList();
            com.google.android.libraries.navigation.internal.adh.bz<com.google.android.libraries.navigation.internal.ace.fe> bzVar2 = fgVar.f12035b;
            com.google.android.libraries.navigation.internal.yc.em emVar = new com.google.android.libraries.navigation.internal.yc.em();
            gs gsVarA = null;
            for (com.google.android.libraries.navigation.internal.ace.fe feVar : bzVar2) {
                arrayList2.clear();
                if (feVar.f12020f.size() != 0) {
                    for (Long l6 : feVar.f12020f) {
                        long jLongValue = l6.longValue();
                        this.C.add(l6);
                        arrayList2.add((com.google.android.libraries.navigation.internal.ox.g) hVar.c(jLongValue));
                    }
                } else {
                    com.google.android.libraries.navigation.internal.adh.bh bhVar = com.google.android.libraries.navigation.internal.ace.er.f11944f;
                    com.google.android.libraries.navigation.internal.adh.bh bhVarS = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar);
                    feVar.h(bhVarS);
                    if (feVar.A.n(bhVarS.f15126d)) {
                        com.google.android.libraries.navigation.internal.adh.bh bhVarS2 = com.google.android.libraries.navigation.internal.adh.bi.s(bhVar);
                        feVar.h(bhVarS2);
                        Object objK = feVar.A.k(bhVarS2.f15126d);
                        i7 = ((com.google.android.libraries.navigation.internal.ace.eq) (objK == null ? bhVarS2.f15124b : bhVarS2.c(objK))).f11938c;
                    } else {
                        if ((feVar.f12016b & 512) != 0) {
                            j7 = feVar.f12028n;
                        } else {
                            i7 = feVar.f12027m;
                        }
                        anVarC = hVar.c(j7);
                        if (anVarC instanceof com.google.android.libraries.navigation.internal.ox.g) {
                            this.C.add(Long.valueOf(j7));
                            arrayList2.add((com.google.android.libraries.navigation.internal.ox.g) anVarC);
                        }
                    }
                    j7 = i7;
                    anVarC = hVar.c(j7);
                    if (anVarC instanceof com.google.android.libraries.navigation.internal.ox.g) {
                        this.C.add(Long.valueOf(j7));
                        arrayList2.add((com.google.android.libraries.navigation.internal.ox.g) anVarC);
                    }
                }
                if (!arrayList2.isEmpty()) {
                    gsVarA = gsVarA == null ? ayVar.a(hVar) : gsVarA;
                    if (!gsVarA.e(feVar, arrayList2)) {
                        gsVarA.d();
                        emVar.h(gsVarA);
                        gsVarA = ayVar.a(hVar);
                        gsVarA.e(feVar, arrayList2);
                    }
                }
            }
            if (gsVarA != null) {
                gsVarA.d();
                emVar.h(gsVarA);
            }
            erVarG = emVar.g();
        }
        this.f30379w = erVarG;
        if (arrayList.isEmpty()) {
            this.f30360d = null;
            this.D = null;
            this.f30361e = null;
        } else {
            com.google.android.libraries.navigation.internal.pz.j jVar = new com.google.android.libraries.navigation.internal.pz.j(this.f30371o);
            this.f30360d = jVar;
            jVar.B(false);
            f30359c++;
            jVar.f4530n = com.google.android.libraries.navigation.internal.pz.u.f33163a;
            com.google.android.libraries.navigation.internal.pz.p pVar2 = new com.google.android.libraries.navigation.internal.pz.p(18.0f, arrayList);
            this.f30361e = pVar2;
            this.D = new com.google.android.libraries.navigation.internal.pz.u(pVar2);
        }
        f(this.f30382z);
        gnVar.a(this.f30380x);
        n(this.G);
    }

    public static float a(float f7) {
        return (float) (Math.floor(((double) f7) / 0.25d) * 0.25d);
    }

    private final void e(boolean z6) {
        synchronized (this.f30367k) {
            this.f30368l = z6;
        }
        t(this.H);
    }

    private final synchronized void f(com.google.android.libraries.navigation.internal.ox.h hVar) {
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("setupReadiness");
        try {
            this.f30383a = false;
            this.A.clear();
            Iterator it = this.C.iterator();
            while (it.hasNext()) {
                this.A.add(hVar.c(((Long) it.next()).longValue()));
            }
            if (this.A.isEmpty()) {
                u();
            } else {
                final com.google.android.libraries.navigation.internal.io.d dVar = new com.google.android.libraries.navigation.internal.io.d(this.A.size(), new Runnable() { // from class: com.google.android.libraries.navigation.internal.ow.aq
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f30340a.u();
                    }
                });
                Iterator it2 = this.A.iterator();
                while (it2.hasNext()) {
                    ((com.google.android.libraries.navigation.internal.nu.an) it2.next()).f(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ow.ar
                        @Override // java.lang.Runnable
                        public final void run() {
                            dVar.a();
                        }
                    });
                }
            }
            if (dVarB != null) {
                Trace.endSection();
            }
        } catch (Throwable th) {
            if (dVarB != null) {
                try {
                    Trace.endSection();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ox.d
    public final void aq() {
        e(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    final void b(List list) {
        int i7 = 0;
        while (true) {
            com.google.android.libraries.navigation.internal.yc.er erVar = this.f30379w;
            if (i7 >= ((lr) erVar).f40144c) {
                return;
            }
            list.add(((gs) erVar.get(i7)).f30824d);
            i7++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c() {
        com.google.android.libraries.geo.mapcore.internal.vector.gl.v vVar;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        Iterator it;
        float f13;
        float f14;
        Iterator it2;
        float fA;
        int i7 = 0;
        com.google.android.libraries.geo.mapcore.renderer.dx dxVar = com.google.android.libraries.geo.mapcore.renderer.dx.INVALID;
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("updateGroupVertexData");
        try {
            GeometryUtil geometryUtilA = GeometryUtil.getGeometryUtilFactory().a();
            com.google.android.libraries.geo.mapcore.internal.vector.gl.v builderWithNormalizedDistance = geometryUtilA.getBuilderWithNormalizedDistance("client_line", 385, false, 0, 0, null);
            com.google.android.libraries.geo.mapcore.internal.vector.gl.v builder = geometryUtilA.getBuilder("client_line", 17, false, 0, 0, null);
            float fD = 1.0f;
            if (this.f30370n) {
                com.google.android.libraries.navigation.internal.oj.t tVar = new com.google.android.libraries.navigation.internal.oj.t(this.f30366j);
                fD = com.google.android.libraries.navigation.internal.oj.j.d(tVar.u().f30062k, tVar.p(), 1.0f, tVar.i(), tVar.h());
            }
            float f15 = fD;
            nk it3 = this.f30379w.iterator();
            while (it3.hasNext()) {
                gs gsVar = (gs) it3.next();
                int i8 = this.f30376t;
                com.google.android.libraries.navigation.internal.ya.ar.q(gsVar.f30827g);
                boolean zF = gsVar.f();
                float f16 = 0.0f;
                if (zF) {
                    com.google.android.libraries.navigation.internal.ps.bm bmVarF = gsVar.f30827g.f(gs.a(gsVar.f30827g, i8), i7);
                    float f17 = bmVarF.f32543d;
                    float f18 = bmVarF.f32551l;
                    float f19 = bmVarF.f32552m;
                    float f20 = f17 + f18;
                    Iterator it4 = gsVar.f30823c.iterator();
                    float f21 = 0.0f;
                    while (it4.hasNext()) {
                        com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable.s sVar = (com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable.s) it4.next();
                        float f22 = sVar.f4191f;
                        if (f22 > f16) {
                            f10 = f19;
                            f11 = f17;
                            f12 = f18;
                            it = it4;
                        } else {
                            Iterator it5 = sVar.f4187b.iterator();
                            while (it5.hasNext()) {
                                com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable.t tVar2 = (com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable.t) it5.next();
                                Iterator it6 = it5;
                                float f23 = sVar.f4191f;
                                float f24 = f19;
                                float f25 = tVar2.f4199h;
                                if (f25 > 0.0f) {
                                    f13 = f17;
                                    f14 = f18;
                                    it2 = it4;
                                } else {
                                    int length = tVar2.f4193b.length;
                                    if (length != 0) {
                                        float[] fArr = new float[length];
                                        f13 = f17;
                                        f14 = f18;
                                        int i9 = 0;
                                        while (true) {
                                            int[] iArr = tVar2.f4193b;
                                            it2 = it4;
                                            if (i9 >= iArr.length) {
                                                break;
                                            }
                                            fArr[i9] = iArr[i9];
                                            i9++;
                                            it4 = it2;
                                        }
                                        fA = com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable.t.a(fArr);
                                        tVar2.f4199h = fA;
                                    } else {
                                        f13 = f17;
                                        f14 = f18;
                                        it2 = it4;
                                        float[] fArr2 = tVar2.f4194c;
                                        if (fArr2.length != 0) {
                                            fA = com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable.t.a(fArr2);
                                            tVar2.f4199h = fA;
                                        }
                                    }
                                    sVar.f4191f = f23 + fA;
                                    it5 = it6;
                                    f19 = f24;
                                    f17 = f13;
                                    f18 = f14;
                                    it4 = it2;
                                }
                                fA = f25;
                                sVar.f4191f = f23 + fA;
                                it5 = it6;
                                f19 = f24;
                                f17 = f13;
                                f18 = f14;
                                it4 = it2;
                            }
                            f10 = f19;
                            f11 = f17;
                            f12 = f18;
                            it = it4;
                            f22 = sVar.f4191f;
                        }
                        f21 += f22;
                        f19 = f10;
                        f17 = f11;
                        f18 = f12;
                        it4 = it;
                        f16 = 0.0f;
                    }
                    gsVar.f30826f = GeometryUtil.getMaxGeneratedVerticesForPointSpriteLine(f21, f15, f20);
                    vVar = builder;
                    f7 = f19;
                    f8 = f17;
                    f9 = f18;
                } else {
                    vVar = builderWithNormalizedDistance;
                    f7 = 0.0f;
                    f8 = 0.0f;
                    f9 = 0.0f;
                }
                vVar.h();
                float fA2 = gsVar.f30821a.a();
                if (fA2 != 0.0f) {
                    vVar.f4421h = 32767.0f / fA2;
                } else {
                    vVar.f4421h = 32767.0f;
                }
                vVar.n(gsVar.f30826f);
                gsVar.f30824d.v(gsVar.f30821a.c(gsVar.f30823c, zF, new float[]{f8}, new float[]{f9}, new float[]{f7}, f15, geometryUtilA, gsVar.f30827g, vVar));
                f15 = f15;
                i7 = 0;
                geometryUtilA = geometryUtilA;
            }
            builderWithNormalizedDistance.l();
            builder.l();
            this.f30377u = a(this.f30375s);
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

    /* JADX WARN: Multi-variable type inference failed */
    public final void d() {
        com.google.android.libraries.geo.mapcore.renderer.dx dxVar = com.google.android.libraries.geo.mapcore.renderer.dx.INVALID;
        int i7 = 0;
        while (true) {
            com.google.android.libraries.navigation.internal.yc.er erVar = this.f30379w;
            if (i7 >= ((lr) erVar).f40144c) {
                return;
            }
            com.google.android.libraries.geo.mapcore.renderer.ec ecVar = ((gs) erVar.get(i7)).f30828h;
            if (ecVar instanceof com.google.android.libraries.geo.mapcore.internal.legacy.internal.vector.gl.e) {
                com.google.android.libraries.geo.mapcore.internal.legacy.internal.vector.gl.e eVar = (com.google.android.libraries.geo.mapcore.internal.legacy.internal.vector.gl.e) ecVar;
                eVar.f3883d = this.f30373q;
                ax axVar = this.f30372p;
                if (axVar.f30355a) {
                    float f7 = axVar.f30356b;
                    eVar.f3880a = true;
                    eVar.f3881b = f7;
                } else {
                    eVar.f3880a = false;
                }
                eVar.f3886g = this.f30374r;
                eVar.a(this.f30375s, this.f30376t, this.f30370n);
            }
            i7++;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ox.d
    public final void g() {
        this.f30378v = true;
        n(this.G);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.navigation.internal.ox.d
    public final synchronized void h() {
        if (!this.f30384b) {
            com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("ClientLinesImpl.onDestroy");
            try {
                this.f30381y.e(this.f30380x);
                this.f30384b = true;
                s();
                if (this.f30365i) {
                    nk it = this.f30379w.iterator();
                    while (it.hasNext()) {
                        this.f30364h.m(((gs) it.next()).f30824d);
                    }
                    com.google.android.libraries.navigation.internal.pz.j jVar = this.f30360d;
                    if (jVar != null) {
                        this.f30364h.m(jVar);
                    }
                }
                if (dVarB != null) {
                    Trace.endSection();
                }
            } catch (Throwable th) {
                if (dVarB != null) {
                    try {
                        Trace.endSection();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.navigation.internal.ox.d
    public final synchronized void j() {
        try {
            if (this.f30384b) {
                return;
            }
            if (!this.f30365i) {
                this.f30365i = true;
                com.google.android.libraries.navigation.internal.yc.er erVar = this.f30379w;
                for (int i7 = 0; i7 < ((lr) erVar).f40144c; i7++) {
                    this.f30364h.c(((gs) erVar.get(i7)).f30824d);
                }
                com.google.android.libraries.navigation.internal.pz.j jVar = this.f30360d;
                if (jVar != null) {
                    com.google.android.libraries.navigation.internal.nu.g gVar = this.F;
                    if (gVar != null) {
                        this.f30364h.d(jVar, gVar);
                    } else {
                        this.f30364h.d(jVar, this);
                    }
                }
            }
            e(true);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ow.b, com.google.android.libraries.navigation.internal.nu.u
    public final synchronized void k() {
        super.k();
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("clearPickHandler");
        try {
            com.google.android.libraries.navigation.internal.pz.j jVar = this.f30360d;
            if (jVar != null) {
                jVar.f4530n = com.google.android.libraries.navigation.internal.pz.u.f33163a;
            }
            if (dVarB != null) {
                Trace.endSection();
            }
        } catch (Throwable th) {
            if (dVarB != null) {
                try {
                    Trace.endSection();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.nu.u
    public final void l() {
        this.E.d(this);
    }

    @Override // com.google.android.libraries.navigation.internal.nu.u
    public final void m() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.ow.b, com.google.android.libraries.navigation.internal.nu.u
    public final synchronized void o(com.google.android.libraries.navigation.internal.nu.ap apVar) {
        try {
            super.o(apVar);
            com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("setPickHandler");
            try {
                com.google.android.libraries.navigation.internal.pz.j jVar = this.f30360d;
                if (jVar != null && this.D != null) {
                    if (dVarB != null) {
                        Trace.endSection();
                    }
                    jVar.f4530n = this.D;
                    return;
                }
                if (dVarB != null) {
                    Trace.endSection();
                }
            } catch (Throwable th) {
                if (dVarB != null) {
                    try {
                        Trace.endSection();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (Throwable th3) {
            throw th3;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ow.b, com.google.android.libraries.navigation.internal.nu.u
    public final synchronized void p() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.nu.u
    public final void q() {
        this.E.g(this);
    }

    @Override // com.google.android.libraries.navigation.internal.nu.ar
    public final /* synthetic */ com.google.android.libraries.navigation.internal.adh.cy r() {
        return this.B;
    }

    @Override // com.google.android.libraries.navigation.internal.ow.b
    protected final void y(int i7) {
        z(i7, this);
    }
}

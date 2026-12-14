package com.google.android.libraries.navigation.internal.pl;

import androidx.tracing.Trace;
import com.google.android.libraries.geo.mapcore.api.model.ak;
import com.google.android.libraries.geo.mapcore.api.model.al;
import com.google.android.libraries.geo.mapcore.api.model.am;
import com.google.android.libraries.geo.mapcore.api.model.ap;
import com.google.android.libraries.geo.mapcore.internal.legacy.internal.vector.gl.ClientLineStampShaderState;
import com.google.android.libraries.geo.mapcore.internal.legacy.internal.vector.gl.RoadStrokePointSpriteShaderState;
import com.google.android.libraries.geo.mapcore.internal.vector.gl.GeometryUtil;
import com.google.android.libraries.geo.mapcore.renderer.af;
import com.google.android.libraries.geo.mapcore.renderer.ag;
import com.google.android.libraries.geo.mapcore.renderer.ax;
import com.google.android.libraries.geo.mapcore.renderer.cp;
import com.google.android.libraries.geo.mapcore.renderer.dl;
import com.google.android.libraries.geo.mapcore.renderer.ec;
import com.google.android.libraries.geo.mapcore.renderer.eh;
import com.google.android.libraries.geo.mapcore.renderer.ev;
import com.google.android.libraries.geo.mapcore.renderer.fb;
import com.google.android.libraries.navigation.internal.ace.hx;
import com.google.android.libraries.navigation.internal.nu.ar;
import com.google.android.libraries.navigation.internal.ps.ai;
import com.google.android.libraries.navigation.internal.ps.ay;
import com.google.android.libraries.navigation.internal.ps.bm;
import com.google.android.libraries.navigation.internal.ps.bn;
import com.google.android.libraries.navigation.internal.yc.ea;
import com.google.android.libraries.navigation.internal.yc.go;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class o extends l {
    private static long A;
    private static int B;
    private final com.google.android.libraries.geo.mapcore.internal.vector.gl.p C;
    private GeometryUtil D;
    private final float E;
    private int F;
    private float G;
    private float H;
    private ec I;
    private boolean J;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ar f32015i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.pz.d f32016j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.pz.j f32017k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Object f32018l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public dl f32019m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f32020n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final long f32021o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final List f32022p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f32023q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f32024r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f32025s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final float f32026t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.oq.s f32027u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f32028v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public long f32029w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public long f32030x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Object f32031y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.nu.q f32032z;

    public o(com.google.android.libraries.geo.mapcore.internal.vector.gl.p pVar, ax axVar, ar arVar, float f7, com.google.android.libraries.navigation.internal.oq.s sVar) {
        super(axVar);
        this.f32018l = new Object();
        this.f32019m = com.google.android.libraries.navigation.internal.pz.u.f33163a;
        this.f32020n = false;
        this.f32023q = false;
        this.f32024r = 1;
        this.f32025s = 1;
        this.F = -2;
        this.G = 1.0f;
        this.f32031y = new Object();
        this.J = false;
        this.C = pVar;
        this.f32015i = arVar;
        this.f32027u = sVar;
        this.E = f7;
        this.f32026t = f7 * 4.5f;
        this.f32022p = new ArrayList();
        long j7 = A;
        A = 1 + j7;
        this.f32021o = j7;
    }

    private final boolean n() {
        int i7 = ((com.google.android.libraries.navigation.internal.ps.ar) this.f32009d.keySet().iterator().next()).f32446e.d().K;
        int i8 = hx.f12258a;
        if (i8 != 0) {
            return ay.f(i7, i8);
        }
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.pl.l
    public final void a() {
        com.google.android.libraries.navigation.internal.pz.d dVar = this.f32016j;
        if (dVar == null || this.f32017k == null) {
            return;
        }
        this.f32012g.c(dVar);
        this.f32012g.d(this.f32017k, this.f32015i);
        this.J = true;
    }

    @Override // com.google.android.libraries.navigation.internal.pl.l
    public final synchronized void d() {
        super.d();
        com.google.android.libraries.geo.mapcore.internal.vector.gl.v vVar = this.f32013h;
        if (vVar != null) {
            vVar.l();
            this.f32013h = null;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.pl.l
    protected final void e(ag agVar) {
        af afVar;
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("doInitialize-styleLock");
        try {
            synchronized (this.f32031y) {
                long j7 = this.f32028v;
                long j8 = this.f32029w;
                long j9 = this.f32030x;
                int i7 = B;
                B = i7 + 1;
                afVar = new af(j7, j8, j9, i7);
            }
            if (dVarB != null) {
                Trace.endSection();
            }
            com.google.android.libraries.navigation.internal.pz.d dVar = new com.google.android.libraries.navigation.internal.pz.d(agVar, afVar);
            this.f32016j = dVar;
            dVar.f33093a = this.C;
            com.google.android.libraries.navigation.internal.pz.d dVar2 = this.f32016j;
            dVar2.f4536t = 519;
            dVar2.s(1, 771);
            this.f32017k = new com.google.android.libraries.navigation.internal.pz.j(agVar, afVar);
            this.f32017k.f4530n = com.google.android.libraries.navigation.internal.pz.u.f33163a;
            this.D = GeometryUtil.getGeometryUtilFactory().a();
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

    @Override // com.google.android.libraries.navigation.internal.pl.l
    protected final void h(com.google.android.libraries.navigation.internal.oj.t tVar) {
        float f7 = tVar.u().f30062k;
        if (Math.abs(f7 - this.H) < 0.001d) {
            return;
        }
        this.H = f7;
        ec ecVar = this.I;
        if (ecVar instanceof com.google.android.libraries.geo.mapcore.internal.legacy.internal.vector.gl.e) {
            ((com.google.android.libraries.geo.mapcore.internal.legacy.internal.vector.gl.e) ecVar).a(f7, this.F, false);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.pl.l
    public final void i() {
        com.google.android.libraries.navigation.internal.pz.d dVar = this.f32016j;
        if (dVar == null || this.f32017k == null) {
            return;
        }
        if (this.J) {
            this.f32012g.m(dVar);
            this.f32012g.m(this.f32017k);
        }
        this.J = false;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x00fc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:40:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:42:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:51:0x0110  */
    /* JADX WARN: Code duplicated, block: B:57:0x0176  */
    /* JADX WARN: Code duplicated, block: B:61:0x0193  */
    /* JADX WARN: Code duplicated, block: B:92:0x0165 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.google.android.libraries.navigation.internal.pl.l
    protected final boolean k(com.google.android.libraries.navigation.internal.oj.t tVar, ap apVar) {
        com.google.android.libraries.geo.mapcore.internal.legacy.internal.vector.gl.a aVar;
        fb fbVarM;
        com.google.android.libraries.navigation.internal.nk.d dVarB;
        ec ecVar;
        ai aiVarE;
        eh ehVarV;
        if (this.f32016j != null && this.f32017k != null) {
            float f7 = tVar.u().f30062k;
            synchronized (this.f32031y) {
                com.google.android.libraries.navigation.internal.ya.ar.k(true);
            }
            int size = this.f32009d.size();
            com.google.android.libraries.navigation.internal.nk.d dVarB2 = com.google.android.libraries.navigation.internal.nk.e.b("reduceOrExtendRoadStyleMapping-styleLock");
            try {
                synchronized (this.f32031y) {
                    if (!this.f32022p.isEmpty()) {
                        int iAbs = Math.abs(size - this.f32022p.size());
                        if (iAbs != 0) {
                            if (size < this.f32022p.size()) {
                                int size2 = this.f32022p.size() - 1;
                                for (int i7 = 0; i7 < iAbs; i7++) {
                                    this.f32022p.remove(size2 - i7);
                                }
                            } else {
                                this.f32022p.addAll(Collections.nCopies(iAbs, (bn) go.d(this.f32022p)));
                            }
                            if (dVarB2 != null) {
                            }
                        } else if (dVarB2 != null) {
                        }
                    } else if (dVarB2 != null) {
                    }
                    this.F = (int) f7;
                    this.G = com.google.android.libraries.navigation.internal.oj.j.d(tVar.u().f30062k, tVar.p(), 1.0f, tVar.i(), tVar.h());
                    this.H = f7;
                    aVar = new com.google.android.libraries.geo.mapcore.internal.legacy.internal.vector.gl.a(this.E, this.F, false);
                    fbVarM = m(aVar, apVar.e(), apVar.f3650a);
                    if (n()) {
                        com.google.android.libraries.navigation.internal.ya.ar.q(this.f32016j);
                        RoadStrokePointSpriteShaderState roadStrokePointSpriteShaderState = new RoadStrokePointSpriteShaderState(this.f32032z);
                        aiVarE = ((com.google.android.libraries.navigation.internal.ps.ar) this.f32009d.keySet().iterator().next()).f32446e.e(this.H);
                        if (aVar.d(aiVarE) > 0) {
                            ehVarV = this.C.v(aVar.f(aiVarE, 0).f32548i);
                            if (ehVarV != null) {
                                this.f32016j.A(3, ehVarV);
                            }
                        }
                        synchronized (this.f32031y) {
                            this.f32016j.f(aVar.f3935c, false);
                            this.f32016j.e(this.H);
                        }
                        ecVar = roadStrokePointSpriteShaderState;
                    } else {
                        com.google.android.libraries.navigation.internal.ya.ar.q(this.f32016j);
                        ev evVar = new ev("stroke_dash", null, 2, 3);
                        evVar.d(new cp(aVar.a((int) this.H), 1, 64, 32, true));
                        this.f32016j.A(5, evVar);
                        ev evVar2 = new ev("stroke_color", null, 2, 1);
                        evVar2.d(new cp(aVar.b(), 4, com.google.android.libraries.geo.mapcore.internal.legacy.internal.vector.gl.a.f3855a, 96, false));
                        this.f32016j.A(4, evVar2);
                        dVarB = com.google.android.libraries.navigation.internal.nk.e.b("regenerateRoadShaderState-styleLock");
                        try {
                            synchronized (this.f32031y) {
                                try {
                                    this.f32016j.f(aVar.f3935c, false);
                                    this.f32016j.e(this.H);
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            if (dVarB != null) {
                                Trace.endSection();
                            }
                            float f8 = this.F;
                            ClientLineStampShaderState clientLineStampShaderState = new ClientLineStampShaderState(f8, this.f32016j, this.f32032z);
                            clientLineStampShaderState.a(this.H, f8, false);
                            ecVar = clientLineStampShaderState;
                        } catch (Throwable th2) {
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
                    this.I = ecVar;
                    this.f32016j.v(fbVarM);
                    if (fbVarM != null) {
                        this.f32016j.u(this.I);
                        this.f32016j.k(apVar.f3650a);
                        this.f32016j.l(1.0f);
                        return true;
                    }
                }
                Trace.endSection();
                this.F = (int) f7;
                this.G = com.google.android.libraries.navigation.internal.oj.j.d(tVar.u().f30062k, tVar.p(), 1.0f, tVar.i(), tVar.h());
                this.H = f7;
                aVar = new com.google.android.libraries.geo.mapcore.internal.legacy.internal.vector.gl.a(this.E, this.F, false);
                fbVarM = m(aVar, apVar.e(), apVar.f3650a);
                if (n()) {
                    com.google.android.libraries.navigation.internal.ya.ar.q(this.f32016j);
                    RoadStrokePointSpriteShaderState roadStrokePointSpriteShaderState2 = new RoadStrokePointSpriteShaderState(this.f32032z);
                    aiVarE = ((com.google.android.libraries.navigation.internal.ps.ar) this.f32009d.keySet().iterator().next()).f32446e.e(this.H);
                    if (aVar.d(aiVarE) > 0) {
                        ehVarV = this.C.v(aVar.f(aiVarE, 0).f32548i);
                        if (ehVarV != null) {
                            this.f32016j.A(3, ehVarV);
                        }
                    }
                    synchronized (this.f32031y) {
                        this.f32016j.f(aVar.f3935c, false);
                        this.f32016j.e(this.H);
                        ecVar = roadStrokePointSpriteShaderState2;
                    }
                } else {
                    com.google.android.libraries.navigation.internal.ya.ar.q(this.f32016j);
                    ev evVar3 = new ev("stroke_dash", null, 2, 3);
                    evVar3.d(new cp(aVar.a((int) this.H), 1, 64, 32, true));
                    this.f32016j.A(5, evVar3);
                    ev evVar4 = new ev("stroke_color", null, 2, 1);
                    evVar4.d(new cp(aVar.b(), 4, com.google.android.libraries.geo.mapcore.internal.legacy.internal.vector.gl.a.f3855a, 96, false));
                    this.f32016j.A(4, evVar4);
                    dVarB = com.google.android.libraries.navigation.internal.nk.e.b("regenerateRoadShaderState-styleLock");
                    synchronized (this.f32031y) {
                        this.f32016j.f(aVar.f3935c, false);
                        this.f32016j.e(this.H);
                        if (dVarB != null) {
                            Trace.endSection();
                        }
                        float f9 = this.F;
                        ClientLineStampShaderState clientLineStampShaderState2 = new ClientLineStampShaderState(f9, this.f32016j, this.f32032z);
                        clientLineStampShaderState2.a(this.H, f9, false);
                        ecVar = clientLineStampShaderState2;
                    }
                }
                this.I = ecVar;
                this.f32016j.v(fbVarM);
                if (fbVarM != null) {
                    this.f32016j.u(this.I);
                    this.f32016j.k(apVar.f3650a);
                    this.f32016j.l(1.0f);
                    return true;
                }
            } catch (Throwable th4) {
                if (dVarB2 == null) {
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
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.pl.l
    public final boolean l(com.google.android.libraries.navigation.internal.oj.t tVar) {
        if (this.f32009d.isEmpty()) {
            return false;
        }
        synchronized (this) {
            try {
                if (this.f32011f) {
                    this.f32011f = false;
                    return true;
                }
                float f7 = tVar.u().f30062k - this.F;
                return f7 > (true != n() ? 1.0f : 0.25f) || f7 < 0.0f;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00f3  */
    public final synchronized fb m(com.google.android.libraries.geo.mapcore.internal.legacy.internal.vector.gl.a aVar, float f7, com.google.android.libraries.geo.mapcore.api.model.z zVar) {
        boolean z6;
        int i7;
        int i8;
        fb fbVar;
        boolean z7;
        com.google.android.libraries.geo.mapcore.internal.vector.gl.v vVar;
        boolean z8;
        float f8;
        float f9;
        float f10;
        boolean z9;
        float f11;
        ak akVar;
        al alVar;
        al alVar2;
        com.google.android.libraries.geo.mapcore.api.model.z zVar2;
        try {
            com.google.android.libraries.navigation.internal.ya.ar.q(this.D);
            boolean zN = n();
            if (this.f32013h == null) {
                this.f32013h = this.D.getBuilderWithNormalizedDistance("client_roads", true != zN ? 385 : 17, false, 0, 0, null);
            }
            this.f32013h.h();
            this.f32013h.f4421h = 32767.0f / f7;
            int maxGeneratedVerticesForPointSpriteLine = 0;
            for (Map.Entry entry : this.f32009d.entrySet()) {
                if (zN) {
                    bm bmVarF = aVar.f(((com.google.android.libraries.navigation.internal.ps.ar) entry.getKey()).f32446e.e(this.F), 0);
                    float f12 = bmVarF.f32551l + bmVarF.f32543d;
                    Iterator it = ((List) entry.getValue()).iterator();
                    float fA = 0.0f;
                    while (it.hasNext()) {
                        fA += ((ak) it.next()).a();
                    }
                    maxGeneratedVerticesForPointSpriteLine += GeometryUtil.getMaxGeneratedVerticesForPointSpriteLine(fA, this.G, f12);
                } else {
                    int i9 = ((com.google.android.libraries.navigation.internal.ps.ar) entry.getKey()).f32450i;
                    Iterator it2 = ((List) entry.getValue()).iterator();
                    while (it2.hasNext()) {
                        maxGeneratedVerticesForPointSpriteLine += GeometryUtil.getMaxGeneratedVerticesForLine(((ak) it2.next()).e(), i9, 0);
                    }
                }
            }
            this.f32013h.n(maxGeneratedVerticesForPointSpriteLine);
            com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("regenerateVertexData-styleLock");
            try {
                synchronized (this.f32031y) {
                    try {
                        z6 = this.f32023q;
                        i7 = this.f32024r;
                        i8 = this.f32025s;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (dVarB != null) {
                    Trace.endSection();
                }
                com.google.android.libraries.geo.mapcore.internal.vector.gl.v vVar2 = this.f32013h;
                fbVar = null;
                if (vVar2 != null) {
                    Map map = this.f32009d;
                    float f13 = this.F;
                    float f14 = this.G;
                    GeometryUtil geometryUtil = this.D;
                    if (z6) {
                        ArrayList arrayList = new ArrayList();
                        if (map.isEmpty()) {
                            z7 = zN;
                            vVar = vVar2;
                        } else {
                            ArrayList arrayList2 = new ArrayList();
                            ArrayList arrayList3 = new ArrayList();
                            ArrayList arrayList4 = new ArrayList();
                            bn bnVar = ((com.google.android.libraries.navigation.internal.ps.ar) map.keySet().iterator().next()).f32446e;
                            if (bnVar != null) {
                                Iterator it3 = map.entrySet().iterator();
                                while (it3.hasNext()) {
                                    Map.Entry entry2 = (Map.Entry) it3.next();
                                    List list = (List) entry2.getValue();
                                    Iterator it4 = it3;
                                    com.google.android.libraries.navigation.internal.ps.ar arVar = (com.google.android.libraries.navigation.internal.ps.ar) entry2.getKey();
                                    float f15 = f14;
                                    if (arVar.f32446e == null) {
                                        ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable.u.f4202a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 1009)).p("null style entry for a segment.");
                                    }
                                    bn bnVar2 = arVar.f32446e;
                                    bn bnVar3 = arVar.f32447f;
                                    if (bnVar3 == null) {
                                        bnVar3 = bn.f32553a;
                                    }
                                    if (bnVar2.e(f13) != null) {
                                        int size = list.size();
                                        int i10 = 0;
                                        while (i10 < size) {
                                            List list2 = list;
                                            ak akVar2 = (ak) list.get(i10);
                                            int i11 = size;
                                            int i12 = i8;
                                            if (akVar2.e() >= 2 && bnVar2.k()) {
                                                arrayList.add(akVar2);
                                                arrayList2.add(bnVar2);
                                                arrayList3.add(bnVar3);
                                                arrayList4.add(Integer.valueOf(arVar.f32450i));
                                            }
                                            i10++;
                                            size = i11;
                                            list = list2;
                                            i8 = i12;
                                        }
                                    }
                                    f14 = f15;
                                    it3 = it4;
                                    vVar2 = vVar2;
                                    i7 = i7;
                                    geometryUtil = geometryUtil;
                                }
                                int i13 = i7;
                                int i14 = i8;
                                GeometryUtil geometryUtil2 = geometryUtil;
                                float f16 = f14;
                                com.google.android.libraries.geo.mapcore.internal.vector.gl.v vVar3 = vVar2;
                                if (arrayList.isEmpty()) {
                                    z7 = zN;
                                } else {
                                    ArrayList arrayList5 = new ArrayList();
                                    HashSet hashSet = new HashSet();
                                    ea eaVar = new ea();
                                    ea eaVar2 = new ea();
                                    int i15 = 0;
                                    while (i15 < arrayList.size()) {
                                        ak akVar3 = (ak) arrayList.get(i15);
                                        bn bnVar4 = bnVar;
                                        com.google.android.libraries.geo.mapcore.api.model.z zVarJ = akVar3.j(0);
                                        com.google.android.libraries.geo.mapcore.api.model.z zVarI = akVar3.i();
                                        Iterator it5 = eaVar2.c(zVarJ).iterator();
                                        if (it5.hasNext()) {
                                            alVar = (al) it5.next();
                                            am.a(alVar, eaVar, eaVar2, hashSet);
                                        } else {
                                            alVar = null;
                                        }
                                        Iterator it6 = eaVar.c(zVarI).iterator();
                                        if (it6.hasNext()) {
                                            alVar2 = (al) it6.next();
                                            am.a(alVar2, eaVar, eaVar2, hashSet);
                                        } else {
                                            alVar2 = null;
                                        }
                                        ArrayList arrayList6 = new ArrayList();
                                        if (alVar != null) {
                                            zVarJ = alVar.b();
                                            arrayList6.addAll(alVar.c());
                                        }
                                        com.google.android.libraries.geo.mapcore.api.model.z zVar3 = zVarJ;
                                        ArrayList arrayList7 = arrayList4;
                                        arrayList6.add(Integer.valueOf(i15));
                                        if (alVar2 != null) {
                                            com.google.android.libraries.geo.mapcore.api.model.z zVarA = alVar2.a();
                                            arrayList6.addAll(alVar2.c());
                                            zVar2 = zVarA;
                                        } else {
                                            zVar2 = zVarI;
                                        }
                                        com.google.android.libraries.geo.mapcore.api.model.a aVar2 = new com.google.android.libraries.geo.mapcore.api.model.a(zVar3, zVar2, arrayList6);
                                        hashSet.add(aVar2);
                                        eaVar.t(zVar3, aVar2);
                                        eaVar2.t(zVar2, aVar2);
                                        i15++;
                                        bnVar = bnVar4;
                                        arrayList4 = arrayList7;
                                    }
                                    ArrayList arrayList8 = arrayList4;
                                    bn bnVar5 = bnVar;
                                    ArrayList arrayList9 = new ArrayList();
                                    Iterator it7 = hashSet.iterator();
                                    while (it7.hasNext()) {
                                        List listC = ((al) it7.next()).c();
                                        if (arrayList.isEmpty()) {
                                            akVar = ak.f3635a;
                                            z9 = zN;
                                            f11 = f13;
                                        } else {
                                            int i16 = 0;
                                            int i17 = 0;
                                            while (i16 < listC.size()) {
                                                int iE = ((ak) arrayList.get(((Integer) listC.get(i16)).intValue())).e() - (i16 == 0 ? 0 : 1);
                                                i17 += iE + iE;
                                                i16++;
                                            }
                                            int[] iArr = new int[i17];
                                            int i18 = ((ak) arrayList.get(0)).f3640e;
                                            int i19 = ((ak) arrayList.get(0)).f3638c;
                                            int i20 = ((ak) arrayList.get(0)).f3639d;
                                            int i21 = 0;
                                            int i22 = 0;
                                            while (i21 < listC.size()) {
                                                ak akVar4 = (ak) arrayList.get(((Integer) listC.get(i21)).intValue());
                                                boolean z10 = zN;
                                                if (akVar4.f3640e != i18 || akVar4.f3638c != i19 || akVar4.f3639d != i20) {
                                                    ((com.google.android.libraries.navigation.internal.ye.h) am.f3645a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(785)).A("PolylineStitcher given polylines with different scales (%s, %s)  or xOffset (%s, %s) or yOffset(%s, %s)", Integer.valueOf(akVar4.f3640e), Integer.valueOf(i18), Integer.valueOf(akVar4.f3638c), Integer.valueOf(i19), Integer.valueOf(akVar4.f3639d), Integer.valueOf(i20));
                                                }
                                                int i23 = i21 > 0 ? 2 : 0;
                                                while (true) {
                                                    int[] iArr2 = akVar4.f3637b;
                                                    ak akVar5 = akVar4;
                                                    if (i23 < iArr2.length) {
                                                        int i24 = i22 + 1;
                                                        iArr[i22] = iArr2[i23];
                                                        i22 += 2;
                                                        iArr[i24] = iArr2[i23 + 1];
                                                        i23 += 2;
                                                        akVar4 = akVar5;
                                                    }
                                                }
                                                i21++;
                                                zN = z10;
                                                f13 = f13;
                                            }
                                            z9 = zN;
                                            f11 = f13;
                                            akVar = new ak(iArr, i18, i19, i20, !listC.isEmpty() ? ((ak) arrayList.get(((Integer) listC.get(0)).intValue())).f3641f : 0.0f);
                                        }
                                        arrayList9.add(akVar);
                                        arrayList5.add(listC);
                                        it7 = it7;
                                        zN = z9;
                                        f13 = f11;
                                    }
                                    z7 = zN;
                                    float f17 = f13;
                                    ArrayList arrayList10 = new ArrayList();
                                    ArrayList arrayList11 = new ArrayList();
                                    ArrayList arrayList12 = new ArrayList();
                                    ArrayList arrayList13 = new ArrayList();
                                    ArrayList arrayList14 = new ArrayList();
                                    ArrayList arrayList15 = new ArrayList();
                                    ArrayList arrayList16 = new ArrayList();
                                    int size2 = arrayList5.size();
                                    int i25 = 0;
                                    while (i25 < size2) {
                                        int i26 = size2;
                                        List list3 = (List) arrayList5.get(i25);
                                        ArrayList arrayList17 = arrayList9;
                                        int[] iArr3 = new int[list3.size()];
                                        ArrayList arrayList18 = arrayList5;
                                        float[] fArr = new float[list3.size()];
                                        int i27 = i25;
                                        int[] iArr4 = new int[list3.size()];
                                        ArrayList arrayList19 = arrayList16;
                                        float[] fArr2 = new float[list3.size()];
                                        ArrayList arrayList20 = arrayList15;
                                        float[] fArr3 = new float[list3.size()];
                                        ArrayList arrayList21 = arrayList14;
                                        float[] fArr4 = new float[list3.size()];
                                        ArrayList arrayList22 = arrayList13;
                                        int size3 = list3.size() - 1;
                                        ArrayList arrayList23 = arrayList12;
                                        ArrayList arrayList24 = arrayList11;
                                        int i28 = 0;
                                        int i29 = 0;
                                        int iIntValue = 0;
                                        int iE2 = 0;
                                        while (i28 < list3.size()) {
                                            int iIntValue2 = ((Integer) list3.get(i28)).intValue();
                                            List list4 = list3;
                                            bn bnVar6 = (bn) arrayList2.get(iIntValue2);
                                            ArrayList arrayList25 = arrayList2;
                                            iArr3[i29] = aVar.c(bnVar6, (bn) arrayList3.get(iIntValue2));
                                            float f18 = f17;
                                            ai aiVarE = bnVar6.e(f18);
                                            fArr[i29] = 0.0f;
                                            fArr2[i29] = 0.0f;
                                            if (aVar.d(aiVarE) > 0) {
                                                bm bmVarF2 = aVar.f(aiVarE, 0);
                                                if (z7) {
                                                    fArr2[i29] = bmVarF2.f32543d;
                                                    fArr3[i29] = bmVarF2.f32551l;
                                                    fArr4[i29] = bmVarF2.f32552m;
                                                }
                                                fArr[i29] = bmVarF2.f32547h;
                                            }
                                            iE2 += ((ak) arrayList.get(iIntValue2)).e() - (i28 == size3 ? 0 : 1);
                                            iArr4[i29] = iE2;
                                            ArrayList arrayList26 = arrayList8;
                                            iIntValue = ((Integer) arrayList26.get(iIntValue2)).intValue();
                                            i29++;
                                            i28++;
                                            arrayList3 = arrayList3;
                                            arrayList8 = arrayList26;
                                            f17 = f18;
                                            list3 = list4;
                                            arrayList2 = arrayList25;
                                        }
                                        arrayList10.add(iArr3);
                                        arrayList11 = arrayList24;
                                        arrayList11.add(fArr);
                                        arrayList12 = arrayList23;
                                        arrayList12.add(iArr4);
                                        arrayList13 = arrayList22;
                                        arrayList13.add(fArr2);
                                        arrayList21.add(fArr3);
                                        arrayList15 = arrayList20;
                                        arrayList15.add(fArr4);
                                        arrayList16 = arrayList19;
                                        arrayList16.add(Integer.valueOf(iIntValue));
                                        i25 = i27 + 1;
                                        arrayList3 = arrayList3;
                                        arrayList8 = arrayList8;
                                        f17 = f17;
                                        arrayList14 = arrayList21;
                                        arrayList9 = arrayList17;
                                        size2 = i26;
                                        arrayList5 = arrayList18;
                                        arrayList2 = arrayList2;
                                    }
                                    ArrayList arrayList27 = arrayList5;
                                    ArrayList arrayList28 = arrayList9;
                                    ArrayList arrayList29 = arrayList14;
                                    com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable.r rVarA = com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable.u.a(aVar, bnVar5, f17, i13, i14);
                                    int i30 = 0;
                                    while (i30 < arrayList27.size()) {
                                        ArrayList arrayList30 = arrayList28;
                                        float f19 = f16;
                                        geometryUtil2.addExtrudedMultiSegmentRoadsWithNormals(((ak) arrayList30.get(i30)).f3637b, (int[]) arrayList12.get(i30), zVar, (float[]) arrayList11.get(i30), vVar3, rVarA.f4184a, rVarA.f4185b, ((Integer) arrayList16.get(i30)).intValue(), 0.0f, (int[]) arrayList10.get(i30), z7, (float[]) arrayList13.get(i30), (float[]) arrayList29.get(i30), (float[]) arrayList15.get(i30), false, f19, ((ak) arrayList30.get(i30)).f3641f, null, null);
                                        i30++;
                                        rVarA = rVarA;
                                        vVar3 = vVar3;
                                        arrayList12 = arrayList12;
                                        arrayList27 = arrayList27;
                                        arrayList28 = arrayList30;
                                        arrayList11 = arrayList11;
                                        arrayList16 = arrayList16;
                                        arrayList15 = arrayList15;
                                        arrayList29 = arrayList29;
                                        arrayList13 = arrayList13;
                                        geometryUtil2 = geometryUtil2;
                                        f16 = f19;
                                    }
                                }
                                vVar = vVar3;
                            } else {
                                z7 = zN;
                                vVar = vVar2;
                            }
                        }
                    } else {
                        z7 = zN;
                        if (!map.isEmpty()) {
                            ArrayList arrayList31 = new ArrayList();
                            ArrayList arrayList32 = new ArrayList();
                            ArrayList arrayList33 = new ArrayList();
                            Iterator it8 = map.entrySet().iterator();
                            while (it8.hasNext()) {
                                Map.Entry entry3 = (Map.Entry) it8.next();
                                arrayList31.clear();
                                arrayList32.clear();
                                List list5 = (List) entry3.getValue();
                                com.google.android.libraries.navigation.internal.ps.ar arVar2 = (com.google.android.libraries.navigation.internal.ps.ar) entry3.getKey();
                                bn bnVar7 = arVar2.f32446e;
                                bn bnVar8 = arVar2.f32447f;
                                if (bnVar7 == null) {
                                    ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.geo.mapcore.internal.legacy.vector.gl.drawable.u.f4202a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 1008)).p("segment style entry is null");
                                }
                                int size4 = list5.size();
                                for (int i31 = 0; i31 < size4; i31++) {
                                    ak akVar6 = (ak) list5.get(i31);
                                    if (akVar6.e() >= 2 && bnVar7.k()) {
                                        arrayList31.add(akVar6);
                                        arrayList32.add(bnVar7);
                                        if (bnVar8 == null) {
                                            bnVar8 = bn.f32553a;
                                        }
                                        arrayList33.add(bnVar8);
                                    }
                                }
                                ai aiVarE2 = bnVar7.e(f13);
                                if (aiVarE2 != null && aVar.d(aiVarE2) != 0) {
                                    int i32 = arVar2.f32448g;
                                    int i33 = arVar2.f32449h;
                                    int i34 = arVar2.f32450i;
                                    float f20 = arVar2.f32442a;
                                    int i35 = 0;
                                    bm bmVarF3 = aVar.f(aiVarE2, 0);
                                    if (z7) {
                                        f8 = bmVarF3.f32543d;
                                        f9 = bmVarF3.f32551l;
                                        f10 = bmVarF3.f32552m;
                                        z8 = true;
                                    } else {
                                        z8 = false;
                                        f8 = 0.0f;
                                        f9 = 0.0f;
                                        f10 = 0.0f;
                                    }
                                    float f21 = bmVarF3.f32547h;
                                    Iterator it9 = it8;
                                    while (i35 < arrayList31.size()) {
                                        ak akVar7 = (ak) arrayList31.get(i35);
                                        geometryUtil.addExtrudedRoadsWithNormals(akVar7.f3637b, null, zVar, f21, vVar2, i32, i33, i34, f20, aVar.c((bn) arrayList32.get(i35), (bn) arrayList33.get(i35)), z8, f8, f9, f10, f14, 0, akVar7.f3641f);
                                        i35++;
                                        arrayList31 = arrayList31;
                                        arrayList32 = arrayList32;
                                    }
                                    it8 = it9;
                                }
                            }
                        }
                        vVar = vVar2;
                    }
                    if (vVar.f4419f > 0) {
                        fb fbVarC = vVar.c(true != z7 ? 5 : 4);
                        fbVarC.e(false);
                        fbVar = fbVarC;
                    }
                }
                int i36 = this.f32013h.f4419f;
            } catch (Throwable th2) {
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
        } catch (Throwable th4) {
            throw th4;
        }
        return fbVar;
    }
}

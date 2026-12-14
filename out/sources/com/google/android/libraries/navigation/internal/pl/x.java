package com.google.android.libraries.navigation.internal.pl;

import android.view.animation.AnimationUtils;
import androidx.tracing.Trace;
import com.google.android.libraries.geo.mapcore.api.model.ap;
import com.google.android.libraries.geo.mapcore.api.model.aw;
import com.google.android.libraries.geo.mapcore.api.model.ba;
import com.google.android.libraries.geo.mapcore.api.model.bl;
import com.google.android.libraries.geo.mapcore.renderer.ax;
import com.google.android.libraries.navigation.internal.afb.hf;
import com.google.android.libraries.navigation.internal.afb.hh;
import com.google.android.libraries.navigation.internal.afc.ha;
import com.google.android.libraries.navigation.internal.afc.hc;
import com.google.android.libraries.navigation.internal.ow.dw;
import com.google.android.libraries.navigation.internal.pf.bk;
import com.google.android.libraries.navigation.internal.pf.cr;
import com.google.android.libraries.navigation.internal.pf.cs;
import com.google.android.libraries.navigation.internal.pf.eq;
import com.google.android.libraries.navigation.internal.ps.aq;
import com.google.android.libraries.navigation.internal.ps.bc;
import com.google.android.libraries.navigation.internal.ps.bx;
import com.google.android.libraries.navigation.internal.ps.ca;
import com.google.android.libraries.navigation.internal.xt.at;
import com.google.android.libraries.navigation.internal.xt.au;
import com.google.android.libraries.navigation.internal.ya.ak;
import com.google.android.libraries.navigation.internal.ya.al;
import com.google.android.libraries.navigation.internal.ya.an;
import com.google.android.libraries.navigation.internal.ya.ar;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public class x extends d implements com.google.android.libraries.navigation.internal.po.h, com.google.android.libraries.navigation.internal.nu.ab, eq, n {
    protected final k A;
    public final ax B;
    public final p C;
    public final ScheduledExecutorService D;
    protected final com.google.android.libraries.navigation.internal.pn.d E;
    public final com.google.android.libraries.navigation.internal.qe.k F;
    public final com.google.android.libraries.navigation.internal.kc.b G;
    protected final ba H;
    protected final com.google.android.libraries.navigation.internal.oj.t I;
    public boolean J;
    protected final boolean K;
    protected final com.google.android.libraries.navigation.internal.aei.a L;
    protected final boolean M;
    public volatile dw N;
    protected final com.google.android.libraries.navigation.internal.qb.a O;
    private final an P;
    private final boolean S;
    private final List T;
    private int U;
    private boolean V;
    private final AtomicBoolean W;
    private int X;
    private final com.google.android.libraries.geo.mapcore.api.model.z Y;
    private final float[] Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f32046a;
    private com.google.android.libraries.navigation.internal.ol.d aa;
    private boolean ab;
    private volatile boolean ac;
    private boolean ad;
    private volatile boolean ae;
    private final com.google.android.libraries.navigation.internal.nh.p af;
    private List ag;
    private final Set ah;
    private volatile bk ai;
    private final p aj;
    private final bc ak;
    private volatile boolean al;
    private boolean am;
    private final com.google.android.libraries.navigation.internal.aff.a an;
    private List ao;
    private List ap;
    private final v aq;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f32047b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.acg.an f32048c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final aw f32049d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ca f32050e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final com.google.android.libraries.navigation.internal.ql.f f32051f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.po.j f32052g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected final int f32054i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected boolean f32055j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected final com.google.android.libraries.navigation.internal.mb.b f32056k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f32057l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f32058m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.oo.d f32059n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public volatile boolean f32060o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public volatile boolean f32061p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f32062q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected final boolean f32063r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public volatile boolean f32064s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public volatile boolean f32065t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public volatile boolean f32066u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected final com.google.android.libraries.navigation.internal.oo.f f32067v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f32068w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    final w f32069x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final List f32070y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public volatile boolean f32071z;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f32053h = new ArrayList();
    private final Set Q = new hc();
    private final List R = new ArrayList();

    protected x(ax axVar, com.google.android.libraries.navigation.internal.oj.t tVar, aw awVar, ca caVar, com.google.android.libraries.navigation.internal.qe.k kVar, com.google.android.libraries.navigation.internal.po.j jVar, k kVar2, com.google.android.libraries.navigation.internal.pn.d dVar, com.google.android.libraries.navigation.internal.mb.b bVar, ScheduledExecutorService scheduledExecutorService, com.google.android.libraries.navigation.internal.ql.f fVar, com.google.android.libraries.navigation.internal.oo.f fVar2, bc bcVar, com.google.android.libraries.navigation.internal.kc.b bVar2, int i7, boolean z6, int i8, boolean z7, boolean z8, com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.qb.a aVar2, ba baVar, boolean z9, com.google.android.libraries.navigation.internal.aei.a aVar3, boolean z10, boolean z11, List list, an anVar) {
        com.google.android.libraries.navigation.internal.za.g gVar = com.google.android.libraries.navigation.internal.za.g.f42216a;
        hf hfVar = hh.f19585a;
        new AtomicBoolean(false);
        this.V = false;
        this.W = new AtomicBoolean(false);
        this.X = 0;
        this.Y = new com.google.android.libraries.geo.mapcore.api.model.z();
        this.Z = new float[3];
        this.f32062q = 0L;
        this.ab = false;
        this.f32064s = false;
        this.f32065t = false;
        this.ac = false;
        this.f32066u = false;
        this.ad = false;
        this.f32068w = true;
        this.ae = false;
        this.f32070y = new ArrayList();
        this.af = new com.google.android.libraries.navigation.internal.nh.p(Boolean.FALSE);
        this.ah = new HashSet();
        this.f32071z = true;
        this.J = false;
        this.ao = new ArrayList();
        this.ap = new ArrayList();
        ar.q(axVar);
        this.B = axVar;
        this.I = tVar;
        this.f32049d = awVar;
        this.f32048c = awVar.f3671c;
        this.f32050e = caVar;
        this.F = kVar;
        this.f32052g = jVar;
        this.A = kVar2;
        this.E = dVar;
        this.f32056k = bVar;
        this.D = scheduledExecutorService;
        this.f32051f = fVar;
        this.f32067v = fVar2;
        this.ak = bcVar;
        this.G = bVar2;
        this.f32054i = i7;
        this.S = z6;
        this.f32047b = i8;
        this.f32046a = z7;
        this.f32063r = z8;
        this.an = aVar;
        this.O = aVar2;
        this.H = baVar;
        this.f32069x = new w(new Runnable() { // from class: com.google.android.libraries.navigation.internal.pl.t
            @Override // java.lang.Runnable
            public final void run() {
                this.f32038a.H();
            }
        });
        this.K = z9;
        this.L = aVar3;
        this.M = false;
        this.f32055j = z11;
        this.T = null;
        this.P = anVar;
        this.U = 0;
        this.f32057l = bVar.c();
        this.f32058m = bVar.c();
        aq aqVarF = jVar.f();
        this.C = new p(aqVarF);
        this.aj = new p(aqVarF);
        v vVar = new v(this, jVar);
        this.aq = vVar;
        ar.k(jVar.f32263i == null);
        jVar.f32263i = this;
        kVar.k(vVar);
    }

    private static void K(List list) {
        int size = list.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((com.google.android.libraries.navigation.internal.pq.e) list.get(i7)).s();
        }
        list.clear();
    }

    private final void L(com.google.android.libraries.navigation.internal.pq.e eVar, Set set) {
        if (set.add(eVar)) {
            this.X++;
            eVar.p();
            if (this.f32053h.contains(eVar)) {
                return;
            }
            eVar.t(this.J);
        }
    }

    private final synchronized void M() {
        if (this.f32064s && this.f32055j) {
            this.f32055j = false;
            this.f32060o = true;
            this.B.o();
        }
    }

    private final void N() {
        bk bkVar = this.ai;
        if (bkVar != null) {
            bkVar.l(this);
        }
    }

    private final void O(boolean z6) {
        this.f32064s = z6;
        this.af.c(Boolean.valueOf(J()));
    }

    private final synchronized void P(com.google.android.libraries.navigation.internal.oj.t tVar, com.google.android.libraries.navigation.internal.ol.j jVar) {
        try {
            this.ab = true;
            com.google.android.libraries.navigation.internal.oj.t tVar2 = new com.google.android.libraries.navigation.internal.oj.t(jVar.f30087a, tVar.q(), tVar.p(), tVar.l());
            ArrayList arrayList = new ArrayList();
            com.google.android.libraries.navigation.internal.oo.d dVar = this.f32059n;
            if (dVar != null) {
                dVar.a(tVar2, arrayList);
            }
            if (this.f32068w && this.f32059n != null) {
                int i7 = (!this.ad || this.f32055j) ? 0 : 8;
                com.google.android.libraries.navigation.internal.po.j jVar2 = this.f32052g;
                com.google.android.libraries.geo.mapcore.api.model.z zVarR = tVar2.r();
                bl blVar = tVar2.t().f3724c;
                com.google.android.libraries.navigation.internal.acd.i iVar = (com.google.android.libraries.navigation.internal.acd.i) com.google.android.libraries.navigation.internal.acd.j.f11433a.q();
                int i8 = com.google.android.libraries.navigation.internal.acd.l.f11445e;
                if (!iVar.f15117b.G()) {
                    iVar.x();
                }
                com.google.android.libraries.navigation.internal.acd.j jVar3 = (com.google.android.libraries.navigation.internal.acd.j) iVar.f15117b;
                int i9 = i8 - 1;
                if (i8 == 0) {
                    throw null;
                }
                jVar3.f11436c = i9;
                jVar3.f11435b = 1 | jVar3.f11435b;
                jVar2.w(zVarR, arrayList, null, blVar, i7, true, false, (com.google.android.libraries.navigation.internal.acd.j) iVar.v());
            }
            this.ag = arrayList;
            this.aa = jVar.f30087a;
        } catch (Throwable th) {
            throw th;
        }
    }

    private final synchronized void Q(com.google.android.libraries.navigation.internal.oj.t tVar, boolean z6) {
        try {
            this.ah.clear();
            s(this.ah);
            if (this.f32068w && this.f32059n != null) {
                int i7 = 0;
                if (this.ad && !this.f32055j) {
                    i7 = true != z6 ? 8 : 4;
                }
                int i8 = i7;
                com.google.android.libraries.navigation.internal.po.j jVar = this.f32052g;
                com.google.android.libraries.geo.mapcore.api.model.z zVarR = tVar.r();
                List list = this.f32070y;
                Set set = this.ah;
                ap apVar = tVar.t().f3724c.f3728a;
                jVar.w(zVarR, list, set, new bl(new ap(com.google.android.libraries.geo.mapcore.api.model.z.v(apVar.f3650a), com.google.android.libraries.geo.mapcore.api.model.z.v(apVar.f3651b))), i8, false, false, com.google.android.libraries.navigation.internal.qk.b.a());
                if (this.f32048c == com.google.android.libraries.navigation.internal.acg.an.GMM_VECTOR_BASE && this.V && !this.W.get()) {
                    this.A.g();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private final synchronized boolean R(com.google.android.libraries.navigation.internal.oj.t tVar, Set set) {
        boolean z6;
        boolean zQ;
        try {
            ar.k(set.isEmpty());
            tVar.y(this.Y);
            ax axVar = this.B;
            long jC = this.f32056k.c();
            axVar.p(this.E.f32196d);
            com.google.android.libraries.geo.mapcore.api.model.z zVar = this.Y;
            List list = this.ag;
            boolean z7 = true;
            if (list == null || list.isEmpty() || this.f32070y.isEmpty() || ((bx) this.f32070y.get(0)).f32585a < ((bx) list.get(0)).f32585a - 2) {
                z6 = false;
            } else {
                q(list, 0, zVar, jC, set);
                O(this.U == list.size());
                z6 = true;
            }
            zQ = q(this.f32070y, this.f32054i, zVar, jC, set);
            if (!z6) {
                if (this.U != this.f32070y.size()) {
                    z7 = false;
                }
                O(z7);
            }
        } catch (Throwable th) {
            throw th;
        }
        return zQ;
    }

    private final synchronized boolean S(com.google.android.libraries.navigation.internal.oj.t tVar, int i7, int i8) {
        tVar.c(this.Z);
        float[] fArr = this.Z;
        float f7 = fArr[0];
        float f8 = fArr[1];
        return ((double) (((f7 * f7) / ((float) (i7 * i7))) + ((f8 * f8) / ((float) (i8 * i8))))) < 9.0d && ((double) Math.abs(fArr[2])) < 4.0d;
    }

    private static void r(Collection collection) {
        ha haVar = new ha((hc) collection);
        while (haVar.hasNext()) {
            ((com.google.android.libraries.navigation.internal.pq.e) haVar.next()).s();
        }
        collection.clear();
    }

    public final synchronized void A() {
        try {
            com.google.android.libraries.navigation.internal.qe.k kVar = this.F;
            if ((kVar instanceof com.google.android.libraries.navigation.internal.qd.aa) && ((com.google.android.libraries.navigation.internal.qd.aa) kVar).w()) {
                v();
            }
            this.f32066u = this.H.o(this.f32048c);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.po.h
    public final void B() {
        if (this.f32061p) {
            return;
        }
        this.f32061p = true;
        this.D.schedule(new Runnable() { // from class: com.google.android.libraries.navigation.internal.pl.r
            @Override // java.lang.Runnable
            public final void run() {
                x xVar = this.f32036a;
                xVar.f32060o = true;
                xVar.f32061p = false;
                xVar.B.o();
            }
        }, 500L, TimeUnit.MILLISECONDS);
    }

    public final void C(boolean z6) {
        this.f32052g.f32264j = z6;
        if (z6) {
            y();
        }
    }

    protected synchronized void D(com.google.android.libraries.navigation.internal.oj.t tVar, Set set) {
        boolean z6;
        com.google.android.libraries.navigation.internal.xv.a aVarB = com.google.android.libraries.navigation.internal.xv.d.b("TileOverlay.updateCamera() - overlay ", com.google.android.libraries.navigation.internal.wo.b.e(this.f32048c));
        try {
            ar.k(set.isEmpty());
            ar.q(this.f32059n);
            this.f32065t = true;
            long jA = this.f32059n.a(tVar, this.f32070y);
            boolean z7 = (this.f32062q == jA || this.f32070y.isEmpty()) ? false : true;
            if (this.f32048c == com.google.android.libraries.navigation.internal.acg.an.GMM_VECTOR_BASE) {
                this.A.q(jA);
            }
            boolean zU = this.f32052g.u();
            if (tVar.f()) {
                com.google.android.libraries.navigation.internal.ol.j jVar = tVar.f30018e;
                boolean z8 = jVar != null;
                if (this.ab && !z8) {
                    this.ab = false;
                    this.ag = null;
                }
                if (!zU) {
                    z6 = false;
                } else if (z8) {
                    P(tVar, jVar);
                } else {
                    z6 = true;
                }
                if (z8 && !jVar.f30087a.equals(this.aa) && jVar.f30088b - AnimationUtils.currentAnimationTimeMillis() >= 1000) {
                    P(tVar, jVar);
                } else if ((z6 || this.f32060o) && !z8) {
                    Q(tVar, true);
                    this.f32062q = jA;
                } else if (!this.ab && this.f32071z && z7 && S(tVar, tVar.q(), tVar.p())) {
                    Q(tVar, true);
                    this.f32062q = jA;
                }
            } else {
                if (z7 || this.f32060o || zU) {
                    Q(tVar, false);
                    this.f32062q = jA;
                }
                this.ab = false;
                this.ag = null;
            }
            this.f32060o = false;
            this.ac = R(tVar, set);
            M();
            aVarB.close();
        } catch (Throwable th) {
            try {
                aVarB.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    public final synchronized void E(com.google.android.libraries.navigation.internal.nu.v vVar) {
        if (this.f32052g.x(vVar)) {
            y();
        }
    }

    public final void F() {
        this.C.a();
        I();
    }

    public final void G(aq aqVar) {
        this.C.b(aqVar);
        I();
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0517 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [com.google.android.libraries.navigation.internal.oj.t] */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.google.android.libraries.navigation.internal.oj.t] */
    /* JADX WARN: Type inference failed for: r0v59 */
    /* JADX WARN: Type inference failed for: r0v63 */
    /* JADX WARN: Type inference failed for: r13v15, types: [com.google.android.libraries.navigation.internal.pq.d, com.google.android.libraries.navigation.internal.pq.e, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [com.google.android.libraries.navigation.internal.xt.ah] */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v15, types: [com.google.android.libraries.navigation.internal.acg.an] */
    /* JADX WARN: Type inference failed for: r15v16 */
    /* JADX WARN: Type inference failed for: r15v19, types: [float] */
    /* JADX WARN: Type inference failed for: r15v20 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v9, types: [com.google.android.libraries.navigation.internal.xt.ah] */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1, types: [com.google.android.libraries.navigation.internal.xt.ah] */
    /* JADX WARN: Type inference failed for: r17v15 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r17v6, types: [com.google.android.libraries.navigation.internal.xt.ah] */
    /* JADX WARN: Type inference failed for: r17v7 */
    /* JADX WARN: Type inference failed for: r17v8 */
    /* JADX WARN: Type inference failed for: r17v9 */
    /* JADX WARN: Type inference failed for: r18v6 */
    /* JADX WARN: Type inference failed for: r21v0, types: [com.google.android.libraries.navigation.internal.pl.n, com.google.android.libraries.navigation.internal.pl.x] */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.google.android.libraries.navigation.internal.xt.ah] */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v2, types: [com.google.android.libraries.navigation.internal.xv.a] */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:347:? -> B:204:0x036c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void H() {
        /*
            Method dump skipped, instruction units count: 1330
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.libraries.navigation.internal.pl.x.H():void");
    }

    public final void I() {
        if (this.ae) {
            this.B.o();
        }
    }

    public final boolean J() {
        return this.f32064s && this.am;
    }

    @Override // com.google.android.libraries.navigation.internal.po.h
    public final void V(com.google.android.libraries.navigation.internal.pq.e eVar) {
        if (eVar != null && this.ae) {
            if (!this.f32065t) {
                synchronized (this.R) {
                    eVar.p();
                    this.R.add(eVar);
                }
                N();
            }
            this.B.o();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.nu.ab
    public final void W() {
        if (this.ac && this.f32048c == com.google.android.libraries.navigation.internal.acg.an.GMM_VECTOR_BASE) {
            this.A.h();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.pl.d, com.google.android.libraries.navigation.internal.pf.cs
    public final void Y(cr crVar) {
        if (this.f32063r) {
            synchronized (this.R) {
                try {
                    for (com.google.android.libraries.navigation.internal.pq.d dVar : this.R) {
                        if (dVar != null && (dVar.A() || !this.f32065t)) {
                            if (dVar instanceof cs) {
                                ((cs) dVar).Y(crVar);
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.pl.d, com.google.android.libraries.navigation.internal.pf.cs
    public final com.google.android.libraries.navigation.internal.acg.an Z() {
        return this.f32048c;
    }

    @Override // com.google.android.libraries.navigation.internal.pl.d, com.google.android.libraries.navigation.internal.pf.cs
    public final void aa(bk bkVar) {
        this.ai = bkVar;
        bkVar.d(this);
    }

    @Override // com.google.android.libraries.navigation.internal.pl.d, com.google.android.libraries.navigation.internal.pf.cs
    public final void d(bk bkVar) {
        bkVar.n(this);
    }

    @Override // com.google.android.libraries.navigation.internal.pl.n
    public final void e(bx bxVar) {
        com.google.android.libraries.navigation.internal.pq.f fVarT = t();
        if (fVarT == null || this.E.b(fVarT, bxVar, false) == null) {
            return;
        }
        this.f32052g.o(bxVar);
    }

    @Override // com.google.android.libraries.navigation.internal.pf.eq
    public final boolean f() {
        return (this.f32066u || this.f32064s) ? false : true;
    }

    public x g(ca caVar, com.google.android.libraries.navigation.internal.qe.k kVar) {
        com.google.android.libraries.navigation.internal.po.j jVarC = this.f32052g.c(caVar, kVar);
        an anVar = this.P;
        boolean z6 = this.f32055j;
        return new x(this.B, this.I, this.f32049d, caVar, kVar, jVarC, this.A, this.E, this.f32056k, this.D, this.f32051f, this.f32067v, this.ak, this.G, this.f32054i, this.S, this.f32047b, this.f32046a, this.f32063r, this.an, this.O, this.H, this.K, this.L, false, z6, null, anVar);
    }

    public void h() {
    }

    public void i() {
    }

    @Override // com.google.android.libraries.navigation.internal.pl.d
    public void k() {
        this.ae = true;
        boolean zD = at.d(au.I_HAVE_PERMISSION_TO_USE_RESTRICTED_APIS);
        w wVar = this.f32069x;
        Runnable eVar = wVar.f32045b;
        if (zD) {
            eVar = new com.google.android.libraries.navigation.internal.xw.e(eVar);
        }
        wVar.f32044a = eVar;
        x();
        i();
        this.al = false;
        ax axVar = this.B;
        axVar.f4552h.add(this.f32069x);
        this.B.o();
    }

    @Override // com.google.android.libraries.navigation.internal.pl.d
    public void l() {
        this.ae = false;
        w wVar = this.f32069x;
        wVar.f32044a = wVar.f32045b;
        this.f32052g.i();
        this.f32052g.j();
        this.f32052g.u();
        h();
        this.al = true;
        y();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    @Override // com.google.android.libraries.navigation.internal.pl.d
    public void m(com.google.android.libraries.navigation.internal.pz.f fVar, boolean z6) {
        if (n(fVar)) {
            com.google.android.libraries.navigation.internal.po.j jVar = this.f32052g;
            com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("setDrawMode");
            try {
                if (!jVar.f32256b.g(fVar)) {
                    jVar.i();
                    synchronized (jVar) {
                        try {
                            jVar.n();
                            com.google.android.libraries.navigation.internal.pz.f fVar2 = jVar.f32256b;
                            boolean z7 = true;
                            if (fVar2.c().equals(fVar.c()) && fVar2.a() == fVar.a()) {
                                z7 = false;
                            }
                            jVar.f32256b = fVar;
                            if (z7) {
                                jVar.t();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (dVarB != null) {
                        Trace.endSection();
                    }
                } else if (dVarB != null) {
                    Trace.endSection();
                }
                if (!this.f32065t) {
                    this.f32052g.u();
                }
                this.B.o();
            } catch (Throwable th2) {
                if (dVarB != null) {
                    try {
                        Trace.endSection();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.pl.d
    public final boolean n(com.google.android.libraries.navigation.internal.pz.f fVar) {
        return !u().g(fVar);
    }

    protected com.google.android.libraries.navigation.internal.pq.e o(bx bxVar, long j7, com.google.android.libraries.navigation.internal.pq.f fVar) {
        return this.f32052g.d(bxVar, j7, fVar);
    }

    protected void p(com.google.android.libraries.navigation.internal.oo.d dVar) {
        this.f32059n = dVar;
        this.f32052g.f32255a = dVar;
    }

    protected boolean q(List list, int i7, com.google.android.libraries.geo.mapcore.api.model.z zVar, long j7, Set set) {
        boolean z6;
        bx bxVarC;
        int i8 = 0;
        this.U = 0;
        this.ao.clear();
        this.ap.clear();
        synchronized (this.E) {
            try {
                com.google.android.libraries.navigation.internal.pq.f fVarT = t();
                int i9 = 1;
                List list2 = list;
                int i10 = 0;
                z6 = true;
                while (i10 <= i7) {
                    int size = list2.size();
                    int i11 = i8;
                    while (i11 < size) {
                        bx bxVar = (bx) list2.get(i11);
                        com.google.android.libraries.navigation.internal.pq.e eVarO = o(bxVar, j7, fVarT);
                        if (eVarO != null) {
                            L(eVarO, set);
                            eVarO.s();
                            if (i10 == 0) {
                                this.U += i9;
                            }
                        } else {
                            com.google.android.libraries.navigation.internal.oo.d dVar = this.f32059n;
                            if (dVar != null) {
                                List listD = dVar.d(bxVar, zVar);
                                int size2 = listD.size();
                                ArrayList arrayList = new ArrayList();
                                boolean z7 = z6;
                                if (size2 == 4) {
                                    int size3 = listD.size();
                                    int i12 = 0;
                                    while (true) {
                                        if (i12 < size3) {
                                            List list3 = listD;
                                            com.google.android.libraries.navigation.internal.pq.e eVarO2 = o((bx) listD.get(i12), j7, fVarT);
                                            if (eVarO2 != null) {
                                                arrayList.add(eVarO2);
                                                i12++;
                                                listD = list3;
                                            } else if (i10 != i7 || (bxVarC = this.f32059n.c(bxVar, zVar)) == null) {
                                                z6 = false;
                                            } else if (!this.ao.contains(bxVarC)) {
                                                this.ao.add(bxVarC);
                                            }
                                        } else {
                                            int size4 = arrayList.size();
                                            for (int i13 = 0; i13 < size4; i13++) {
                                                L((com.google.android.libraries.navigation.internal.pq.e) arrayList.get(i13), set);
                                            }
                                        }
                                        z6 = z7;
                                    }
                                } else {
                                    if (i10 != i7) {
                                    }
                                    z6 = false;
                                }
                                K(arrayList);
                            } else {
                                z6 = false;
                            }
                        }
                        i11++;
                        list2 = list2;
                        i9 = 1;
                    }
                    boolean z8 = z6;
                    if (i10 == i7 || this.ao.isEmpty()) {
                        z6 = z8;
                        break;
                    }
                    list2 = this.ao;
                    List list4 = this.ap;
                    this.ao = list4;
                    this.ap = list2;
                    list4.clear();
                    i10++;
                    z6 = z8;
                    i8 = 0;
                    i9 = 1;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (this.S && this.f32059n != null && i7 > 0) {
            hc hcVar = (hc) set;
            hc hcVar2 = new hc(hcVar.f19935g);
            ha haVar = new ha(hcVar);
            while (haVar.hasNext()) {
                hcVar2.add(((com.google.android.libraries.navigation.internal.pq.d) haVar.next()).a());
            }
            ha haVar2 = new ha(hcVar);
            while (haVar2.hasNext()) {
                com.google.android.libraries.navigation.internal.pq.e eVar = (com.google.android.libraries.navigation.internal.pq.e) haVar2.next();
                bx bxVarC2 = this.f32059n.c(eVar.a(), zVar);
                for (int i14 = 0; i14 < i7 && bxVarC2 != null; i14++) {
                    if (hcVar2.contains(bxVarC2)) {
                        haVar2.remove();
                        eVar.s();
                        break;
                    }
                    bxVarC2 = this.f32059n.c(bxVarC2, zVar);
                }
            }
        }
        if (this.G != null && this.f32048c.equals(com.google.android.libraries.navigation.internal.acg.an.GMM_VECTOR_BASE)) {
            com.google.android.libraries.navigation.internal.kd.ac acVar = (com.google.android.libraries.navigation.internal.kd.ac) this.G.a(com.google.android.libraries.navigation.internal.kd.q.f27566s);
            ha haVar3 = new ha((hc) set);
            int i15 = Integer.MAX_VALUE;
            while (haVar3.hasNext()) {
                int iH = ((com.google.android.libraries.navigation.internal.pq.d) haVar3.next()).h();
                if (i15 == Integer.MAX_VALUE) {
                    i15 = iH;
                } else if (i15 != iH) {
                    if (!acVar.d()) {
                        acVar.b();
                    }
                }
            }
            if (acVar.d()) {
                acVar.c();
            }
        }
        return z6;
    }

    protected void s(Set set) {
    }

    public final com.google.android.libraries.navigation.internal.pq.f t() {
        return this.f32052g.e();
    }

    public final String toString() {
        ak akVarB = al.b(this);
        akVarB.g("paintTileType", this.f32048c);
        akVarB.g("drawMode", u());
        akVarB.g("fetcher", this.f32052g);
        return akVarB.e("allowMultiZoom", this.f32046a).c("tileSize", 256).e("isContributingLabels", this.f32063r).c("maxTileSize", this.f32047b).toString();
    }

    public final com.google.android.libraries.navigation.internal.pz.f u() {
        return this.f32052g.f32256b;
    }

    public final synchronized void v() {
        this.f32052g.j();
        y();
    }

    public final void w(boolean z6) {
        this.f32068w = z6;
        this.f32060o = z6;
    }

    protected final void x() {
        if (this.f32059n == null) {
            p(this.f32067v.a(this.f32048c, this.f32047b, this.f32046a, this.P));
        }
    }

    public final void y() {
        this.f32060o = true;
        this.f32064s = false;
        this.af.c(Boolean.valueOf(J()));
        this.B.o();
    }

    public final synchronized void z() {
        this.ad = true;
        this.f32060o = true;
    }
}

package com.google.android.libraries.navigation.internal.pf;

import android.content.res.Resources;
import com.google.android.libraries.geo.mapcore.renderer.LabelRenderer;
import com.google.android.libraries.navigation.internal.yc.fu;
import com.google.android.libraries.navigation.internal.yc.go;
import com.google.android.libraries.navigation.internal.yc.lx;

/* JADX INFO: loaded from: classes4.dex */
public class ah extends al {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f31324p = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.pf.ah");
    private float B;
    private com.google.android.libraries.navigation.internal.nu.l C;
    private com.google.android.libraries.geo.mapcore.renderer.eo D;
    private com.google.android.libraries.navigation.internal.ph.a E;
    private com.google.android.libraries.navigation.internal.pm.b F;
    private com.google.android.libraries.navigation.internal.pk.g G;
    private float H;
    private Resources I;
    private com.google.android.libraries.navigation.internal.qi.g J;
    private ej K;
    private ab O;
    private ab P;
    private ae Q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.pg.a f31325a;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.nu.n f31328s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f31329t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.ps.ai f31330u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f31331v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private ar f31332w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private ar f31333x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f31335z;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.pi.a f31326q = new com.google.android.libraries.navigation.internal.pi.a(0.0f, 0.0f, 0.0f, 0.0f);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private volatile float f31327r = 0.0f;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final com.google.android.libraries.geo.mapcore.api.model.z f31334y = new com.google.android.libraries.geo.mapcore.api.model.z();
    private com.google.android.libraries.navigation.internal.ace.b A = com.google.android.libraries.navigation.internal.ace.b.BOTTOM_LEFT;
    private final com.google.android.libraries.navigation.internal.nu.m L = new com.google.android.libraries.navigation.internal.nu.m();
    private final com.google.android.libraries.geo.mapcore.api.model.bg M = new com.google.android.libraries.geo.mapcore.api.model.bg();
    private final com.google.android.libraries.geo.mapcore.api.model.bg N = new com.google.android.libraries.geo.mapcore.api.model.bg();

    public ah() {
        ab abVar = ab.CENTERED;
        this.O = abVar;
        this.P = abVar;
    }

    private final float M() {
        ar arVar = this.f31332w;
        if (arVar != null) {
            return arVar.a();
        }
        return 0.0f;
    }

    private final float N() {
        ar arVar = this.f31332w;
        if (arVar != null) {
            return arVar.c();
        }
        return 0.0f;
    }

    private final float O() {
        ar arVar = this.f31333x;
        if (arVar != null) {
            return arVar.a();
        }
        return 0.0f;
    }

    private final float P() {
        ar arVar = this.f31333x;
        if (arVar != null) {
            return arVar.c();
        }
        return 0.0f;
    }

    private final void Q(com.google.android.libraries.geo.mapcore.api.model.z zVar) {
        this.f31334y.U(zVar);
        this.f31335z = true;
    }

    private final void R() {
        this.M.p(this.O.a(N(), P()), this.P.a(M(), O()));
        if (this.f31333x != null) {
            this.N.p(this.O.b(N(), P()), this.P.b(M(), O()));
        }
    }

    private final boolean S() {
        com.google.android.libraries.navigation.internal.ps.bt btVar = this.f31330u.f32391s;
        if (btVar == null) {
            return false;
        }
        return ((com.google.android.libraries.navigation.internal.ps.m) btVar).f32743m.contains(this.A);
    }

    private final boolean T() {
        com.google.android.libraries.navigation.internal.pg.a aVar = this.f31325a;
        if (aVar != null) {
            if (aVar.f31875c == c() && this.f31325a.f31876d == b()) {
                return false;
            }
        }
        float fC = c();
        float fB = b();
        ar arVar = this.f31332w;
        this.f31325a = new com.google.android.libraries.navigation.internal.pg.a(fC, fB, arVar != null ? arVar.f31381g : 0.0f, arVar != null ? arVar.f31382h : 0.0f, this.A, this.f31330u, this.H, true);
        return true;
    }

    private final boolean U() {
        ar arVar = this.f31332w;
        if (arVar != null && !arVar.l()) {
            return false;
        }
        ar arVar2 = this.f31333x;
        if ((arVar2 != null && !arVar2.l()) || this.f31325a == null) {
            return false;
        }
        com.google.android.libraries.geo.mapcore.renderer.eo eoVar = this.D;
        if (eoVar != null) {
            eoVar.c();
            this.D = null;
        }
        com.google.android.libraries.navigation.internal.pg.a aVar = this.f31325a;
        com.google.android.libraries.navigation.internal.ya.ar.q(aVar);
        com.google.android.libraries.geo.mapcore.renderer.eq eqVarJ = new com.google.android.libraries.navigation.internal.pk.d(aVar, this.E, this.I).j();
        if (eqVarJ == null) {
            return true;
        }
        this.D = eqVarJ.b(0);
        return true;
    }

    final float b() {
        ab abVar = ab.SECONDARY_FIRST;
        int iOrdinal = this.P.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3) {
                return Math.max(M(), O());
            }
            if (iOrdinal != 4) {
                ((com.google.android.libraries.navigation.internal.ye.h) f31324p.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(876)).s("Unsupported secondary label vertical alignment: %s", this.P);
                return Math.max(M(), O());
            }
        }
        return M() + O();
    }

    final float c() {
        ab abVar = ab.SECONDARY_FIRST;
        int iOrdinal = this.O.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3) {
                return Math.max(N(), P());
            }
            if (iOrdinal != 4) {
                ((com.google.android.libraries.navigation.internal.ye.h) f31324p.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(877)).s("Unsupported secondary label horizontal alignment: %s", this.O);
                return N() + P();
            }
        }
        return N() + P();
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ai
    public final float d() {
        return this.f31327r;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.al, com.google.android.libraries.navigation.internal.pf.ai
    public final com.google.android.libraries.navigation.internal.nu.o e() {
        return this.f31328s;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ai
    public final com.google.android.libraries.navigation.internal.pi.b f() {
        return this.f31326q.c();
    }

    @Override // com.google.android.libraries.navigation.internal.pf.al, com.google.android.libraries.navigation.internal.pf.ai
    public final /* bridge */ /* synthetic */ com.google.android.libraries.navigation.internal.pi.b g() {
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.al, com.google.android.libraries.navigation.internal.pf.ai
    public final /* bridge */ /* synthetic */ com.google.android.libraries.navigation.internal.pi.b h() {
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ai
    public final void i(cu cuVar, com.google.android.libraries.navigation.internal.oj.t tVar) {
    }

    @Override // com.google.android.libraries.navigation.internal.pf.al
    protected final void j() {
        this.f31330u = null;
        this.f31331v = true;
        ar arVar = this.f31332w;
        if (arVar != null) {
            arVar.h();
            this.f31332w = null;
        }
        ar arVar2 = this.f31333x;
        if (arVar2 != null) {
            arVar2.h();
            this.f31333x = null;
        }
        com.google.android.libraries.geo.mapcore.renderer.eo eoVar = this.D;
        if (eoVar != null) {
            eoVar.c();
            this.D = null;
        }
        this.f31329t = false;
        this.f31325a = null;
        this.f31328s = null;
        this.f31327r = 0.0f;
        super.j();
    }

    @Override // com.google.android.libraries.navigation.internal.pf.al, com.google.android.libraries.navigation.internal.pf.ai
    public final void k() {
        this.f31339b.acquireUninterruptibly();
        try {
            if (this.f31331v && U()) {
                this.f31331v = false;
            }
        } finally {
            this.f31339b.release();
        }
    }

    public final void l(com.google.android.libraries.navigation.internal.nu.l lVar) {
        this.f31339b.acquireUninterruptibly();
        try {
            this.C = lVar;
        } finally {
            this.f31339b.release();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.pf.al, com.google.android.libraries.navigation.internal.pf.ai
    public final /* bridge */ /* synthetic */ void m(boolean z6) {
    }

    @Override // com.google.android.libraries.navigation.internal.pf.al, com.google.android.libraries.navigation.internal.pf.ai
    public final /* bridge */ /* synthetic */ void n(boolean z6) {
    }

    @Override // com.google.android.libraries.navigation.internal.pf.al, com.google.android.libraries.navigation.internal.pf.ai
    public final /* bridge */ /* synthetic */ void o(ai aiVar) {
    }

    @Override // com.google.android.libraries.navigation.internal.pf.al, com.google.android.libraries.navigation.internal.pf.ai
    public final /* bridge */ /* synthetic */ boolean p() {
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.al, com.google.android.libraries.navigation.internal.pz.ao
    public final boolean q() {
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.al, com.google.android.libraries.navigation.internal.pf.ai
    public final boolean r() {
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ai
    public final boolean s(cu cuVar, com.google.android.libraries.navigation.internal.oj.t tVar, LabelRenderer labelRenderer) {
        com.google.android.libraries.navigation.internal.pg.a aVar;
        boolean z6 = false;
        if (!this.f31339b.tryAcquire()) {
            return false;
        }
        try {
            if (this.f31335z && tVar.u().f30062k >= ((b) this.f31340c).f31454g - 1.0f) {
                float[] fArr = cuVar.f31665i;
                com.google.android.libraries.navigation.internal.nu.l lVar = this.C;
                if (lVar != null) {
                    com.google.android.libraries.navigation.internal.nu.m mVar = this.L;
                    mVar.b(((com.google.android.libraries.navigation.internal.ea.ac) lVar).f23504a);
                    mVar.f29521b = com.google.android.libraries.navigation.internal.ace.b.BOTTOM;
                    Q(this.L.f29520a);
                    com.google.android.libraries.navigation.internal.oj.j.m(tVar, this.f31334y, fArr);
                    com.google.android.libraries.navigation.internal.ace.b bVar = this.A;
                    com.google.android.libraries.navigation.internal.ace.b bVar2 = this.L.f29521b;
                    if (bVar != bVar2) {
                        this.A = bVar2;
                        if (S() && (aVar = this.f31325a) != null) {
                            aVar.b(this.A);
                        }
                        this.f31331v = true;
                    }
                } else {
                    com.google.android.libraries.navigation.internal.oj.j.m(tVar, this.f31334y, fArr);
                }
                if (!this.f31331v) {
                    com.google.android.libraries.navigation.internal.nu.u uVar = this.f31328s;
                    if (uVar != null) {
                        float f7 = fArr[0];
                        float f8 = fArr[1];
                        com.google.android.libraries.navigation.internal.ace.ed edVarF = ((com.google.android.libraries.navigation.internal.ow.ah) uVar).r();
                        com.google.android.libraries.navigation.internal.adh.bh bhVarS = com.google.android.libraries.navigation.internal.adh.bi.s(com.google.android.libraries.navigation.internal.acj.k.f13000b);
                        edVarF.h(bhVarS);
                        Object objK = edVarF.A.k(bhVarS.f15126d);
                        com.google.android.libraries.navigation.internal.nw.f.a(f7, f8, ((com.google.android.libraries.navigation.internal.acj.f) (objK == null ? bhVarS.f15124b : bhVarS.c(objK))).f12989c, this.A, fArr);
                    }
                    float f9 = fArr[0];
                    float f10 = fArr[1];
                    com.google.android.libraries.navigation.internal.pg.a aVar2 = this.f31325a;
                    com.google.android.libraries.navigation.internal.ya.ar.q(aVar2);
                    aVar2.f(f9, f10, this.B, cuVar.f31657a);
                    aVar2.e(f9, f10, this.B, aVar2.f31877e, aVar2.f31880h, cuVar.f31658b);
                    aVar2.d(f9, f10, this.f31326q);
                    R();
                    com.google.android.libraries.geo.mapcore.api.model.bg bgVar = cuVar.f31657a;
                    com.google.android.libraries.geo.mapcore.api.model.bg bgVar2 = cuVar.f31659c;
                    com.google.android.libraries.geo.mapcore.api.model.bg bgVar3 = cuVar.f31660d;
                    float f11 = bgVar.f3713b;
                    com.google.android.libraries.geo.mapcore.api.model.bg bgVar4 = this.M;
                    bgVar2.p(f11 + bgVar4.f3713b, bgVar.f3714c + bgVar4.f3714c);
                    float f12 = bgVar.f3713b;
                    com.google.android.libraries.geo.mapcore.api.model.bg bgVar5 = this.N;
                    bgVar3.p(f12 + bgVar5.f3713b, bgVar.f3714c + bgVar5.f3714c);
                    com.google.android.libraries.geo.mapcore.renderer.eo eoVar = this.D;
                    if (eoVar != null) {
                        com.google.android.libraries.geo.mapcore.renderer.ag agVar = this.f31342e;
                        com.google.android.libraries.geo.mapcore.api.model.bg bgVar6 = cuVar.f31658b;
                        float f13 = bgVar6.f3713b;
                        float f14 = bgVar6.f3714c;
                        float f15 = eoVar.f4996d;
                        float f16 = eoVar.f5000h;
                        float f17 = this.B;
                        float f18 = eoVar.f4997e;
                        labelRenderer.f(eoVar, agVar, f13, f14, f15 * f16 * f17, f16 * f18 * f17, eoVar.f4994b, eoVar.f4995c, f15, f18, this.f31345h);
                        ar arVar = this.f31332w;
                        if (arVar != null) {
                            com.google.android.libraries.geo.mapcore.api.model.bg bgVar7 = cuVar.f31659c;
                            arVar.t(cuVar, labelRenderer, bgVar7.f3713b, bgVar7.f3714c, this.B, this.f31345h, this.f31342e);
                        }
                        ar arVar2 = this.f31333x;
                        if (arVar2 != null) {
                            com.google.android.libraries.geo.mapcore.api.model.bg bgVar8 = cuVar.f31660d;
                            arVar2.t(cuVar, labelRenderer, bgVar8.f3713b, bgVar8.f3714c, this.B, this.f31345h, this.f31342e);
                        }
                        z6 = true;
                    }
                    ar arVar3 = this.f31332w;
                    this.f31327r = arVar3 != null ? arVar3.b() : 0.0f;
                }
            } else {
                z6 = true;
            }
            return z6;
        } finally {
            this.f31339b.release();
        }
    }

    public final boolean t() {
        com.google.android.libraries.navigation.internal.ace.dt dtVar;
        this.f31339b.acquireUninterruptibly();
        try {
            if (this.f31329t) {
                return true;
            }
            ej ejVar = this.f31340c;
            com.google.android.libraries.navigation.internal.ace.dt dtVar2 = ((b) ejVar).f31448a.f11869c;
            if (dtVar2 == null) {
                dtVar2 = com.google.android.libraries.navigation.internal.ace.dt.f11815a;
            }
            com.google.android.libraries.navigation.internal.ace.ed edVar = ((b) ejVar).f31448a;
            if ((edVar.f11868b & 2) != 0) {
                com.google.android.libraries.navigation.internal.ace.dt dtVar3 = edVar.f11870d;
                if (dtVar3 == null) {
                    dtVar3 = com.google.android.libraries.navigation.internal.ace.dt.f11815a;
                }
                dtVar = dtVar3;
            } else {
                dtVar = null;
            }
            ej ejVar2 = this.K;
            if (ejVar2 != null) {
                ejVar = ejVar2;
            }
            ar arVarE = ar.e(dtVar2, ejVar, this.I, this.E, this.F, this.G, this.J, this.f31343f);
            ar arVarE2 = ar.e(dtVar, ejVar, this.I, this.E, this.F, this.G, this.J, this.f31343f);
            this.f31329t = arVarE != null && (dtVar == null || arVarE2 != null);
            ar arVar = this.f31332w;
            if (arVar != null) {
                arVar.h();
            }
            this.f31332w = arVarE;
            ar arVar2 = this.f31333x;
            if (arVar2 != null) {
                arVar2.h();
            }
            this.f31333x = arVarE2;
            this.f31331v = true;
            if (this.f31329t && S()) {
                T();
                if (U()) {
                    this.f31331v = false;
                }
            }
            if (this.f31329t) {
                this.K = null;
            }
            return this.f31329t;
        } finally {
            this.f31339b.release();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ai
    public final boolean u(cu cuVar, com.google.android.libraries.navigation.internal.oj.t tVar) {
        boolean z6 = false;
        if (!t()) {
            return false;
        }
        this.f31339b.acquireUninterruptibly();
        try {
            if (S()) {
                boolean z7 = this.f31335z;
                float[] fArr = cuVar.f31665i;
                if (z7) {
                    com.google.android.libraries.navigation.internal.oj.j.m(tVar, this.f31334y, fArr);
                } else {
                    fArr[0] = 0.0f;
                    fArr[1] = 0.0f;
                }
                if (T()) {
                    this.f31331v = true;
                }
                com.google.android.libraries.navigation.internal.pg.a aVar = this.f31325a;
                if (aVar != null) {
                    com.google.android.libraries.navigation.internal.nu.u uVar = this.f31328s;
                    if (uVar != null) {
                        float f7 = fArr[0];
                        float f8 = fArr[1];
                        com.google.android.libraries.navigation.internal.ace.ed edVarF = ((com.google.android.libraries.navigation.internal.ow.ah) uVar).r();
                        com.google.android.libraries.navigation.internal.adh.bh bhVarS = com.google.android.libraries.navigation.internal.adh.bi.s(com.google.android.libraries.navigation.internal.acj.k.f13000b);
                        edVarF.h(bhVarS);
                        Object objK = edVarF.A.k(bhVarS.f15126d);
                        com.google.android.libraries.navigation.internal.nw.f.a(f7, f8, ((com.google.android.libraries.navigation.internal.acj.f) (objK == null ? bhVarS.f15124b : bhVarS.c(objK))).f12989c, this.A, fArr);
                    }
                    aVar.d(fArr[0], fArr[1], this.f31326q);
                    R();
                }
                z6 = true;
            }
            return z6;
        } finally {
            this.f31339b.release();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.pf.al, com.google.android.libraries.navigation.internal.pf.ai
    public final /* bridge */ /* synthetic */ long v(int i7) {
        return 0L;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.al, com.google.android.libraries.navigation.internal.pz.ao
    public final int w(com.google.android.libraries.navigation.internal.pz.x xVar, boolean z6, com.google.android.libraries.geo.mapcore.api.model.z zVar) {
        com.google.android.libraries.navigation.internal.nu.n nVar = this.f31328s;
        if (nVar != null && !nVar.ar()) {
            return 1;
        }
        this.f31339b.acquireUninterruptibly();
        try {
            zVar.U(this.f31334y);
            com.google.android.libraries.navigation.internal.pi.a aVar = this.f31326q;
            com.google.android.libraries.geo.mapcore.api.model.bg bgVar = aVar.f31903e;
            return xVar.a(bgVar.f3713b, bgVar.f3714c, 0.0d, aVar.b(), aVar.a()) ? 2 : 1;
        } finally {
            this.f31339b.release();
        }
    }

    public final void x(ej ejVar, int i7, float f7, com.google.android.libraries.navigation.internal.pk.g gVar, com.google.android.libraries.navigation.internal.pm.b bVar, com.google.android.libraries.navigation.internal.ph.a aVar, com.google.android.libraries.navigation.internal.qi.g gVar2, com.google.android.libraries.geo.mapcore.renderer.cg cgVar, Resources resources, com.google.android.libraries.navigation.internal.ace.b bVar2, com.google.android.libraries.navigation.internal.ace.ec ecVar, com.google.android.libraries.navigation.internal.ph.d dVar, com.google.android.libraries.navigation.internal.nu.n nVar, ae aeVar) {
        com.google.android.libraries.navigation.internal.ace.b bVar3;
        ab abVar;
        ab abVar2;
        this.K = ejVar;
        b bVar4 = (b) ejVar;
        com.google.android.libraries.navigation.internal.ace.dt dtVar = bVar4.f31448a.f11869c;
        if (dtVar == null) {
            dtVar = com.google.android.libraries.navigation.internal.ace.dt.f11815a;
        }
        this.f31330u = gVar.c(dtVar, ejVar, 0);
        super.L(ejVar, i7, cgVar, dVar);
        this.f31331v = true;
        ch chVar = bVar4.f31453f;
        if (chVar.h()) {
            Q(((m) chVar).f31816a.f32601a);
        } else {
            this.f31335z = false;
        }
        this.G = gVar;
        this.F = bVar;
        this.E = aVar;
        this.H = f7;
        this.J = gVar2;
        if (bVar2 == null) {
            com.google.android.libraries.navigation.internal.ps.ai aiVar = this.f31330u;
            bVar3 = (com.google.android.libraries.navigation.internal.ace.b) go.c(aiVar.p() ? fu.n(((com.google.android.libraries.navigation.internal.ps.m) aiVar.f32391s).f32743m) : lx.f40159a, com.google.android.libraries.navigation.internal.ace.b.BOTTOM_LEFT);
        } else {
            bVar3 = bVar2;
        }
        this.A = bVar3;
        if (ecVar != null) {
            ab abVar3 = ab.SECONDARY_FIRST;
            switch (ecVar) {
                case BOTTOM_RIGHT_TO_TOP_LEFT:
                case TOP_RIGHT_TO_TOP_LEFT:
                case CENTER_RIGHT_TO_CENTER_LEFT:
                case BOTTOM_RIGHT_TO_BOTTOM_LEFT:
                case TOP_RIGHT_TO_BOTTOM_LEFT:
                    abVar = ab.SECONDARY_FIRST;
                    break;
                case BOTTOM_RIGHT_TO_TOP_RIGHT:
                case TOP_RIGHT_TO_BOTTOM_RIGHT:
                    abVar = ab.TRAILING_EDGE_ALIGNED;
                    break;
                case BOTTOM_CENTER_TO_TOP_CENTER:
                case TOP_CENTER_TO_BOTTOM_CENTER:
                    abVar = ab.CENTERED;
                    break;
                case BOTTOM_LEFT_TO_TOP_LEFT:
                case TOP_LEFT_TO_BOTTOM_LEFT:
                    abVar = ab.LEADING_EDGE_ALIGNED;
                    break;
                case BOTTOM_LEFT_TO_TOP_RIGHT:
                case TOP_LEFT_TO_TOP_RIGHT:
                case CENTER_LEFT_TO_CENTER_RIGHT:
                case BOTTOM_LEFT_TO_BOTTOM_RIGHT:
                case TOP_LEFT_TO_BOTTOM_RIGHT:
                    abVar = ab.PRIMARY_FIRST;
                    break;
                default:
                    ((com.google.android.libraries.navigation.internal.ye.h) ab.f31316f.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(874)).s("Saw TiePointPosition encountered that isn't handled. Saw %s. Defaulting to a horizontal alignment of PRIMARY_FIRST.", ecVar);
                    abVar = ab.PRIMARY_FIRST;
                    break;
            }
            this.O = abVar;
            switch (ecVar) {
                case BOTTOM_RIGHT_TO_TOP_LEFT:
                case BOTTOM_RIGHT_TO_TOP_RIGHT:
                case BOTTOM_CENTER_TO_TOP_CENTER:
                case BOTTOM_LEFT_TO_TOP_LEFT:
                case BOTTOM_LEFT_TO_TOP_RIGHT:
                    abVar2 = ab.SECONDARY_FIRST;
                    break;
                case TOP_RIGHT_TO_TOP_LEFT:
                case TOP_LEFT_TO_TOP_RIGHT:
                    abVar2 = ab.LEADING_EDGE_ALIGNED;
                    break;
                case CENTER_RIGHT_TO_CENTER_LEFT:
                case CENTER_LEFT_TO_CENTER_RIGHT:
                    abVar2 = ab.CENTERED;
                    break;
                case BOTTOM_RIGHT_TO_BOTTOM_LEFT:
                case BOTTOM_LEFT_TO_BOTTOM_RIGHT:
                    abVar2 = ab.TRAILING_EDGE_ALIGNED;
                    break;
                case TOP_RIGHT_TO_BOTTOM_LEFT:
                case TOP_RIGHT_TO_BOTTOM_RIGHT:
                case TOP_CENTER_TO_BOTTOM_CENTER:
                case TOP_LEFT_TO_BOTTOM_LEFT:
                case TOP_LEFT_TO_BOTTOM_RIGHT:
                    abVar2 = ab.PRIMARY_FIRST;
                    break;
                default:
                    ((com.google.android.libraries.navigation.internal.ye.h) ab.f31316f.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(875)).s("Saw TiePointPosition encountered that isn't handled. Saw %s. Defaulting to a vertical alignment of CENTERED.", ecVar);
                    abVar2 = ab.CENTERED;
                    break;
            }
            this.P = abVar2;
        }
        this.B = 1.0f;
        this.I = resources;
        this.f31328s = nVar;
        this.Q = aeVar;
        t();
    }

    public final void y(com.google.android.libraries.geo.mapcore.api.model.z zVar, com.google.android.libraries.navigation.internal.ace.b bVar) {
        com.google.android.libraries.navigation.internal.pg.a aVar;
        this.f31339b.acquireUninterruptibly();
        try {
            Q(zVar);
            this.B = 1.0f;
            if (this.A != bVar) {
                this.A = bVar;
                if (S() && (aVar = this.f31325a) != null) {
                    aVar.b(bVar);
                }
                this.f31331v = true;
            }
        } finally {
            this.f31339b.release();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.pf.al, com.google.android.libraries.navigation.internal.pf.ai
    public /* bridge */ /* synthetic */ int z() {
        return super.z();
    }
}

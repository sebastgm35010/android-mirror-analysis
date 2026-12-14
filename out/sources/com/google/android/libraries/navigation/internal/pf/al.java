package com.google.android.libraries.navigation.internal.pf;

import java.util.concurrent.Semaphore;

/* JADX INFO: loaded from: classes4.dex */
abstract class al implements ai {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected ej f31340c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected int f31341d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected com.google.android.libraries.geo.mapcore.renderer.ag f31342e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected com.google.android.libraries.navigation.internal.ph.d f31343f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected com.google.android.libraries.navigation.internal.ps.cc f31344g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected float f31345h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected long f31346i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected boolean f31347j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected long f31348k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.gb.o f31349l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f31350m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    protected int f31351n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f31353p;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final Semaphore f31339b = new Semaphore(1);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected int f31352o = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f31338a = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f31354q = true;

    protected al() {
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ai
    public final ej A() {
        return this.f31340c;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ai
    public final com.google.android.libraries.geo.mapcore.renderer.ag B() {
        return this.f31342e;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ai
    public final synchronized void C(int i7) {
        boolean z6 = true;
        com.google.android.libraries.navigation.internal.ya.ar.l(!this.f31354q, this);
        if ((this.f31338a & i7) != 0) {
            z6 = false;
        }
        com.google.android.libraries.navigation.internal.ya.ar.l(z6, this);
        this.f31338a = i7 | this.f31338a;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ai
    public final synchronized void D(int i7) {
        com.google.android.libraries.navigation.internal.ya.ar.l((this.f31338a & i7) != 0, this);
        int i8 = (~i7) & this.f31338a;
        this.f31338a = i8;
        if (i8 == 0) {
            j();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ai
    public final void E(boolean z6) {
        this.f31353p = z6;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ai
    public final void F(float f7) {
        this.f31350m = f7;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ai
    public final boolean G() {
        return this.f31353p;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ai
    public /* synthetic */ boolean H() {
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ai
    public /* synthetic */ boolean I() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0052  */
    /* JADX WARN: Code duplicated, block: B:31:0x0063  */
    @Override // com.google.android.libraries.navigation.internal.pf.ai
    public final int J(long j7) {
        long j8 = j7 - this.f31348k;
        this.f31346i = j7;
        long jV = v(this.f31351n);
        int i7 = this.f31351n;
        int i8 = i7 - 1;
        if (i7 == 0) {
            throw null;
        }
        if (i8 == 0) {
            this.f31352o = 4;
            this.f31345h = 1.0f;
        } else if (i8 != 1) {
            if (i8 != 2) {
                if (i8 == 3) {
                    this.f31352o = 4;
                    this.f31345h = 1.0f;
                }
            } else if (jV <= 0) {
                float f7 = this.f31345h - (j8 * 0.0033333334f);
                this.f31345h = f7;
                if (f7 <= 0.0f) {
                    this.f31345h = 0.0f;
                    this.f31352o = 5;
                } else {
                    this.f31352o = 3;
                }
            } else if (j8 >= jV) {
                this.f31352o = 5;
            } else {
                this.f31352o = 3;
            }
        } else if (jV <= 0) {
            float f8 = this.f31345h + (j8 * 0.0033333334f);
            this.f31345h = f8;
            if (f8 >= 1.0f) {
                this.f31345h = 1.0f;
                this.f31352o = 4;
            } else {
                this.f31352o = 2;
            }
        } else if (j8 >= jV) {
            this.f31352o = 4;
        } else {
            this.f31352o = 2;
        }
        return this.f31352o;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ai
    public final void K(long j7, int i7) {
        float f7;
        this.f31348k = j7;
        this.f31346i = j7;
        this.f31351n = i7;
        if (this.f31347j) {
            if (i7 == 2) {
                f7 = 1.0f;
            } else if (i7 != 3) {
                return;
            } else {
                f7 = 0.0f;
            }
            this.f31345h = f7;
        }
    }

    protected final void L(ej ejVar, int i7, com.google.android.libraries.geo.mapcore.renderer.ag agVar, com.google.android.libraries.navigation.internal.ph.d dVar) {
        com.google.android.libraries.navigation.internal.ya.ar.l(this.f31354q, this);
        this.f31344g = ejVar.j() != null ? ejVar.j().f32779d.f32499c : null;
        this.f31340c = ejVar.aa();
        this.f31341d = i7;
        this.f31342e = agVar;
        this.f31343f = dVar;
        this.f31353p = false;
        this.f31345h = 1.0f;
        this.f31346i = 0L;
        this.f31348k = 0L;
        this.f31351n = 1;
        com.google.android.libraries.navigation.internal.ace.ed edVarN = ejVar.n();
        com.google.android.libraries.navigation.internal.adh.bh bhVarS = com.google.android.libraries.navigation.internal.adh.bi.s(com.google.android.libraries.navigation.internal.acj.k.f12999a);
        edVarN.h(bhVarS);
        Object objK = edVarN.A.k(bhVarS.f15126d);
        this.f31347j = ((com.google.android.libraries.navigation.internal.acj.x) (objK == null ? bhVarS.f15124b : bhVarS.c(objK))).f13040i;
        this.f31354q = false;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ac
    public final com.google.android.libraries.navigation.internal.ace.ed a() {
        return ((b) this.f31340c).f31448a;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ai
    public com.google.android.libraries.navigation.internal.nu.o e() {
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ai
    public com.google.android.libraries.navigation.internal.pi.b g() {
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ai
    public com.google.android.libraries.navigation.internal.pi.b h() {
        return null;
    }

    protected void j() {
        com.google.android.libraries.navigation.internal.ya.ar.l(!this.f31354q, this);
        com.google.android.libraries.navigation.internal.ya.ar.l(this.f31338a == 0, this);
        this.f31340c = null;
        this.f31341d = -559038737;
        this.f31342e = null;
        this.f31343f = null;
        this.f31353p = false;
        this.f31354q = true;
        com.google.android.libraries.navigation.internal.gb.o oVar = this.f31349l;
        if (oVar != null) {
            oVar.g(this);
            this.f31349l = null;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ai
    public void k() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ai
    public void m(boolean z6) {
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ai
    public void n(boolean z6) {
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ai
    public void o(ai aiVar) {
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ai
    public boolean p() {
        return false;
    }

    public boolean q() {
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ai
    public boolean r() {
        throw null;
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.ya.ak akVarC = com.google.android.libraries.navigation.internal.ya.al.b(this).c("id", this.f31341d);
        ej ejVar = this.f31340c;
        akVarC.g("minZoomLevel", ejVar == null ? "<null>" : Float.valueOf(((b) ejVar).f31454g));
        ej ejVar2 = this.f31340c;
        akVarC.g("rank", ejVar2 != null ? Integer.valueOf(((eo) ejVar2).n().f11875i) : "<null>");
        akVarC.g("drawOrder", this.f31342e);
        com.google.android.libraries.navigation.internal.ya.ak akVarE = akVarC.b("opacity", this.f31345h).c("referenceMask", this.f31338a).e("destructed", this.f31354q);
        akVarE.g("labelPool", this.f31349l);
        return akVarE.toString();
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ai
    public long v(int i7) {
        return 0L;
    }

    public int w(com.google.android.libraries.navigation.internal.pz.x xVar, boolean z6, com.google.android.libraries.geo.mapcore.api.model.z zVar) {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ai
    public int z() {
        return this.f31341d;
    }
}

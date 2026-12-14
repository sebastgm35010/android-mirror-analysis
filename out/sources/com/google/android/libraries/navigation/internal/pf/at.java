package com.google.android.libraries.navigation.internal.pf;

import com.google.android.libraries.geo.mapcore.renderer.LabelRenderer;

/* JADX INFO: loaded from: classes4.dex */
class at extends al {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f31394a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.pf.at");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final double f31395p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final double f31396q;
    private com.google.android.libraries.navigation.internal.ps.ai A;
    private com.google.android.libraries.navigation.internal.pk.e B;
    private com.google.android.libraries.geo.mapcore.api.model.ak C;
    private com.google.android.libraries.navigation.internal.pm.b D;
    private az E;
    private com.google.android.libraries.geo.mapcore.renderer.eo F;
    private float[] G;
    private float H;
    private boolean I;
    private float J;
    private boolean K;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f31399t;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f31402w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f31403x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f31404y;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.pi.b f31397r = new com.google.android.libraries.navigation.internal.pi.b();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private volatile float f31398s = 0.0f;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final com.google.android.libraries.geo.mapcore.api.model.z f31400u = new com.google.android.libraries.geo.mapcore.api.model.z();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final com.google.android.libraries.geo.mapcore.api.model.z f31401v = new com.google.android.libraries.geo.mapcore.api.model.z();
    private int N = 2;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private String f31405z = "";
    private com.google.android.libraries.geo.mapcore.renderer.x L = null;
    private com.google.android.libraries.geo.mapcore.renderer.x M = null;

    static {
        double radians = Math.toRadians(60.0d);
        f31395p = radians;
        f31396q = Math.cos(radians);
    }

    private static float c(com.google.android.libraries.navigation.internal.oj.t tVar, com.google.android.libraries.geo.mapcore.api.model.ak akVar, com.google.android.libraries.geo.mapcore.api.model.z zVar) {
        akVar.t(akVar.e() >> 1, zVar);
        return Math.min(1.0f, com.google.android.libraries.navigation.internal.oj.j.e(tVar, zVar));
    }

    private final boolean l(cu cuVar, com.google.android.libraries.navigation.internal.oj.t tVar, float f7, float f8, float f9, com.google.android.libraries.navigation.internal.ot.a aVar) {
        float f10;
        float f11;
        int iE = this.C.e();
        aVar.d();
        aVar.f(iE);
        com.google.android.libraries.geo.mapcore.api.model.bg bgVar = cuVar.f31660d;
        float fA = 0.0f;
        bgVar.p(0.0f, 0.0f);
        if (f7 != 0.0f) {
            this.C.s(tVar.l(), bgVar);
            bgVar.o((-f7) * tVar.l() * com.google.android.libraries.navigation.internal.oj.j.c(tVar));
            bgVar.o(this.f31343f.f31897e);
        }
        for (int i7 = 0; i7 < iE; i7++) {
            com.google.android.libraries.geo.mapcore.api.model.z zVar = cuVar.f31663g;
            this.C.t(i7, zVar);
            if (f7 != 0.0f) {
                zVar.f3783a = (int) (zVar.f3783a + bgVar.f3713b);
                zVar.f3784b = (int) (zVar.f3784b + bgVar.f3714c);
            }
            float[] fArr = cuVar.f31665i;
            if (!com.google.android.libraries.navigation.internal.oj.j.o(tVar, zVar, fArr)) {
                return false;
            }
            aVar.c(fArr[0], fArr[1]);
        }
        float f12 = 1.05f * f8;
        int i8 = this.N;
        int i9 = i8 - 1;
        if (i8 == 0) {
            throw null;
        }
        if (i9 == 0) {
            float f13 = this.f31402w;
            f10 = f13;
            f11 = f13 + f12;
        } else if (i9 != 2) {
            com.google.android.libraries.geo.mapcore.api.model.z zVar2 = this.f31400u;
            int i10 = this.f31404y;
            if (tVar.u().f30063l > 0.0f) {
                float fB = 0.0f;
                for (int i11 = 0; i11 < i10; i11++) {
                    fB += aVar.b(i11);
                }
                com.google.android.libraries.geo.mapcore.api.model.bg bgVar2 = cuVar.f31657a;
                aVar.i(i10, bgVar2);
                float[] fArr2 = cuVar.f31665i;
                if (com.google.android.libraries.navigation.internal.oj.j.o(tVar, zVar2, fArr2)) {
                    fA = fB + ((float) Math.hypot(fArr2[0] - bgVar2.f3713b, fArr2[1] - bgVar2.f3714c));
                } else {
                    ((com.google.android.libraries.navigation.internal.ye.h) f31394a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(884)).y("computeLengthToAnchor (%d %d %d) had no valid screen proj.", Integer.valueOf(zVar2.f3783a), Integer.valueOf(zVar2.f3784b), Integer.valueOf(zVar2.f3785c));
                }
            } else {
                fA = aVar.a() * 0.5f;
            }
            f10 = fA - (0.5f * f12);
            f11 = f10 + f12;
        } else {
            float fA2 = aVar.a() - this.f31402w;
            f11 = fA2;
            f10 = fA2 - f12;
        }
        this.C.g(((f12 / 2.0f) + f10) / aVar.a(), this.f31401v);
        aVar.g(cuVar.f31657a, cuVar.f31658b, cuVar.f31659c, f10, f11);
        int i12 = aVar.f30196b;
        int i13 = i12 - 1;
        if (i13 >= 2) {
            aVar.h(0, cuVar.f31657a);
            for (int i14 = 1; i14 < i13; i14++) {
                if (aVar.b(i14) >= f9 || i14 >= i12 - 2) {
                    aVar.h(i14, cuVar.f31658b);
                    double dC = cuVar.f31657a.c(cuVar.f31658b);
                    com.google.android.libraries.geo.mapcore.api.model.bg bgVar3 = cuVar.f31657a;
                    com.google.android.libraries.geo.mapcore.api.model.bg bgVar4 = cuVar.f31658b;
                    if (dC < f31396q * Math.sqrt(bgVar3.c(bgVar3) * bgVar4.c(bgVar4))) {
                        return false;
                    }
                    cuVar.f31657a.q(cuVar.f31658b);
                }
            }
        }
        return true;
    }

    final void b(ej ejVar, int i7, String str, com.google.android.libraries.navigation.internal.ps.ai aiVar, float f7, int i8, float f8, com.google.android.libraries.geo.mapcore.api.model.z zVar, int i9, com.google.android.libraries.geo.mapcore.renderer.ag agVar, com.google.android.libraries.navigation.internal.ph.d dVar, com.google.android.libraries.navigation.internal.pm.b bVar, com.google.android.libraries.navigation.internal.pk.e eVar, boolean z6) {
        super.L(ejVar, i7, agVar, dVar);
        this.A = aiVar;
        com.google.android.libraries.geo.mapcore.api.model.ak akVar = ((m) ejVar.g()).f31817b;
        com.google.android.libraries.navigation.internal.ya.ar.q(akVar);
        this.C = akVar;
        this.f31403x = f7;
        this.N = i8;
        this.f31405z = com.google.android.libraries.navigation.internal.ya.aq.b(str);
        this.f31402w = f8;
        this.D = bVar;
        this.f31400u.U(zVar);
        this.f31404y = i9;
        this.B = eVar;
        this.f31399t = z6;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ai
    public final float d() {
        return this.f31398s;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ai
    public final com.google.android.libraries.navigation.internal.pi.b f() {
        return this.f31397r;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ai
    public final void i(cu cuVar, com.google.android.libraries.navigation.internal.oj.t tVar) {
    }

    @Override // com.google.android.libraries.navigation.internal.pf.al
    protected final void j() {
        this.f31405z = "";
        this.A = null;
        this.C = null;
        this.I = false;
        this.J = -5.590387E8f;
        this.D = null;
        this.H = -5.590387E8f;
        com.google.android.libraries.geo.mapcore.renderer.eo eoVar = this.F;
        if (eoVar != null) {
            eoVar.c();
            this.F = null;
        }
        this.E = null;
        this.G = null;
        this.K = false;
        this.M = null;
        this.L = null;
        this.f31398s = 0.0f;
        this.f31399t = false;
        super.j();
    }

    @Override // com.google.android.libraries.navigation.internal.pf.al, com.google.android.libraries.navigation.internal.pf.ai
    public final void k() {
        com.google.android.libraries.geo.mapcore.renderer.eq eqVarJ;
        this.f31339b.acquireUninterruptibly();
        try {
            if (this.F == null) {
                String str = this.f31405z;
                if (str.isEmpty()) {
                    com.google.android.libraries.navigation.internal.pk.e eVar = this.B;
                    if (eVar != null && (eqVarJ = eVar.j()) != null) {
                        com.google.android.libraries.geo.mapcore.renderer.eo eoVarB = eqVarJ.b(0);
                        this.F = eoVarB;
                        if (eoVarB != null) {
                            this.G = new float[]{0.0f, eoVarB.f4996d};
                        }
                    }
                } else {
                    this.F = this.D.b(str, this.A, this.H);
                    this.G = this.D.e(this.f31405z, this.A, this.H);
                }
            }
        } finally {
            this.f31339b.release();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.pf.al, com.google.android.libraries.navigation.internal.pf.ai
    public final boolean r() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00a6 A[Catch: all -> 0x0054, LOOP:1: B:33:0x00a0->B:35:0x00a6, LOOP_END, TryCatch #0 {all -> 0x0054, blocks: (B:11:0x0029, B:14:0x0030, B:16:0x0048, B:42:0x00eb, B:51:0x0176, B:53:0x0184, B:55:0x018a, B:45:0x0104, B:49:0x0113, B:50:0x016a, B:19:0x0057, B:22:0x0072, B:24:0x008d, B:33:0x00a0, B:35:0x00a6, B:36:0x00c5, B:38:0x00cd, B:40:0x00d1, B:41:0x00e2, B:37:0x00cb), top: B:61:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00cb A[Catch: all -> 0x0054, TryCatch #0 {all -> 0x0054, blocks: (B:11:0x0029, B:14:0x0030, B:16:0x0048, B:42:0x00eb, B:51:0x0176, B:53:0x0184, B:55:0x018a, B:45:0x0104, B:49:0x0113, B:50:0x016a, B:19:0x0057, B:22:0x0072, B:24:0x008d, B:33:0x00a0, B:35:0x00a6, B:36:0x00c5, B:38:0x00cd, B:40:0x00d1, B:41:0x00e2, B:37:0x00cb), top: B:61:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x0100  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c5 A[EDGE_INSN: B:64:0x00c5->B:36:0x00c5 BREAK  A[LOOP:1: B:33:0x00a0->B:35:0x00a6], SYNTHETIC] */
    @Override // com.google.android.libraries.navigation.internal.pf.ai
    public final boolean s(cu cuVar, com.google.android.libraries.navigation.internal.oj.t tVar, LabelRenderer labelRenderer) {
        int i7;
        int i8;
        boolean z6;
        LabelRenderer labelRenderer2 = labelRenderer;
        boolean z7 = true;
        if (tVar.u().f30062k < this.f31350m && !A().am()) {
            return true;
        }
        if (!this.f31339b.tryAcquire()) {
            return false;
        }
        try {
            com.google.android.libraries.geo.mapcore.renderer.eo eoVar = this.F;
            if (eoVar == null) {
                z7 = false;
            } else {
                float fC = c(tVar, this.C, cuVar.f31663g);
                com.google.android.libraries.navigation.internal.oj.o oVarA = tVar.a();
                if (oVarA.c(this.M, cuVar.f31657a)) {
                    az azVar = this.E;
                    com.google.android.libraries.geo.mapcore.api.model.bg bgVar = cuVar.f31657a;
                    com.google.android.libraries.geo.mapcore.api.model.bg.l(bgVar, bgVar);
                    azVar.d(bgVar);
                } else {
                    com.google.android.libraries.navigation.internal.ot.a aVar = cuVar.f31667k;
                    if (l(cuVar, tVar, this.f31403x, fC * this.J, fC * this.H, aVar)) {
                        com.google.android.libraries.geo.mapcore.api.model.bg bgVar2 = cuVar.f31657a;
                        com.google.android.libraries.geo.mapcore.api.model.bg bgVar3 = cuVar.f31658b;
                        aVar.i(0, bgVar2);
                        aVar.i(aVar.f30196b - 1, bgVar3);
                        float f7 = bgVar3.f3713b - bgVar2.f3713b;
                        if (this.f31340c.ad()) {
                            this.K = false;
                        } else if (this.K) {
                            if (f7 < 15.0f) {
                                i7 = 0;
                                while (true) {
                                    i8 = aVar.f30196b;
                                    if (i7 < i8 / 2) {
                                        break;
                                    }
                                    int i9 = (i8 - i7) - 1;
                                    float[] fArr = aVar.f30195a;
                                    int i10 = i7 + i7;
                                    float f8 = fArr[i10];
                                    int i11 = i10 + 1;
                                    float f9 = fArr[i11];
                                    int i12 = i9 + i9;
                                    fArr[i10] = fArr[i12];
                                    int i13 = i12 + 1;
                                    fArr[i11] = fArr[i13];
                                    fArr[i12] = f8;
                                    fArr[i13] = f9;
                                    i7++;
                                }
                                aVar.e();
                                this.K = true;
                            } else {
                                this.K = false;
                            }
                        } else if (f7 >= -15.0f) {
                            this.K = false;
                        } else {
                            i7 = 0;
                            while (true) {
                                i8 = aVar.f30196b;
                                if (i7 < i8 / 2) {
                                    break;
                                    break;
                                }
                                int i14 = (i8 - i7) - 1;
                                float[] fArr2 = aVar.f30195a;
                                int i15 = i7 + i7;
                                float f10 = fArr2[i15];
                                int i16 = i15 + 1;
                                float f11 = fArr2[i16];
                                int i17 = i14 + i14;
                                fArr2[i15] = fArr2[i17];
                                int i18 = i17 + 1;
                                fArr2[i16] = fArr2[i18];
                                fArr2[i17] = f10;
                                fArr2[i18] = f11;
                                i7++;
                            }
                            aVar.e();
                            this.K = true;
                        }
                        if (this.E == null) {
                            this.E = az.e(eoVar.f4994b, eoVar.f4995c, this.G, eoVar.f4997e);
                        }
                        this.E.c(aVar, this.G, eoVar.f5000h, fC);
                    }
                }
                this.M = oVarA.b();
                az azVar2 = this.E;
                float f12 = this.f31345h;
                com.google.android.libraries.geo.mapcore.renderer.ag agVar = this.f31342e;
                int iA = azVar2.a();
                if (fC <= 0.0f) {
                    z6 = true;
                } else {
                    com.google.android.libraries.navigation.internal.ya.an anVarA = labelRenderer2.a(eoVar.f5001i, agVar, iA);
                    if (anVarA.g()) {
                        int i19 = 0;
                        while (i19 < iA) {
                            ay ayVarB = azVar2.b(i19);
                            com.google.android.libraries.geo.mapcore.api.model.bg bgVar4 = ayVarB.f31444g;
                            float f13 = bgVar4.f3713b;
                            float f14 = bgVar4.f3714c;
                            float f15 = ayVarB.f31442e;
                            float f16 = ayVarB.f31443f;
                            float f17 = ayVarB.f31440c;
                            float f18 = eoVar.f5000h;
                            az azVar3 = azVar2;
                            float f19 = ayVarB.f31441d;
                            labelRenderer.b(f13, f14, f15, f16, f17 * f18 * fC, f18 * f19 * fC, ayVarB.f31438a, ayVarB.f31439b, f17, f19, f12, (com.google.android.libraries.geo.mapcore.renderer.y) anVarA.c());
                            i19++;
                            azVar2 = azVar3;
                            labelRenderer2 = labelRenderer2;
                            eoVar = eoVar;
                            fC = fC;
                            z7 = true;
                            iA = iA;
                        }
                        z6 = z7;
                        labelRenderer2.d((com.google.android.libraries.geo.mapcore.renderer.y) anVarA.c());
                    } else {
                        z6 = true;
                    }
                }
                az azVar4 = this.E;
                ay ayVarB2 = azVar4.b(azVar4.a() >> 1);
                this.f31398s = ayVarB2 != null ? ayVarB2.f31444g.f3714c : 0.0f;
                z7 = z6;
            }
            return z7;
        } finally {
            this.f31339b.release();
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0096  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:38:0x00df  */
    /* JADX WARN: Code duplicated, block: B:40:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:42:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:46:0x0138  */
    @Override // com.google.android.libraries.navigation.internal.pf.ai
    public final boolean u(cu cuVar, com.google.android.libraries.navigation.internal.oj.t tVar) {
        float fC;
        com.google.android.libraries.navigation.internal.oj.o oVarA;
        float f7;
        float f8;
        com.google.android.libraries.navigation.internal.ot.a aVar;
        int i7;
        com.google.android.libraries.geo.mapcore.api.model.bg bgVar;
        float fD;
        float fA;
        int i8;
        float f9;
        float fAtan2 = 0.0f;
        if (this.I) {
            fC = c(tVar, this.C, cuVar.f31663g);
            oVarA = tVar.a();
            if (oVarA.c(this.L, cuVar.f31657a)) {
                com.google.android.libraries.navigation.internal.pi.b bVar = this.f31397r;
                com.google.android.libraries.geo.mapcore.api.model.bg bgVar2 = cuVar.f31657a;
                com.google.android.libraries.geo.mapcore.api.model.bg.l(bgVar2, bgVar2);
                bVar.c(bgVar2);
            } else {
                this.f31339b.acquireUninterruptibly();
                try {
                    f7 = this.J * fC;
                    f8 = this.H * fC;
                    this.f31339b.release();
                    aVar = cuVar.f31667k;
                    if (l(cuVar, tVar, this.f31403x, f7, f8, aVar)) {
                        i7 = aVar.f30196b;
                        bgVar = cuVar.f31657a;
                        if (i7 == 2) {
                            aVar.j(0.5f, bgVar);
                            fD = f8 * 0.5f;
                            fA = aVar.a() * 0.5f;
                        } else {
                            com.google.android.libraries.geo.mapcore.api.model.bg bgVar3 = cuVar.f31658b;
                            com.google.android.libraries.geo.mapcore.api.model.bg bgVar4 = cuVar.f31659c;
                            com.google.android.libraries.geo.mapcore.api.model.bg bgVar5 = cuVar.f31660d;
                            aVar.i(0, bgVar3);
                            aVar.i(i7 - 1, bgVar4);
                            aVar.i(i7 / 2, bgVar5);
                            com.google.android.libraries.geo.mapcore.api.model.bg.f(bgVar3, bgVar4, 0.5f, bgVar);
                            com.google.android.libraries.geo.mapcore.api.model.bg.r(bgVar4, bgVar3, bgVar4);
                            float fD2 = bgVar4.d();
                            com.google.android.libraries.geo.mapcore.api.model.bg.r(bgVar5, bgVar3, bgVar5);
                            com.google.android.libraries.geo.mapcore.api.model.bg.k(bgVar4, bgVar5.c(bgVar4) / (fD2 * fD2), bgVar4);
                            com.google.android.libraries.geo.mapcore.api.model.bg.r(bgVar5, bgVar4, bgVar5);
                            com.google.android.libraries.geo.mapcore.api.model.bg.k(bgVar5, 0.5f, bgVar5);
                            com.google.android.libraries.geo.mapcore.api.model.bg.j(bgVar, bgVar5, bgVar);
                            fD = (bgVar5.d() + f8) * 0.5f;
                            fA = fD2 * 0.5f;
                        }
                        float f10 = fD;
                        i8 = aVar.f30196b;
                        if (i8 >= 2) {
                            float[] fArr = aVar.f30195a;
                            int i9 = i8 + i8;
                            fAtan2 = (float) Math.atan2(fArr[i9 - 1] - fArr[1], fArr[i9 - 2] - fArr[0]);
                        }
                        this.f31397r.g(bgVar.f3713b, bgVar.f3714c, fAtan2, fA, f10);
                    }
                } catch (Throwable th) {
                    this.f31339b.release();
                    throw th;
                }
            }
            this.L = oVarA.b();
            return true;
        }
        float fB = com.google.android.libraries.navigation.internal.ph.b.b(this.A.q() ? ((com.google.android.libraries.navigation.internal.ps.o) this.A.f32390r).f32758c : 0, this.f31343f, tVar.l());
        this.I = true;
        this.f31339b.acquireUninterruptibly();
        try {
            String str = this.f31405z;
            if (str.isEmpty()) {
                com.google.android.libraries.navigation.internal.pk.e eVar = this.B;
                if (eVar != null) {
                    this.H = eVar.f31954i;
                    this.J = eVar.f31953h;
                }
            } else {
                this.H = fB;
                com.google.android.libraries.navigation.internal.ps.bv bvVar = this.A.f32390r;
                if (bvVar != null) {
                    f9 = ((com.google.android.libraries.navigation.internal.ps.o) bvVar).f32759d;
                    if (((com.google.android.libraries.navigation.internal.ps.o) bvVar).f32757b == 0) {
                        f9 = 0.0f;
                    }
                } else {
                    f9 = 2.8f;
                }
                com.google.android.libraries.navigation.internal.pm.b bVar2 = this.D;
                bVar2.c(bvVar);
                bVar2.f32108a.setTextSize(fB);
                bVar2.d(bvVar);
                this.J = bVar2.f32108a.measureText(str) + (f9 * bVar2.f32109b);
            }
            float f11 = this.J;
            com.google.android.libraries.geo.mapcore.renderer.eo eoVar = this.F;
            if (eoVar != null) {
                eoVar.c();
                this.F = null;
            }
            this.f31339b.release();
            if (f11 != 0.0f) {
                fC = c(tVar, this.C, cuVar.f31663g);
                oVarA = tVar.a();
                if (oVarA.c(this.L, cuVar.f31657a)) {
                    com.google.android.libraries.navigation.internal.pi.b bVar3 = this.f31397r;
                    com.google.android.libraries.geo.mapcore.api.model.bg bgVar6 = cuVar.f31657a;
                    com.google.android.libraries.geo.mapcore.api.model.bg.l(bgVar6, bgVar6);
                    bVar3.c(bgVar6);
                } else {
                    this.f31339b.acquireUninterruptibly();
                    f7 = this.J * fC;
                    f8 = this.H * fC;
                    this.f31339b.release();
                    aVar = cuVar.f31667k;
                    if (l(cuVar, tVar, this.f31403x, f7, f8, aVar)) {
                        i7 = aVar.f30196b;
                        bgVar = cuVar.f31657a;
                        if (i7 == 2) {
                            aVar.j(0.5f, bgVar);
                            fD = f8 * 0.5f;
                            fA = aVar.a() * 0.5f;
                        } else {
                            com.google.android.libraries.geo.mapcore.api.model.bg bgVar7 = cuVar.f31658b;
                            com.google.android.libraries.geo.mapcore.api.model.bg bgVar8 = cuVar.f31659c;
                            com.google.android.libraries.geo.mapcore.api.model.bg bgVar9 = cuVar.f31660d;
                            aVar.i(0, bgVar7);
                            aVar.i(i7 - 1, bgVar8);
                            aVar.i(i7 / 2, bgVar9);
                            com.google.android.libraries.geo.mapcore.api.model.bg.f(bgVar7, bgVar8, 0.5f, bgVar);
                            com.google.android.libraries.geo.mapcore.api.model.bg.r(bgVar8, bgVar7, bgVar8);
                            float fD3 = bgVar8.d();
                            com.google.android.libraries.geo.mapcore.api.model.bg.r(bgVar9, bgVar7, bgVar9);
                            com.google.android.libraries.geo.mapcore.api.model.bg.k(bgVar8, bgVar9.c(bgVar8) / (fD3 * fD3), bgVar8);
                            com.google.android.libraries.geo.mapcore.api.model.bg.r(bgVar9, bgVar8, bgVar9);
                            com.google.android.libraries.geo.mapcore.api.model.bg.k(bgVar9, 0.5f, bgVar9);
                            com.google.android.libraries.geo.mapcore.api.model.bg.j(bgVar, bgVar9, bgVar);
                            fD = (bgVar9.d() + f8) * 0.5f;
                            fA = fD3 * 0.5f;
                        }
                        float f12 = fD;
                        i8 = aVar.f30196b;
                        if (i8 >= 2) {
                            float[] fArr2 = aVar.f30195a;
                            int i10 = i8 + i8;
                            fAtan2 = (float) Math.atan2(fArr2[i10 - 1] - fArr2[1], fArr2[i10 - 2] - fArr2[0]);
                        }
                        this.f31397r.g(bgVar.f3713b, bgVar.f3714c, fAtan2, fA, f12);
                    }
                }
                this.L = oVarA.b();
                return true;
            }
            com.google.android.libraries.geo.mapcore.api.model.j jVar = ((b) this.f31340c).f31451d;
        } catch (Throwable th2) {
            this.f31339b.release();
            throw th2;
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.al, com.google.android.libraries.navigation.internal.pz.ao
    public final int w(com.google.android.libraries.navigation.internal.pz.x xVar, boolean z6, com.google.android.libraries.geo.mapcore.api.model.z zVar) {
        if (!this.f31399t) {
            return 1;
        }
        zVar.U(this.f31401v);
        return this.f31397r.e(xVar.f33173b) ? 2 : 1;
    }
}

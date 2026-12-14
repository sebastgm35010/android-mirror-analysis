package com.google.android.libraries.navigation.internal.pf;

import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.yc.lr;

/* JADX INFO: loaded from: classes4.dex */
final class ax extends al {
    public volatile boolean A;
    public volatile boolean B;
    public com.google.android.libraries.navigation.internal.yc.er E;
    public com.google.android.libraries.navigation.internal.yc.er F;
    private ar M;
    private com.google.android.libraries.navigation.internal.ps.d N;
    private float Q;
    private float R;
    private com.google.android.libraries.navigation.internal.ace.ej S;
    private boolean T;
    private boolean U;
    private boolean V;
    private au X;
    private au Y;
    private boolean Z;
    private double aa;
    private boolean ac;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ar f31429r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ar f31430s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.ps.c f31431t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.nu.o f31432u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f31433v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f31434w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f31435x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public au f31436y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public au f31437z;
    private static final com.google.android.libraries.navigation.internal.ace.ej H = com.google.android.libraries.navigation.internal.ace.ej.PROJECTION_SCREEN_ALIGNED;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final au f31426a = au.BELOW_CENTER;
    public static final int G = com.google.android.libraries.navigation.internal.ace.ds.f11811a;
    private final Object I = new Object();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Object f31427p = new Object();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.pi.b f31428q = new com.google.android.libraries.navigation.internal.pi.b();
    private final com.google.android.libraries.navigation.internal.pi.b J = new com.google.android.libraries.navigation.internal.pi.b();
    private final com.google.android.libraries.navigation.internal.pi.b K = new com.google.android.libraries.navigation.internal.pi.b();
    private volatile float L = 0.0f;
    private final com.google.android.libraries.geo.mapcore.api.model.bg O = new com.google.android.libraries.geo.mapcore.api.model.bg();
    private final com.google.android.libraries.geo.mapcore.api.model.bg P = new com.google.android.libraries.geo.mapcore.api.model.bg();
    public float C = 1.0f;
    public float D = 1.0f;
    private float W = 0.0f;
    private final com.google.android.libraries.geo.mapcore.api.model.bg ab = new com.google.android.libraries.geo.mapcore.api.model.bg();

    private final double M(com.google.android.libraries.navigation.internal.oj.t tVar, float f7, float f8, aw awVar, com.google.android.libraries.geo.mapcore.api.model.z zVar, float[] fArr, com.google.android.libraries.geo.mapcore.api.model.bg bgVar) {
        com.google.android.libraries.navigation.internal.ol.d dVarU = tVar.u();
        float f9 = dVarU.f30063l;
        boolean z6 = awVar.f31417a.c() && awVar.f31417a.f32603c == 2;
        if (awVar.f31417a.c()) {
            if ((f9 > -1.0E-4f && f9 < 1.0E-4f) || z6) {
                double dR = R(dVarU, awVar) - ((double) dVarU.f30064m);
                if (P()) {
                    dR = (((dR + 360.0d) + 90.0d) % 180.0d) - 90.0d;
                }
                double radians = Math.toRadians(dR);
                bgVar.f3713b = (float) Math.cos(radians);
                bgVar.f3714c = (float) Math.sin(radians);
                return radians;
            }
            com.google.android.libraries.navigation.internal.ps.c cVar = awVar.f31417a;
            float f10 = -cVar.f32602b;
            float f11 = dVarU.f30062k;
            double radians2 = Math.toRadians(f10);
            double dA = com.google.android.libraries.geo.mapcore.api.model.w.a(f11) * 100.0f;
            double dCos = Math.cos(radians2) * dA;
            double dSin = dA * Math.sin(radians2);
            com.google.android.libraries.geo.mapcore.api.model.z zVar2 = cVar.f32601a;
            zVar.J(zVar2.f3783a + ((int) dCos), zVar2.f3784b + ((int) dSin));
            if (com.google.android.libraries.navigation.internal.oj.j.m(tVar, zVar, fArr)) {
                float f12 = fArr[0] - f7;
                bgVar.f3713b = f12;
                bgVar.f3714c = fArr[1] - f8;
                if (f12 < 0.0f && P()) {
                    bgVar.f3713b = -bgVar.f3713b;
                    bgVar.f3714c = -bgVar.f3714c;
                }
                com.google.android.libraries.geo.mapcore.api.model.bg.m(bgVar, bgVar);
                return Math.atan2(bgVar.f3714c, bgVar.f3713b);
            }
        }
        bgVar.f3713b = 1.0f;
        bgVar.f3714c = 0.0f;
        return 0.0d;
    }

    private final void N(float f7) {
        if (this.W == f7 && this.X == this.f31436y && this.Y == this.f31437z) {
            return;
        }
        this.W = f7;
        this.X = this.f31436y;
        this.Y = this.f31437z;
        int iC = (int) (this.M.c() * f7);
        int iA = (int) (this.M.a() * f7);
        this.f31428q.g(0.0f, 0.0f, 0.0d, iC / 2.0f, iA / 2.0f);
        ar arVar = this.f31429r;
        if (arVar != null) {
            float fC = arVar.c() * f7;
            float fA = this.f31429r.a() * f7;
            S((int) fC, (int) fA, iC, iA, (int) (this.Q * f7), this.f31436y, this.f31429r.f31384j, this.J);
        }
        ar arVar2 = this.f31430s;
        if (arVar2 != null) {
            float fC2 = arVar2.c() * f7;
            float fA2 = this.f31430s.a() * f7;
            S((int) fC2, (int) fA2, iC, iA, (int) (this.R * f7), this.f31437z, this.f31430s.f31384j, this.K);
        }
        synchronized (this.I) {
            try {
                if (this.f31429r != null) {
                    com.google.android.libraries.geo.mapcore.api.model.bg bgVar = this.O;
                    com.google.android.libraries.geo.mapcore.api.model.bg bgVar2 = this.J.f31904a;
                    bgVar.p(bgVar2.f3713b / f7, bgVar2.f3714c / f7);
                }
                if (this.f31430s != null) {
                    com.google.android.libraries.geo.mapcore.api.model.bg bgVar3 = this.P;
                    com.google.android.libraries.geo.mapcore.api.model.bg bgVar4 = this.K.f31904a;
                    bgVar3.p(bgVar4.f3713b / f7, bgVar4.f3714c / f7);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void O(float f7, float f8, float f9, float f10, float f11, com.google.android.libraries.geo.mapcore.api.model.bg bgVar, com.google.android.libraries.geo.mapcore.api.model.bg bgVar2) {
        float fA = this.N.a() * f11;
        float fB = this.N.b() * f11;
        float f12 = ((fA * f7) / 2.0f) + (f9 * f11);
        float f13 = bgVar.f3713b;
        float f14 = bgVar.f3714c;
        float f15 = ((fB * f8) / 2.0f) + (f10 * f11);
        bgVar2.p((f12 * f13) + (f15 * (-f14)), (f12 * f14) + (f13 * f15));
    }

    private final boolean P() {
        if (this.U) {
            return false;
        }
        int i7 = this.M.f31384j;
        int i8 = com.google.android.libraries.navigation.internal.ace.ds.f11811a;
        ar arVar = this.f31429r;
        boolean z6 = arVar == null || (this.f31436y == au.AT_CENTER && arVar.f31384j == i8);
        ar arVar2 = this.f31430s;
        return i7 == i8 && z6 && (arVar2 == null || (this.f31437z == au.AT_CENTER && arVar2.f31384j == i8));
    }

    private final boolean Q() {
        ar arVar = this.M;
        if ((arVar.f31378d.size() != 1 || arVar.f31383i != 2) && this.S != com.google.android.libraries.navigation.internal.ace.ej.PROJECTION_WORLD_ALIGNED) {
            return false;
        }
        ar arVar2 = this.f31429r;
        if (arVar2 != null && !arVar2.n()) {
            return false;
        }
        ar arVar3 = this.f31430s;
        return arVar3 == null || arVar3.n();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0022  */
    private static final double R(com.google.android.libraries.navigation.internal.ol.d dVar, aw awVar) {
        float f7;
        if (awVar.f31417a.c()) {
            com.google.android.libraries.navigation.internal.ps.c cVar = awVar.f31417a;
            int i7 = cVar.f32603c;
            int i8 = i7 - 1;
            if (i7 == 0) {
                throw null;
            }
            if (i8 == 0) {
                f7 = cVar.f32602b;
            } else if (i8 != 1) {
                f7 = dVar.f30064m;
            } else {
                f7 = dVar.f30064m + cVar.f32602b;
            }
        } else {
            f7 = dVar.f30064m;
        }
        return f7;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private static void S(int i7, int i8, int i9, int i10, int i11, au auVar, int i12, com.google.android.libraries.navigation.internal.pi.b bVar) {
        int i13;
        int i14;
        int i15;
        com.google.android.libraries.navigation.internal.ya.ar.q(auVar);
        int i16 = (i10 + i8) / 2;
        int i17 = (i9 + i7) / 2;
        int i18 = 0;
        switch (auVar.ordinal()) {
            case 0:
            default:
                i13 = 0;
                break;
            case 1:
                i15 = -i16;
                i13 = i15 - i11;
                break;
            case 2:
                i13 = 0;
                i18 = i17 + i11;
                break;
            case 3:
                i13 = i16 + i11;
                break;
            case 4:
                i14 = (-i17) - i11;
                int i19 = i18;
                i18 = i14;
                i13 = i19;
                break;
            case 5:
                i18 = i16 + i11;
                i14 = i17 + i11;
                int i110 = i18;
                i18 = i14;
                i13 = i110;
                break;
            case 6:
                i18 = i16 + i11;
                i14 = (-i17) - i11;
                int i111 = i18;
                i18 = i14;
                i13 = i111;
                break;
            case 7:
                i18 = i17 + i11;
                i15 = -i16;
                i13 = i15 - i11;
                break;
            case 8:
                i15 = -i16;
                i18 = (-i17) - i11;
                i13 = i15 - i11;
                break;
        }
        if (auVar == au.BELOW_CENTER || auVar == au.ABOVE_CENTER) {
            if (i12 == 0) {
                throw null;
            }
            if (i12 == 2) {
                i18 = ((i7 - i9) / 2) - 10;
            } else if (i12 == 3) {
                i18 = ((i9 - i7) / 2) + 10;
            }
        }
        bVar.g(i18, i13, 0.0d, i7 / 2.0f, i8 / 2.0f);
    }

    static au b(com.google.android.libraries.navigation.internal.ace.ec ecVar) {
        com.google.android.libraries.navigation.internal.ps.d[] dVarArr = com.google.android.libraries.navigation.internal.ps.d.f32669a;
        char c7 = '\t';
        switch (ecVar) {
            case BOTTOM_RIGHT_TO_TOP_LEFT:
                c7 = '\n';
                break;
            case BOTTOM_RIGHT_TO_TOP_RIGHT:
            case BOTTOM_CENTER_TO_TOP_CENTER:
            case BOTTOM_LEFT_TO_TOP_LEFT:
                break;
            case BOTTOM_LEFT_TO_TOP_RIGHT:
                c7 = 11;
                break;
            case TOP_RIGHT_TO_TOP_LEFT:
            case CENTER_RIGHT_TO_CENTER_LEFT:
            case BOTTOM_RIGHT_TO_BOTTOM_LEFT:
                c7 = 6;
                break;
            case TOP_LEFT_TO_TOP_RIGHT:
            case CENTER_LEFT_TO_CENTER_RIGHT:
            case BOTTOM_LEFT_TO_BOTTOM_RIGHT:
                c7 = 7;
                break;
            case TOP_RIGHT_TO_BOTTOM_LEFT:
                c7 = 14;
                break;
            case TOP_RIGHT_TO_BOTTOM_RIGHT:
            case TOP_CENTER_TO_BOTTOM_CENTER:
            case TOP_LEFT_TO_BOTTOM_LEFT:
            default:
                c7 = '\r';
                break;
            case TOP_LEFT_TO_BOTTOM_RIGHT:
                c7 = 15;
                break;
        }
        com.google.android.libraries.navigation.internal.ps.d dVar = com.google.android.libraries.navigation.internal.ps.d.f32669a[c7];
        if (dVar == null) {
            return f31426a;
        }
        switch (dVar.f32671c) {
            case 5:
                return au.AT_CENTER;
            case 6:
                return au.LEFT_OF_CENTER;
            case 7:
                return au.RIGHT_OF_CENTER;
            case 8:
            case 12:
            default:
                throw new IllegalArgumentException("Unknown position");
            case 9:
                return au.ABOVE_CENTER;
            case 10:
                return au.TOP_LEFT;
            case 11:
                return au.TOP_RIGHT;
            case 13:
                return au.BELOW_CENTER;
            case 14:
                return au.BOTTOM_LEFT;
            case 15:
                return au.BOTTOM_RIGHT;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.pf.al, com.google.android.libraries.navigation.internal.pf.ai
    public final boolean H() {
        return (g() == null || this.A) ? false : true;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.al, com.google.android.libraries.navigation.internal.pf.ai
    public final boolean I() {
        return (h() == null || this.B) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0084  */
    /* JADX WARN: Code duplicated, block: B:21:0x008a  */
    public final void c(ej ejVar, com.google.android.libraries.navigation.internal.ps.ai aiVar, int i7, com.google.android.libraries.navigation.internal.ps.c cVar, ar arVar, com.google.android.libraries.navigation.internal.ps.d dVar, ar arVar2, ar arVar3, au auVar, au auVar2, boolean z6, boolean z7, com.google.android.libraries.geo.mapcore.renderer.ag agVar, com.google.android.libraries.navigation.internal.ph.d dVar2, com.google.android.libraries.navigation.internal.nu.o oVar, com.google.android.libraries.navigation.internal.yc.er erVar, com.google.android.libraries.navigation.internal.yc.er erVar2, boolean z8) {
        com.google.android.libraries.navigation.internal.acj.aq aqVarP;
        super.L(ejVar, i7, agVar, dVar2);
        this.f31431t = cVar;
        this.M = arVar;
        this.N = dVar;
        this.f31429r = arVar2;
        this.f31430s = arVar3;
        this.f31436y = auVar;
        this.f31437z = auVar2;
        this.T = z6;
        this.U = ejVar.ad();
        this.V = z7;
        this.f31432u = oVar;
        this.E = erVar;
        this.F = erVar2;
        this.Z = z8;
        this.A = arVar2 != null;
        this.B = arVar3 != null;
        this.f31433v = false;
        this.C = 1.0f;
        this.D = 1.0f;
        if (aiVar != null) {
            this.f31434w = aiVar.C;
            this.f31435x = aiVar.D;
            this.Q = aiVar.E;
            if (aiVar.o()) {
                this.S = aiVar.f32398z;
            }
            aqVarP = ejVar.p();
            if (aqVarP != null) {
                this.R = aqVarP.f12971d;
            } else {
                this.R = 0.0f;
            }
        }
        this.f31434w = 0.0f;
        this.f31435x = 0.0f;
        this.Q = 0.0f;
        this.S = H;
        aqVarP = ejVar.p();
        if (aqVarP != null) {
            this.R = aqVarP.f12971d;
        } else {
            this.R = 0.0f;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ai
    public final float d() {
        return this.L;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.al, com.google.android.libraries.navigation.internal.pf.ai
    public final com.google.android.libraries.navigation.internal.nu.o e() {
        return this.f31432u;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ai
    public final com.google.android.libraries.navigation.internal.pi.b f() {
        return this.f31428q;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.al, com.google.android.libraries.navigation.internal.pf.ai
    public final com.google.android.libraries.navigation.internal.pi.b g() {
        if (this.f31429r != null) {
            return this.J;
        }
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.al, com.google.android.libraries.navigation.internal.pf.ai
    public final com.google.android.libraries.navigation.internal.pi.b h() {
        if (this.f31430s != null) {
            return this.K;
        }
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ai
    public final void i(cu cuVar, com.google.android.libraries.navigation.internal.oj.t tVar) {
        float f7 = tVar.u().f30062k;
        this.ac = true;
        if (f7 >= this.f31350m || this.f31340c.am()) {
            aw awVar = cuVar.f31668l;
            awVar.a(this);
            ap apVarD = this.M.d();
            float[] fArr = cuVar.f31665i;
            float f8 = awVar.f31421e;
            float f9 = awVar.f31422f;
            if (!com.google.android.libraries.navigation.internal.oj.j.m(tVar, awVar.f31417a.f32601a, fArr)) {
                this.ac = false;
                return;
            }
            float f10 = fArr[0];
            float f11 = fArr[1];
            if (Q()) {
                this.aa = Math.toRadians(R(tVar.u(), awVar));
                this.M.j(f10, f11);
                return;
            }
            float fE = awVar.f31418b * com.google.android.libraries.navigation.internal.oj.j.e(tVar, awVar.f31417a.f32601a);
            com.google.android.libraries.geo.mapcore.api.model.bg bgVar = cuVar.f31659c;
            this.aa = M(tVar, f10, f11, awVar, cuVar.f31663g, fArr, this.ab);
            O(apVarD.f31367j, apVarD.f31368k, f8, f9, fE, this.ab, bgVar);
            float f12 = f10 + bgVar.f3713b;
            float f13 = f11 + bgVar.f3714c;
            this.M.j(f12, f13);
            synchronized (this.I) {
                try {
                    if (this.f31429r != null && this.A) {
                        com.google.android.libraries.geo.mapcore.api.model.bg bgVar2 = cuVar.f31660d;
                        com.google.android.libraries.geo.mapcore.api.model.bg.g(this.O, this.ab, bgVar2);
                        bgVar2.o(fE);
                        float f14 = bgVar2.f3713b;
                        float f15 = bgVar2.f3714c;
                        ar arVar = this.f31429r;
                        com.google.android.libraries.navigation.internal.ya.ar.q(arVar);
                        arVar.j(f14 + f12, f15 + f13);
                    }
                    if (this.f31430s != null && this.B) {
                        com.google.android.libraries.geo.mapcore.api.model.bg bgVar3 = cuVar.f31661e;
                        com.google.android.libraries.geo.mapcore.api.model.bg.g(this.P, this.ab, bgVar3);
                        bgVar3.o(fE);
                        float f16 = bgVar3.f3713b;
                        float f17 = bgVar3.f3714c;
                        ar arVar2 = this.f31430s;
                        com.google.android.libraries.navigation.internal.ya.ar.q(arVar2);
                        arVar2.j(f12 + f16, f13 + f17);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.L = this.M.b();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.pf.al
    protected final void j() {
        this.M.h();
        ar arVar = this.f31429r;
        if (arVar != null) {
            arVar.h();
        }
        ar arVar2 = this.f31430s;
        if (arVar2 != null) {
            arVar2.h();
        }
        int i7 = com.google.android.libraries.navigation.internal.yc.er.f39868d;
        com.google.android.libraries.navigation.internal.yc.er erVar = lr.f40142a;
        this.E = erVar;
        this.F = erVar;
        this.f31436y = null;
        this.T = false;
        this.A = false;
        this.B = false;
        this.f31433v = false;
        this.L = 0.0f;
        this.C = 1.0f;
        this.W = 0.0f;
        this.X = null;
        this.Y = null;
        this.D = 1.0f;
        super.j();
    }

    @Override // com.google.android.libraries.navigation.internal.pf.al, com.google.android.libraries.navigation.internal.pf.ai
    public final void k() {
        if (this.M.l()) {
            if ((this.f31429r == null || !this.A || this.f31429r.l()) && this.f31430s != null && this.B) {
                this.f31430s.l();
            }
        }
    }

    final void l(com.google.android.libraries.navigation.internal.nu.ba baVar, boolean z6) {
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("setTransformations");
        try {
            synchronized (this.f31427p) {
                if (z6) {
                    try {
                        this.f31433v = true;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if ((baVar.f29484b & 1) != 0) {
                    com.google.android.libraries.geo.mapcore.api.model.z zVar = this.f31431t.f32601a;
                    com.google.android.libraries.navigation.internal.aba.d dVar = baVar.f29485c;
                    double d7 = (dVar == null ? com.google.android.libraries.navigation.internal.aba.d.f8428a : dVar).f8432d;
                    if (dVar == null) {
                        dVar = com.google.android.libraries.navigation.internal.aba.d.f8428a;
                    }
                    zVar.L(d7, dVar.f8431c);
                }
                int i7 = baVar.f29484b;
                if ((i7 & 2) != 0) {
                    this.C = baVar.f29486d;
                }
                if ((i7 & 4) != 0) {
                    this.D = baVar.f29487e;
                }
                if ((i7 & 16) != 0) {
                    this.f31434w = com.google.android.libraries.navigation.internal.ps.ay.a(baVar.f29489g);
                }
                if ((i7 & 32) != 0) {
                    this.f31435x = com.google.android.libraries.navigation.internal.ps.ay.a(baVar.f29490h);
                }
                if ((i7 & 8) != 0) {
                    com.google.android.libraries.navigation.internal.nu.az azVar = baVar.f29488f;
                    if (azVar == null) {
                        azVar = com.google.android.libraries.navigation.internal.nu.az.f29473a;
                    }
                    int iA = com.google.android.libraries.navigation.internal.nu.ay.a(azVar.f29477d);
                    if (iA == 0) {
                        iA = com.google.android.libraries.navigation.internal.nu.ay.f29469a;
                    }
                    int i8 = com.google.android.libraries.navigation.internal.nu.ay.f29469a;
                    if (iA != i8) {
                        com.google.android.libraries.navigation.internal.ps.c cVar = this.f31431t;
                        com.google.android.libraries.navigation.internal.nu.az azVar2 = baVar.f29488f;
                        float f7 = (azVar2 == null ? com.google.android.libraries.navigation.internal.nu.az.f29473a : azVar2).f29476c;
                        if (azVar2 == null) {
                            azVar2 = com.google.android.libraries.navigation.internal.nu.az.f29473a;
                        }
                        int iA2 = com.google.android.libraries.navigation.internal.nu.ay.a(azVar2.f29477d);
                        if (iA2 != 0) {
                            i8 = iA2;
                        }
                        int i9 = i8 - 1;
                        if (i8 == 0) {
                            throw null;
                        }
                        cVar.f32603c = i9 != 1 ? 2 : 1;
                        cVar.f32602b = f7;
                    }
                }
            }
            if (dVarB != null) {
                Trace.endSection();
            }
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

    @Override // com.google.android.libraries.navigation.internal.pf.al, com.google.android.libraries.navigation.internal.pf.ai
    public final void m(boolean z6) {
        this.A = z6;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.al, com.google.android.libraries.navigation.internal.pf.ai
    public final void n(boolean z6) {
        this.B = z6;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.al, com.google.android.libraries.navigation.internal.pf.ai
    public final void o(ai aiVar) {
        ar arVar;
        ar arVar2;
        if (aiVar instanceof ax) {
            ax axVar = (ax) aiVar;
            this.M.g(axVar.M, this.f31344g);
            ar arVar3 = this.f31429r;
            if (arVar3 != null && (arVar2 = axVar.f31429r) != null) {
                arVar3.g(arVar2, this.f31344g);
            }
            ar arVar4 = this.f31430s;
            if (arVar4 == null || (arVar = axVar.f31430s) == null) {
                return;
            }
            arVar4.g(arVar, this.f31344g);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.pf.al, com.google.android.libraries.navigation.internal.pf.ai
    public final boolean p() {
        if (this.M.f31379e) {
            return true;
        }
        ar arVar = this.f31429r;
        if (arVar != null && arVar.f31379e) {
            return true;
        }
        ar arVar2 = this.f31430s;
        return arVar2 != null && arVar2.f31379e;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.al, com.google.android.libraries.navigation.internal.pf.ai
    public final boolean r() {
        return this.T;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0092, code lost:
    
        if (r1.p(r23, r25, r4, r8, r7, r17, r22.f31342e, r24) != false) goto L56;
     */
    @Override // com.google.android.libraries.navigation.internal.pf.ai
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean s(com.google.android.libraries.navigation.internal.pf.cu r23, com.google.android.libraries.navigation.internal.oj.t r24, com.google.android.libraries.geo.mapcore.renderer.LabelRenderer r25) {
        /*
            Method dump skipped, instruction units count: 374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.libraries.navigation.internal.pf.ax.s(com.google.android.libraries.navigation.internal.pf.cu, com.google.android.libraries.navigation.internal.oj.t, com.google.android.libraries.geo.mapcore.renderer.LabelRenderer):boolean");
    }

    final boolean t(bi biVar) {
        return this.M.r(biVar);
    }

    @Override // com.google.android.libraries.navigation.internal.pf.ai
    public final boolean u(cu cuVar, com.google.android.libraries.navigation.internal.oj.t tVar) {
        float f7;
        cuVar.f31668l.a(this);
        N(cuVar.f31668l.f31418b);
        aw awVar = cuVar.f31668l;
        com.google.android.libraries.geo.mapcore.api.model.z zVar = awVar.f31417a.f32601a;
        float[] fArr = cuVar.f31665i;
        float f8 = awVar.f31421e;
        float f9 = awVar.f31422f;
        float fE = awVar.f31418b;
        if (!com.google.android.libraries.navigation.internal.oj.j.m(tVar, zVar, fArr)) {
            return false;
        }
        com.google.android.libraries.geo.mapcore.api.model.bg bgVar = cuVar.f31657a;
        com.google.android.libraries.geo.mapcore.api.model.bg bgVar2 = cuVar.f31658b;
        com.google.android.libraries.geo.mapcore.api.model.bg bgVar3 = cuVar.f31659c;
        com.google.android.libraries.geo.mapcore.api.model.bg bgVar4 = cuVar.f31660d;
        com.google.android.libraries.geo.mapcore.api.model.bg bgVar5 = cuVar.f31661e;
        bgVar.p(fArr[0], fArr[1]);
        if (!tVar.a().f29971i) {
            fE *= com.google.android.libraries.navigation.internal.oj.j.e(tVar, zVar);
            N(fE);
        }
        float f10 = fE;
        if (awVar.f31417a.c()) {
            double dM = M(tVar, bgVar.f3713b, bgVar.f3714c, awVar, cuVar.f31663g, fArr, bgVar3);
            O(this.M.c(), this.M.a(), f8, f9, f10, bgVar3, bgVar2);
            com.google.android.libraries.geo.mapcore.api.model.bg.j(bgVar, bgVar2, bgVar);
            com.google.android.libraries.navigation.internal.pi.b bVar = this.f31428q;
            bVar.g(bgVar.f3713b, bgVar.f3714c, dM, bVar.b(), bVar.a());
            if (this.f31429r != null) {
                com.google.android.libraries.geo.mapcore.api.model.bg.g(this.O, bgVar3, bgVar4);
                f7 = f10;
                bgVar4.o(f7);
                com.google.android.libraries.geo.mapcore.api.model.bg.j(bgVar4, bgVar, bgVar4);
                com.google.android.libraries.navigation.internal.pi.b bVar2 = this.J;
                bVar2.g(bgVar4.f3713b, bgVar4.f3714c, dM, bVar2.b(), bVar2.a());
            } else {
                f7 = f10;
            }
            if (this.f31430s != null) {
                com.google.android.libraries.geo.mapcore.api.model.bg.g(this.P, bgVar3, bgVar5);
                bgVar5.o(f7);
                com.google.android.libraries.geo.mapcore.api.model.bg.j(bgVar5, bgVar, bgVar5);
                com.google.android.libraries.navigation.internal.pi.b bVar3 = this.K;
                bVar3.g(bgVar5.f3713b, bgVar5.f3714c, dM, bVar3.b(), bVar3.a());
                return true;
            }
        } else {
            float fC = this.M.c();
            float fA = this.M.a();
            float fA2 = this.N.a();
            float f11 = ((fA2 * f10) * fC) / 2.0f;
            bgVar2.p(f11 + (f8 * f10), (((this.N.b() * f10) * fA) / 2.0f) + (f9 * f10));
            com.google.android.libraries.geo.mapcore.api.model.bg.r(bgVar, this.f31428q.f31904a, bgVar);
            com.google.android.libraries.geo.mapcore.api.model.bg.j(bgVar, bgVar2, bgVar);
            this.f31428q.c(bgVar);
            if (this.f31429r != null) {
                this.J.c(bgVar);
            }
            if (this.f31430s != null) {
                this.K.c(bgVar);
                return true;
            }
        }
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.pf.al, com.google.android.libraries.navigation.internal.pf.ai
    public final long v(int i7) {
        ar arVar = this.M;
        long jQ = arVar != null ? arVar.q(i7) : 0L;
        ar arVar2 = this.f31429r;
        return Math.max(jQ, arVar2 != null ? arVar2.q(i7) : 0L);
    }

    @Override // com.google.android.libraries.navigation.internal.pf.al, com.google.android.libraries.navigation.internal.pz.ao
    public final int w(com.google.android.libraries.navigation.internal.pz.x xVar, boolean z6, com.google.android.libraries.geo.mapcore.api.model.z zVar) {
        com.google.android.libraries.navigation.internal.nu.o oVar;
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("intersects");
        try {
            int i7 = 1;
            if (this.T && (!this.f31340c.ah() || (oVar = this.f31432u) == null || oVar.ar())) {
                synchronized (this.f31427p) {
                    zVar.U(this.f31431t.f32601a);
                }
                if (this.M.m(xVar)) {
                    i7 = 2;
                } else if (this.f31429r != null && this.A && z6 && this.f31429r.k(xVar)) {
                    i7 = 3;
                } else if (this.f31430s != null && this.B && this.f31430s.k(xVar)) {
                    i7 = 4;
                }
            }
            if (dVarB != null) {
                Trace.endSection();
            }
            return i7;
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

    final void x(int i7) {
        ar arVar = this.f31429r;
        if (arVar != null) {
            arVar.v(i7);
        }
    }

    final void y(int i7) {
        ar arVar = this.f31430s;
        if (arVar != null) {
            arVar.v(i7);
        }
    }
}

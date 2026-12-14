package org.joda.time.chrono;

import java.io.IOException;
import java.io.ObjectInputStream;
import org.joda.time.DateTimeZone;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a extends b {
    private static final long serialVersionUID = -6728465968995518215L;
    private transient org.joda.time.c A0;
    private transient org.joda.time.c B0;
    private transient org.joda.time.c C0;
    private transient org.joda.time.c D0;
    private transient org.joda.time.c E0;
    private transient org.joda.time.c F0;
    private transient org.joda.time.c G0;
    private transient org.joda.time.c H0;
    private transient org.joda.time.c I0;
    private transient org.joda.time.c J0;
    private transient org.joda.time.c K0;
    private transient org.joda.time.c L0;
    private transient org.joda.time.c M0;
    private transient org.joda.time.c N0;
    private transient org.joda.time.c O0;
    private transient int P0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final org.joda.time.a f59478b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final Object f59479f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private transient org.joda.time.g f59480g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private transient org.joda.time.g f59481h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private transient org.joda.time.g f59482i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private transient org.joda.time.g f59483j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private transient org.joda.time.g f59484k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private transient org.joda.time.g f59485l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private transient org.joda.time.g f59486m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private transient org.joda.time.g f59487n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private transient org.joda.time.g f59488o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private transient org.joda.time.g f59489p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private transient org.joda.time.g f59490q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private transient org.joda.time.g f59491r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private transient org.joda.time.c f59492s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private transient org.joda.time.c f59493t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private transient org.joda.time.c f59494u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private transient org.joda.time.c f59495v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private transient org.joda.time.c f59496w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private transient org.joda.time.c f59497x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private transient org.joda.time.c f59498y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private transient org.joda.time.c f59499z0;

    /* JADX INFO: renamed from: org.joda.time.chrono.a$a, reason: collision with other inner class name */
    public static final class C0324a {
        public org.joda.time.c A;
        public org.joda.time.c B;
        public org.joda.time.c C;
        public org.joda.time.c D;
        public org.joda.time.c E;
        public org.joda.time.c F;
        public org.joda.time.c G;
        public org.joda.time.c H;
        public org.joda.time.c I;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public org.joda.time.g f59500a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public org.joda.time.g f59501b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public org.joda.time.g f59502c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public org.joda.time.g f59503d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public org.joda.time.g f59504e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public org.joda.time.g f59505f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public org.joda.time.g f59506g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public org.joda.time.g f59507h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public org.joda.time.g f59508i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public org.joda.time.g f59509j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public org.joda.time.g f59510k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public org.joda.time.g f59511l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public org.joda.time.c f59512m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public org.joda.time.c f59513n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public org.joda.time.c f59514o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public org.joda.time.c f59515p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public org.joda.time.c f59516q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public org.joda.time.c f59517r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public org.joda.time.c f59518s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public org.joda.time.c f59519t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public org.joda.time.c f59520u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public org.joda.time.c f59521v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public org.joda.time.c f59522w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public org.joda.time.c f59523x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public org.joda.time.c f59524y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public org.joda.time.c f59525z;

        C0324a() {
        }

        private static boolean b(org.joda.time.c cVar) {
            if (cVar == null) {
                return false;
            }
            return cVar.q();
        }

        private static boolean c(org.joda.time.g gVar) {
            if (gVar == null) {
                return false;
            }
            return gVar.l();
        }

        public void a(org.joda.time.a aVar) {
            org.joda.time.g gVarV = aVar.v();
            if (c(gVarV)) {
                this.f59500a = gVarV;
            }
            org.joda.time.g gVarF = aVar.F();
            if (c(gVarF)) {
                this.f59501b = gVarF;
            }
            org.joda.time.g gVarA = aVar.A();
            if (c(gVarA)) {
                this.f59502c = gVarA;
            }
            org.joda.time.g gVarU = aVar.u();
            if (c(gVarU)) {
                this.f59503d = gVarU;
            }
            org.joda.time.g gVarR = aVar.r();
            if (c(gVarR)) {
                this.f59504e = gVarR;
            }
            org.joda.time.g gVarM = aVar.m();
            if (c(gVarM)) {
                this.f59505f = gVarM;
            }
            org.joda.time.g gVarH = aVar.H();
            if (c(gVarH)) {
                this.f59506g = gVarH;
            }
            org.joda.time.g gVarK = aVar.K();
            if (c(gVarK)) {
                this.f59507h = gVarK;
            }
            org.joda.time.g gVarC = aVar.C();
            if (c(gVarC)) {
                this.f59508i = gVarC;
            }
            org.joda.time.g gVarQ = aVar.Q();
            if (c(gVarQ)) {
                this.f59509j = gVarQ;
            }
            org.joda.time.g gVarF2 = aVar.f();
            if (c(gVarF2)) {
                this.f59510k = gVarF2;
            }
            org.joda.time.g gVarO = aVar.o();
            if (c(gVarO)) {
                this.f59511l = gVarO;
            }
            org.joda.time.c cVarX = aVar.x();
            if (b(cVarX)) {
                this.f59512m = cVarX;
            }
            org.joda.time.c cVarW = aVar.w();
            if (b(cVarW)) {
                this.f59513n = cVarW;
            }
            org.joda.time.c cVarE = aVar.E();
            if (b(cVarE)) {
                this.f59514o = cVarE;
            }
            org.joda.time.c cVarD = aVar.D();
            if (b(cVarD)) {
                this.f59515p = cVarD;
            }
            org.joda.time.c cVarZ = aVar.z();
            if (b(cVarZ)) {
                this.f59516q = cVarZ;
            }
            org.joda.time.c cVarY = aVar.y();
            if (b(cVarY)) {
                this.f59517r = cVarY;
            }
            org.joda.time.c cVarS = aVar.s();
            if (b(cVarS)) {
                this.f59518s = cVarS;
            }
            org.joda.time.c cVarH = aVar.h();
            if (b(cVarH)) {
                this.f59519t = cVarH;
            }
            org.joda.time.c cVarT = aVar.t();
            if (b(cVarT)) {
                this.f59520u = cVarT;
            }
            org.joda.time.c cVarI = aVar.i();
            if (b(cVarI)) {
                this.f59521v = cVarI;
            }
            org.joda.time.c cVarQ = aVar.q();
            if (b(cVarQ)) {
                this.f59522w = cVarQ;
            }
            org.joda.time.c cVarK = aVar.k();
            if (b(cVarK)) {
                this.f59523x = cVarK;
            }
            org.joda.time.c cVarJ = aVar.j();
            if (b(cVarJ)) {
                this.f59524y = cVarJ;
            }
            org.joda.time.c cVarL = aVar.l();
            if (b(cVarL)) {
                this.f59525z = cVarL;
            }
            org.joda.time.c cVarG = aVar.G();
            if (b(cVarG)) {
                this.A = cVarG;
            }
            org.joda.time.c cVarI2 = aVar.I();
            if (b(cVarI2)) {
                this.B = cVarI2;
            }
            org.joda.time.c cVarJ2 = aVar.J();
            if (b(cVarJ2)) {
                this.C = cVarJ2;
            }
            org.joda.time.c cVarB = aVar.B();
            if (b(cVarB)) {
                this.D = cVarB;
            }
            org.joda.time.c cVarN = aVar.N();
            if (b(cVarN)) {
                this.E = cVarN;
            }
            org.joda.time.c cVarP = aVar.P();
            if (b(cVarP)) {
                this.F = cVarP;
            }
            org.joda.time.c cVarO = aVar.O();
            if (b(cVarO)) {
                this.G = cVarO;
            }
            org.joda.time.c cVarG2 = aVar.g();
            if (b(cVarG2)) {
                this.H = cVarG2;
            }
            org.joda.time.c cVarN2 = aVar.n();
            if (b(cVarN2)) {
                this.I = cVarN2;
            }
        }
    }

    protected a(org.joda.time.a aVar, Object obj) {
        this.f59478b = aVar;
        this.f59479f0 = obj;
        U();
    }

    private void U() {
        C0324a c0324a = new C0324a();
        org.joda.time.a aVar = this.f59478b;
        if (aVar != null) {
            c0324a.a(aVar);
        }
        R(c0324a);
        org.joda.time.g gVarV = c0324a.f59500a;
        if (gVarV == null) {
            gVarV = super.v();
        }
        this.f59480g0 = gVarV;
        org.joda.time.g gVarF = c0324a.f59501b;
        if (gVarF == null) {
            gVarF = super.F();
        }
        this.f59481h0 = gVarF;
        org.joda.time.g gVarA = c0324a.f59502c;
        if (gVarA == null) {
            gVarA = super.A();
        }
        this.f59482i0 = gVarA;
        org.joda.time.g gVarU = c0324a.f59503d;
        if (gVarU == null) {
            gVarU = super.u();
        }
        this.f59483j0 = gVarU;
        org.joda.time.g gVarR = c0324a.f59504e;
        if (gVarR == null) {
            gVarR = super.r();
        }
        this.f59484k0 = gVarR;
        org.joda.time.g gVarM = c0324a.f59505f;
        if (gVarM == null) {
            gVarM = super.m();
        }
        this.f59485l0 = gVarM;
        org.joda.time.g gVarH = c0324a.f59506g;
        if (gVarH == null) {
            gVarH = super.H();
        }
        this.f59486m0 = gVarH;
        org.joda.time.g gVarK = c0324a.f59507h;
        if (gVarK == null) {
            gVarK = super.K();
        }
        this.f59487n0 = gVarK;
        org.joda.time.g gVarC = c0324a.f59508i;
        if (gVarC == null) {
            gVarC = super.C();
        }
        this.f59488o0 = gVarC;
        org.joda.time.g gVarQ = c0324a.f59509j;
        if (gVarQ == null) {
            gVarQ = super.Q();
        }
        this.f59489p0 = gVarQ;
        org.joda.time.g gVarF2 = c0324a.f59510k;
        if (gVarF2 == null) {
            gVarF2 = super.f();
        }
        this.f59490q0 = gVarF2;
        org.joda.time.g gVarO = c0324a.f59511l;
        if (gVarO == null) {
            gVarO = super.o();
        }
        this.f59491r0 = gVarO;
        org.joda.time.c cVarX = c0324a.f59512m;
        if (cVarX == null) {
            cVarX = super.x();
        }
        this.f59492s0 = cVarX;
        org.joda.time.c cVarW = c0324a.f59513n;
        if (cVarW == null) {
            cVarW = super.w();
        }
        this.f59493t0 = cVarW;
        org.joda.time.c cVarE = c0324a.f59514o;
        if (cVarE == null) {
            cVarE = super.E();
        }
        this.f59494u0 = cVarE;
        org.joda.time.c cVarD = c0324a.f59515p;
        if (cVarD == null) {
            cVarD = super.D();
        }
        this.f59495v0 = cVarD;
        org.joda.time.c cVarZ = c0324a.f59516q;
        if (cVarZ == null) {
            cVarZ = super.z();
        }
        this.f59496w0 = cVarZ;
        org.joda.time.c cVarY = c0324a.f59517r;
        if (cVarY == null) {
            cVarY = super.y();
        }
        this.f59497x0 = cVarY;
        org.joda.time.c cVarS = c0324a.f59518s;
        if (cVarS == null) {
            cVarS = super.s();
        }
        this.f59498y0 = cVarS;
        org.joda.time.c cVarH = c0324a.f59519t;
        if (cVarH == null) {
            cVarH = super.h();
        }
        this.f59499z0 = cVarH;
        org.joda.time.c cVarT = c0324a.f59520u;
        if (cVarT == null) {
            cVarT = super.t();
        }
        this.A0 = cVarT;
        org.joda.time.c cVarI = c0324a.f59521v;
        if (cVarI == null) {
            cVarI = super.i();
        }
        this.B0 = cVarI;
        org.joda.time.c cVarQ = c0324a.f59522w;
        if (cVarQ == null) {
            cVarQ = super.q();
        }
        this.C0 = cVarQ;
        org.joda.time.c cVarK = c0324a.f59523x;
        if (cVarK == null) {
            cVarK = super.k();
        }
        this.D0 = cVarK;
        org.joda.time.c cVarJ = c0324a.f59524y;
        if (cVarJ == null) {
            cVarJ = super.j();
        }
        this.E0 = cVarJ;
        org.joda.time.c cVarL = c0324a.f59525z;
        if (cVarL == null) {
            cVarL = super.l();
        }
        this.F0 = cVarL;
        org.joda.time.c cVarG = c0324a.A;
        if (cVarG == null) {
            cVarG = super.G();
        }
        this.G0 = cVarG;
        org.joda.time.c cVarI2 = c0324a.B;
        if (cVarI2 == null) {
            cVarI2 = super.I();
        }
        this.H0 = cVarI2;
        org.joda.time.c cVarJ2 = c0324a.C;
        if (cVarJ2 == null) {
            cVarJ2 = super.J();
        }
        this.I0 = cVarJ2;
        org.joda.time.c cVarB = c0324a.D;
        if (cVarB == null) {
            cVarB = super.B();
        }
        this.J0 = cVarB;
        org.joda.time.c cVarN = c0324a.E;
        if (cVarN == null) {
            cVarN = super.N();
        }
        this.K0 = cVarN;
        org.joda.time.c cVarP = c0324a.F;
        if (cVarP == null) {
            cVarP = super.P();
        }
        this.L0 = cVarP;
        org.joda.time.c cVarO = c0324a.G;
        if (cVarO == null) {
            cVarO = super.O();
        }
        this.M0 = cVarO;
        org.joda.time.c cVarG2 = c0324a.H;
        if (cVarG2 == null) {
            cVarG2 = super.g();
        }
        this.N0 = cVarG2;
        org.joda.time.c cVarN2 = c0324a.I;
        if (cVarN2 == null) {
            cVarN2 = super.n();
        }
        this.O0 = cVarN2;
        org.joda.time.a aVar2 = this.f59478b;
        int i7 = 0;
        if (aVar2 != null) {
            int i8 = ((this.f59498y0 == aVar2.s() && this.f59496w0 == this.f59478b.z() && this.f59494u0 == this.f59478b.E() && this.f59492s0 == this.f59478b.x()) ? 1 : 0) | (this.f59493t0 == this.f59478b.w() ? 2 : 0);
            if (this.K0 == this.f59478b.N() && this.J0 == this.f59478b.B() && this.E0 == this.f59478b.j()) {
                i7 = 4;
            }
            i7 |= i8;
        }
        this.P0 = i7;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        U();
    }

    @Override // org.joda.time.chrono.b, org.joda.time.a
    public final org.joda.time.g A() {
        return this.f59482i0;
    }

    @Override // org.joda.time.chrono.b, org.joda.time.a
    public final org.joda.time.c B() {
        return this.J0;
    }

    @Override // org.joda.time.chrono.b, org.joda.time.a
    public final org.joda.time.g C() {
        return this.f59488o0;
    }

    @Override // org.joda.time.chrono.b, org.joda.time.a
    public final org.joda.time.c D() {
        return this.f59495v0;
    }

    @Override // org.joda.time.chrono.b, org.joda.time.a
    public final org.joda.time.c E() {
        return this.f59494u0;
    }

    @Override // org.joda.time.chrono.b, org.joda.time.a
    public final org.joda.time.g F() {
        return this.f59481h0;
    }

    @Override // org.joda.time.chrono.b, org.joda.time.a
    public final org.joda.time.c G() {
        return this.G0;
    }

    @Override // org.joda.time.chrono.b, org.joda.time.a
    public final org.joda.time.g H() {
        return this.f59486m0;
    }

    @Override // org.joda.time.chrono.b, org.joda.time.a
    public final org.joda.time.c I() {
        return this.H0;
    }

    @Override // org.joda.time.chrono.b, org.joda.time.a
    public final org.joda.time.c J() {
        return this.I0;
    }

    @Override // org.joda.time.chrono.b, org.joda.time.a
    public final org.joda.time.g K() {
        return this.f59487n0;
    }

    @Override // org.joda.time.chrono.b, org.joda.time.a
    public final org.joda.time.c N() {
        return this.K0;
    }

    @Override // org.joda.time.chrono.b, org.joda.time.a
    public final org.joda.time.c O() {
        return this.M0;
    }

    @Override // org.joda.time.chrono.b, org.joda.time.a
    public final org.joda.time.c P() {
        return this.L0;
    }

    @Override // org.joda.time.chrono.b, org.joda.time.a
    public final org.joda.time.g Q() {
        return this.f59489p0;
    }

    protected abstract void R(C0324a c0324a);

    protected final org.joda.time.a S() {
        return this.f59478b;
    }

    protected final Object T() {
        return this.f59479f0;
    }

    @Override // org.joda.time.chrono.b, org.joda.time.a
    public final org.joda.time.g f() {
        return this.f59490q0;
    }

    @Override // org.joda.time.chrono.b, org.joda.time.a
    public final org.joda.time.c g() {
        return this.N0;
    }

    @Override // org.joda.time.chrono.b, org.joda.time.a
    public final org.joda.time.c h() {
        return this.f59499z0;
    }

    @Override // org.joda.time.chrono.b, org.joda.time.a
    public final org.joda.time.c i() {
        return this.B0;
    }

    @Override // org.joda.time.chrono.b, org.joda.time.a
    public final org.joda.time.c j() {
        return this.E0;
    }

    @Override // org.joda.time.chrono.b, org.joda.time.a
    public final org.joda.time.c k() {
        return this.D0;
    }

    @Override // org.joda.time.chrono.b, org.joda.time.a
    public final org.joda.time.c l() {
        return this.F0;
    }

    @Override // org.joda.time.chrono.b, org.joda.time.a
    public final org.joda.time.g m() {
        return this.f59485l0;
    }

    @Override // org.joda.time.chrono.b, org.joda.time.a
    public final org.joda.time.c n() {
        return this.O0;
    }

    @Override // org.joda.time.chrono.b, org.joda.time.a
    public final org.joda.time.g o() {
        return this.f59491r0;
    }

    @Override // org.joda.time.a
    public DateTimeZone p() {
        org.joda.time.a aVar = this.f59478b;
        if (aVar != null) {
            return aVar.p();
        }
        return null;
    }

    @Override // org.joda.time.chrono.b, org.joda.time.a
    public final org.joda.time.c q() {
        return this.C0;
    }

    @Override // org.joda.time.chrono.b, org.joda.time.a
    public final org.joda.time.g r() {
        return this.f59484k0;
    }

    @Override // org.joda.time.chrono.b, org.joda.time.a
    public final org.joda.time.c s() {
        return this.f59498y0;
    }

    @Override // org.joda.time.chrono.b, org.joda.time.a
    public final org.joda.time.c t() {
        return this.A0;
    }

    @Override // org.joda.time.chrono.b, org.joda.time.a
    public final org.joda.time.g u() {
        return this.f59483j0;
    }

    @Override // org.joda.time.chrono.b, org.joda.time.a
    public final org.joda.time.g v() {
        return this.f59480g0;
    }

    @Override // org.joda.time.chrono.b, org.joda.time.a
    public final org.joda.time.c w() {
        return this.f59493t0;
    }

    @Override // org.joda.time.chrono.b, org.joda.time.a
    public final org.joda.time.c x() {
        return this.f59492s0;
    }

    @Override // org.joda.time.chrono.b, org.joda.time.a
    public final org.joda.time.c y() {
        return this.f59497x0;
    }

    @Override // org.joda.time.chrono.b, org.joda.time.a
    public final org.joda.time.c z() {
        return this.f59496w0;
    }
}

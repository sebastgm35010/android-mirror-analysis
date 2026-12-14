package org.joda.time.chrono;

import com.google.android.exoplayer2.analytics.AnalyticsListener;
import java.util.Locale;
import org.joda.time.DateTimeZone;

/* JADX INFO: loaded from: classes8.dex */
abstract class c extends org.joda.time.chrono.a {
    private static final org.joda.time.g S0;
    private static final org.joda.time.g T0;
    private static final org.joda.time.g U0;
    private static final org.joda.time.g V0;
    private static final org.joda.time.g W0;
    private static final org.joda.time.g X0;
    private static final org.joda.time.g Y0;
    private static final org.joda.time.c Z0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    private static final org.joda.time.c f59526a1;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private static final org.joda.time.c f59527b1;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    private static final org.joda.time.c f59528c1;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    private static final org.joda.time.c f59529d1;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    private static final org.joda.time.c f59530e1;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    private static final org.joda.time.c f59531f1;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    private static final org.joda.time.c f59532g1;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    private static final org.joda.time.c f59533h1;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private static final org.joda.time.c f59534i1;

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    private static final org.joda.time.c f59535j1;
    private static final long serialVersionUID = 8283225332206808863L;
    private final transient b[] Q0;
    private final int R0;

    private static class a extends g6.k {
        a() {
            super(org.joda.time.d.M(), c.W0, c.X0);
        }

        @Override // g6.b, org.joda.time.c
        public String e(int i7, Locale locale) {
            return m.h(locale).n(i7);
        }

        @Override // g6.b, org.joda.time.c
        public int i(Locale locale) {
            return m.h(locale).k();
        }

        @Override // g6.b, org.joda.time.c
        public long y(long j7, String str, Locale locale) {
            return x(j7, m.h(locale).m(str));
        }
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f59536a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f59537b;

        b(int i7, long j7) {
            this.f59536a = i7;
            this.f59537b = j7;
        }
    }

    static {
        org.joda.time.g gVar = g6.i.f47748b;
        S0 = gVar;
        g6.m mVar = new g6.m(org.joda.time.h.p(), 1000L);
        T0 = mVar;
        g6.m mVar2 = new g6.m(org.joda.time.h.n(), 60000L);
        U0 = mVar2;
        g6.m mVar3 = new g6.m(org.joda.time.h.l(), 3600000L);
        V0 = mVar3;
        g6.m mVar4 = new g6.m(org.joda.time.h.k(), 43200000L);
        W0 = mVar4;
        g6.m mVar5 = new g6.m(org.joda.time.h.g(), 86400000L);
        X0 = mVar5;
        Y0 = new g6.m(org.joda.time.h.q(), 604800000L);
        Z0 = new g6.k(org.joda.time.d.Q(), gVar, mVar);
        f59526a1 = new g6.k(org.joda.time.d.P(), gVar, mVar5);
        f59527b1 = new g6.k(org.joda.time.d.V(), mVar, mVar2);
        f59528c1 = new g6.k(org.joda.time.d.U(), mVar, mVar5);
        f59529d1 = new g6.k(org.joda.time.d.S(), mVar2, mVar3);
        f59530e1 = new g6.k(org.joda.time.d.R(), mVar2, mVar5);
        g6.k kVar = new g6.k(org.joda.time.d.N(), mVar3, mVar5);
        f59531f1 = kVar;
        g6.k kVar2 = new g6.k(org.joda.time.d.O(), mVar3, mVar4);
        f59532g1 = kVar2;
        f59533h1 = new g6.r(kVar, org.joda.time.d.D());
        f59534i1 = new g6.r(kVar2, org.joda.time.d.E());
        f59535j1 = new a();
    }

    c(org.joda.time.a aVar, Object obj, int i7) {
        super(aVar, obj);
        this.Q0 = new b[1024];
        if (i7 >= 1 && i7 <= 7) {
            this.R0 = i7;
            return;
        }
        throw new IllegalArgumentException("Invalid min days in first week: " + i7);
    }

    private b C0(int i7) {
        b[] bVarArr = this.Q0;
        int i8 = i7 & AnalyticsListener.EVENT_DRM_KEYS_LOADED;
        b bVar = bVarArr[i8];
        if (bVar != null && bVar.f59536a == i7) {
            return bVar;
        }
        b bVar2 = new b(i7, X(i7));
        this.Q0[i8] = bVar2;
        return bVar2;
    }

    int A0(long j7) {
        int iB0 = B0(j7);
        int iY0 = y0(j7, iB0);
        if (iY0 == 1) {
            return B0(j7 + 604800000);
        }
        return iY0 > 51 ? B0(j7 - 1209600000) : iB0;
    }

    int B0(long j7) {
        long jB0 = b0();
        long jY = (j7 >> 1) + Y();
        if (jY < 0) {
            jY = (jY - jB0) + 1;
        }
        int i7 = (int) (jY / jB0);
        long jD0 = D0(i7);
        long j8 = j7 - jD0;
        if (j8 < 0) {
            return i7 - 1;
        }
        if (j8 >= 31536000000L) {
            return jD0 + (H0(i7) ? 31622400000L : 31536000000L) <= j7 ? i7 + 1 : i7;
        }
        return i7;
    }

    long D0(int i7) {
        return C0(i7).f59537b;
    }

    long E0(int i7, int i8, int i9) {
        return D0(i7) + w0(i7, i8) + (((long) (i9 - 1)) * 86400000);
    }

    long F0(int i7, int i8) {
        return D0(i7) + w0(i7, i8);
    }

    abstract boolean G0(long j7);

    abstract boolean H0(int i7);

    abstract long I0(long j7, int i7);

    @Override // org.joda.time.chrono.a
    protected void R(org.joda.time.chrono.a.C0324a c0324a) {
        c0324a.f59500a = S0;
        c0324a.f59501b = T0;
        c0324a.f59502c = U0;
        c0324a.f59503d = V0;
        c0324a.f59504e = W0;
        c0324a.f59505f = X0;
        c0324a.f59506g = Y0;
        c0324a.f59512m = Z0;
        c0324a.f59513n = f59526a1;
        c0324a.f59514o = f59527b1;
        c0324a.f59515p = f59528c1;
        c0324a.f59516q = f59529d1;
        c0324a.f59517r = f59530e1;
        c0324a.f59518s = f59531f1;
        c0324a.f59520u = f59532g1;
        c0324a.f59519t = f59533h1;
        c0324a.f59521v = f59534i1;
        c0324a.f59522w = f59535j1;
        j jVar = new j(this);
        c0324a.E = jVar;
        o oVar = new o(jVar, this);
        c0324a.F = oVar;
        g6.f fVar = new g6.f(new g6.j(oVar, 99), org.joda.time.d.C(), 100);
        c0324a.H = fVar;
        c0324a.f59510k = fVar.g();
        c0324a.G = new g6.j(new g6.n((g6.f) c0324a.H), org.joda.time.d.a0(), 1);
        c0324a.I = new l(this);
        c0324a.f59523x = new k(this, c0324a.f59505f);
        c0324a.f59524y = new d(this, c0324a.f59505f);
        c0324a.f59525z = new e(this, c0324a.f59505f);
        c0324a.D = new n(this);
        c0324a.B = new i(this);
        c0324a.A = new h(this, c0324a.f59506g);
        c0324a.C = new g6.j(new g6.n(c0324a.B, c0324a.f59510k, org.joda.time.d.Y(), 100), org.joda.time.d.Y(), 1);
        c0324a.f59509j = c0324a.E.g();
        c0324a.f59508i = c0324a.D.g();
        c0324a.f59507h = c0324a.B.g();
    }

    abstract long X(int i7);

    abstract long Y();

    abstract long Z();

    abstract long a0();

    abstract long b0();

    int c0(long j7) {
        int iB0 = B0(j7);
        return e0(j7, iB0, v0(j7, iB0));
    }

    int d0(long j7, int i7) {
        return e0(j7, i7, v0(j7, i7));
    }

    int e0(long j7, int i7, int i8) {
        return ((int) ((j7 - (D0(i7) + w0(i7, i8))) / 86400000)) + 1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        return t0() == cVar.t0() && p().equals(cVar.p());
    }

    int f0(long j7) {
        long j8;
        if (j7 >= 0) {
            j8 = j7 / 86400000;
        } else {
            j8 = (j7 - 86399999) / 86400000;
            if (j8 < -3) {
                return ((int) ((j8 + 4) % 7)) + 7;
            }
        }
        return ((int) ((j8 + 3) % 7)) + 1;
    }

    int g0(long j7) {
        return h0(j7, B0(j7));
    }

    int h0(long j7, int i7) {
        return ((int) ((j7 - D0(i7)) / 86400000)) + 1;
    }

    public int hashCode() {
        return (getClass().getName().hashCode() * 11) + p().hashCode() + t0();
    }

    int i0() {
        return 31;
    }

    int j0(long j7) {
        int iB0 = B0(j7);
        return n0(iB0, v0(j7, iB0));
    }

    abstract int k0(long j7, int i7);

    int l0(int i7) {
        return H0(i7) ? 366 : 365;
    }

    int m0() {
        return 366;
    }

    abstract int n0(int i7, int i8);

    long o0(int i7) {
        long jD0 = D0(i7);
        int iF0 = f0(jD0);
        return iF0 > 8 - this.R0 ? jD0 + (((long) (8 - iF0)) * 86400000) : jD0 - (((long) (iF0 - 1)) * 86400000);
    }

    @Override // org.joda.time.chrono.a, org.joda.time.a
    public DateTimeZone p() {
        org.joda.time.a aVarS = S();
        return aVarS != null ? aVarS.p() : DateTimeZone.UTC;
    }

    int p0() {
        return 12;
    }

    abstract int q0();

    int r0(long j7) {
        return j7 >= 0 ? (int) (j7 % 86400000) : ((int) ((j7 + 1) % 86400000)) + 86399999;
    }

    abstract int s0();

    public int t0() {
        return this.R0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(60);
        String name = getClass().getName();
        int iLastIndexOf = name.lastIndexOf(46);
        if (iLastIndexOf >= 0) {
            name = name.substring(iLastIndexOf + 1);
        }
        sb.append(name);
        sb.append('[');
        DateTimeZone dateTimeZoneP = p();
        if (dateTimeZoneP != null) {
            sb.append(dateTimeZoneP.getID());
        }
        if (t0() != 4) {
            sb.append(",mdfw=");
            sb.append(t0());
        }
        sb.append(']');
        return sb.toString();
    }

    int u0(long j7) {
        return v0(j7, B0(j7));
    }

    abstract int v0(long j7, int i7);

    abstract long w0(int i7, int i8);

    int x0(long j7) {
        return y0(j7, B0(j7));
    }

    int y0(long j7, int i7) {
        long jO0 = o0(i7);
        if (j7 < jO0) {
            return z0(i7 - 1);
        }
        if (j7 >= o0(i7 + 1)) {
            return 1;
        }
        return ((int) ((j7 - jO0) / 604800000)) + 1;
    }

    int z0(int i7) {
        return (int) ((o0(i7 + 1) - o0(i7)) / 604800000);
    }
}

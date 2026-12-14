package org.joda.time.chrono;

import com.mapbox.search.result.SearchAddress;
import java.util.HashMap;
import java.util.Locale;
import org.joda.time.DateTimeZone;

/* JADX INFO: loaded from: classes8.dex */
public final class r extends org.joda.time.chrono.a {
    private static final long serialVersionUID = -1079258847191166848L;

    static final class a extends g6.b {

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        final org.joda.time.c f59572f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        final DateTimeZone f59573g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        final org.joda.time.g f59574h0;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        final boolean f59575i0;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        final org.joda.time.g f59576j0;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        final org.joda.time.g f59577k0;

        a(org.joda.time.c cVar, DateTimeZone dateTimeZone, org.joda.time.g gVar, org.joda.time.g gVar2, org.joda.time.g gVar3) {
            super(cVar.n());
            if (!cVar.q()) {
                throw new IllegalArgumentException();
            }
            this.f59572f0 = cVar;
            this.f59573g0 = dateTimeZone;
            this.f59574h0 = gVar;
            this.f59575i0 = r.Y(gVar);
            this.f59576j0 = gVar2;
            this.f59577k0 = gVar3;
        }

        private int C(long j7) {
            int offset = this.f59573g0.getOffset(j7);
            long j8 = offset;
            if (((j7 + j8) ^ j7) >= 0 || (j7 ^ j8) < 0) {
                return offset;
            }
            throw new ArithmeticException("Adding time zone offset caused overflow");
        }

        @Override // g6.b, org.joda.time.c
        public long a(long j7, int i7) {
            if (this.f59575i0) {
                long jC = C(j7);
                return this.f59572f0.a(j7 + jC, i7) - jC;
            }
            return this.f59573g0.convertLocalToUTC(this.f59572f0.a(this.f59573g0.convertUTCToLocal(j7), i7), false, j7);
        }

        @Override // g6.b, org.joda.time.c
        public int b(long j7) {
            return this.f59572f0.b(this.f59573g0.convertUTCToLocal(j7));
        }

        @Override // g6.b, org.joda.time.c
        public String c(int i7, Locale locale) {
            return this.f59572f0.c(i7, locale);
        }

        @Override // g6.b, org.joda.time.c
        public String d(long j7, Locale locale) {
            return this.f59572f0.d(this.f59573g0.convertUTCToLocal(j7), locale);
        }

        @Override // g6.b, org.joda.time.c
        public String e(int i7, Locale locale) {
            return this.f59572f0.e(i7, locale);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f59572f0.equals(aVar.f59572f0) && this.f59573g0.equals(aVar.f59573g0) && this.f59574h0.equals(aVar.f59574h0) && this.f59576j0.equals(aVar.f59576j0);
        }

        @Override // g6.b, org.joda.time.c
        public String f(long j7, Locale locale) {
            return this.f59572f0.f(this.f59573g0.convertUTCToLocal(j7), locale);
        }

        @Override // g6.b, org.joda.time.c
        public final org.joda.time.g g() {
            return this.f59574h0;
        }

        @Override // g6.b, org.joda.time.c
        public final org.joda.time.g h() {
            return this.f59577k0;
        }

        public int hashCode() {
            return this.f59572f0.hashCode() ^ this.f59573g0.hashCode();
        }

        @Override // g6.b, org.joda.time.c
        public int i(Locale locale) {
            return this.f59572f0.i(locale);
        }

        @Override // g6.b, org.joda.time.c
        public int j() {
            return this.f59572f0.j();
        }

        @Override // org.joda.time.c
        public int k() {
            return this.f59572f0.k();
        }

        @Override // org.joda.time.c
        public final org.joda.time.g m() {
            return this.f59576j0;
        }

        @Override // g6.b, org.joda.time.c
        public boolean o(long j7) {
            return this.f59572f0.o(this.f59573g0.convertUTCToLocal(j7));
        }

        @Override // org.joda.time.c
        public boolean p() {
            return this.f59572f0.p();
        }

        @Override // g6.b, org.joda.time.c
        public long r(long j7) {
            return this.f59572f0.r(this.f59573g0.convertUTCToLocal(j7));
        }

        @Override // g6.b, org.joda.time.c
        public long s(long j7) {
            if (this.f59575i0) {
                long jC = C(j7);
                return this.f59572f0.s(j7 + jC) - jC;
            }
            return this.f59573g0.convertLocalToUTC(this.f59572f0.s(this.f59573g0.convertUTCToLocal(j7)), false, j7);
        }

        @Override // g6.b, org.joda.time.c
        public long t(long j7) {
            if (this.f59575i0) {
                long jC = C(j7);
                return this.f59572f0.t(j7 + jC) - jC;
            }
            return this.f59573g0.convertLocalToUTC(this.f59572f0.t(this.f59573g0.convertUTCToLocal(j7)), false, j7);
        }

        @Override // g6.b, org.joda.time.c
        public long x(long j7, int i7) {
            long jX = this.f59572f0.x(this.f59573g0.convertUTCToLocal(j7), i7);
            long jConvertLocalToUTC = this.f59573g0.convertLocalToUTC(jX, false, j7);
            if (b(jConvertLocalToUTC) == i7) {
                return jConvertLocalToUTC;
            }
            org.joda.time.j jVar = new org.joda.time.j(jX, this.f59573g0.getID());
            org.joda.time.i iVar = new org.joda.time.i(this.f59572f0.n(), Integer.valueOf(i7), jVar.getMessage());
            iVar.initCause(jVar);
            throw iVar;
        }

        @Override // g6.b, org.joda.time.c
        public long y(long j7, String str, Locale locale) {
            return this.f59573g0.convertLocalToUTC(this.f59572f0.y(this.f59573g0.convertUTCToLocal(j7), str, locale), false, j7);
        }
    }

    static class b extends g6.c {
        private static final long serialVersionUID = -485345310999208286L;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        final org.joda.time.g f59578f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        final boolean f59579g0;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        final DateTimeZone f59580h0;

        b(org.joda.time.g gVar, DateTimeZone dateTimeZone) {
            super(gVar.f());
            if (!gVar.l()) {
                throw new IllegalArgumentException();
            }
            this.f59578f0 = gVar;
            this.f59579g0 = r.Y(gVar);
            this.f59580h0 = dateTimeZone;
        }

        private int o(long j7) {
            int offsetFromLocal = this.f59580h0.getOffsetFromLocal(j7);
            long j8 = offsetFromLocal;
            if (((j7 - j8) ^ j7) >= 0 || (j7 ^ j8) >= 0) {
                return offsetFromLocal;
            }
            throw new ArithmeticException("Subtracting time zone offset caused overflow");
        }

        private int p(long j7) {
            int offset = this.f59580h0.getOffset(j7);
            long j8 = offset;
            if (((j7 + j8) ^ j7) >= 0 || (j7 ^ j8) < 0) {
                return offset;
            }
            throw new ArithmeticException("Adding time zone offset caused overflow");
        }

        @Override // org.joda.time.g
        public long a(long j7, int i7) {
            int iP = p(j7);
            long jA = this.f59578f0.a(j7 + ((long) iP), i7);
            if (!this.f59579g0) {
                iP = o(jA);
            }
            return jA - ((long) iP);
        }

        @Override // org.joda.time.g
        public long b(long j7, long j8) {
            int iP = p(j7);
            long jB = this.f59578f0.b(j7 + ((long) iP), j8);
            if (!this.f59579g0) {
                iP = o(jB);
            }
            return jB - ((long) iP);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f59578f0.equals(bVar.f59578f0) && this.f59580h0.equals(bVar.f59580h0);
        }

        @Override // org.joda.time.g
        public long g() {
            return this.f59578f0.g();
        }

        public int hashCode() {
            return this.f59578f0.hashCode() ^ this.f59580h0.hashCode();
        }

        @Override // org.joda.time.g
        public boolean k() {
            if (this.f59579g0) {
                return this.f59578f0.k();
            }
            return this.f59578f0.k() && this.f59580h0.isFixed();
        }
    }

    private r(org.joda.time.a aVar, DateTimeZone dateTimeZone) {
        super(aVar, dateTimeZone);
    }

    private org.joda.time.c V(org.joda.time.c cVar, HashMap map) {
        if (cVar == null || !cVar.q()) {
            return cVar;
        }
        if (map.containsKey(cVar)) {
            return (org.joda.time.c) map.get(cVar);
        }
        a aVar = new a(cVar, p(), W(cVar.g(), map), W(cVar.m(), map), W(cVar.h(), map));
        map.put(cVar, aVar);
        return aVar;
    }

    private org.joda.time.g W(org.joda.time.g gVar, HashMap map) {
        if (gVar == null || !gVar.l()) {
            return gVar;
        }
        if (map.containsKey(gVar)) {
            return (org.joda.time.g) map.get(gVar);
        }
        b bVar = new b(gVar, p());
        map.put(gVar, bVar);
        return bVar;
    }

    public static r X(org.joda.time.a aVar, DateTimeZone dateTimeZone) {
        if (aVar == null) {
            throw new IllegalArgumentException("Must supply a chronology");
        }
        org.joda.time.a aVarL = aVar.L();
        if (aVarL == null) {
            throw new IllegalArgumentException("UTC chronology must not be null");
        }
        if (dateTimeZone != null) {
            return new r(aVarL, dateTimeZone);
        }
        throw new IllegalArgumentException("DateTimeZone must not be null");
    }

    static boolean Y(org.joda.time.g gVar) {
        return gVar != null && gVar.g() < 43200000;
    }

    @Override // org.joda.time.a
    public org.joda.time.a L() {
        return S();
    }

    @Override // org.joda.time.a
    public org.joda.time.a M(DateTimeZone dateTimeZone) {
        if (dateTimeZone == null) {
            dateTimeZone = DateTimeZone.getDefault();
        }
        if (dateTimeZone == T()) {
            return this;
        }
        return dateTimeZone == DateTimeZone.UTC ? S() : new r(S(), dateTimeZone);
    }

    @Override // org.joda.time.chrono.a
    protected void R(org.joda.time.chrono.a.C0324a c0324a) {
        HashMap map = new HashMap();
        c0324a.f59511l = W(c0324a.f59511l, map);
        c0324a.f59510k = W(c0324a.f59510k, map);
        c0324a.f59509j = W(c0324a.f59509j, map);
        c0324a.f59508i = W(c0324a.f59508i, map);
        c0324a.f59507h = W(c0324a.f59507h, map);
        c0324a.f59506g = W(c0324a.f59506g, map);
        c0324a.f59505f = W(c0324a.f59505f, map);
        c0324a.f59504e = W(c0324a.f59504e, map);
        c0324a.f59503d = W(c0324a.f59503d, map);
        c0324a.f59502c = W(c0324a.f59502c, map);
        c0324a.f59501b = W(c0324a.f59501b, map);
        c0324a.f59500a = W(c0324a.f59500a, map);
        c0324a.E = V(c0324a.E, map);
        c0324a.F = V(c0324a.F, map);
        c0324a.G = V(c0324a.G, map);
        c0324a.H = V(c0324a.H, map);
        c0324a.I = V(c0324a.I, map);
        c0324a.f59523x = V(c0324a.f59523x, map);
        c0324a.f59524y = V(c0324a.f59524y, map);
        c0324a.f59525z = V(c0324a.f59525z, map);
        c0324a.D = V(c0324a.D, map);
        c0324a.A = V(c0324a.A, map);
        c0324a.B = V(c0324a.B, map);
        c0324a.C = V(c0324a.C, map);
        c0324a.f59512m = V(c0324a.f59512m, map);
        c0324a.f59513n = V(c0324a.f59513n, map);
        c0324a.f59514o = V(c0324a.f59514o, map);
        c0324a.f59515p = V(c0324a.f59515p, map);
        c0324a.f59516q = V(c0324a.f59516q, map);
        c0324a.f59517r = V(c0324a.f59517r, map);
        c0324a.f59518s = V(c0324a.f59518s, map);
        c0324a.f59520u = V(c0324a.f59520u, map);
        c0324a.f59519t = V(c0324a.f59519t, map);
        c0324a.f59521v = V(c0324a.f59521v, map);
        c0324a.f59522w = V(c0324a.f59522w, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return S().equals(rVar.S()) && p().equals(rVar.p());
    }

    public int hashCode() {
        return (p().hashCode() * 11) + 326565 + (S().hashCode() * 7);
    }

    @Override // org.joda.time.chrono.a, org.joda.time.a
    public DateTimeZone p() {
        return (DateTimeZone) T();
    }

    public String toString() {
        return "ZonedChronology[" + S() + SearchAddress.SEPARATOR + p().getID() + ']';
    }
}

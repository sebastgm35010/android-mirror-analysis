package org.joda.time;

import java.io.Serializable;

/* JADX INFO: loaded from: classes8.dex */
public abstract class d implements Serializable {
    private static final long serialVersionUID = -42615285973990L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f59602b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private static final d f59581f0 = new a("era", (byte) 1, h.h(), null);

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private static final d f59582g0 = new a("yearOfEra", (byte) 2, h.s(), h.h());

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private static final d f59583h0 = new a("centuryOfEra", (byte) 3, h.f(), h.h());

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private static final d f59584i0 = new a("yearOfCentury", (byte) 4, h.s(), h.f());

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private static final d f59585j0 = new a("year", (byte) 5, h.s(), null);

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private static final d f59586k0 = new a("dayOfYear", (byte) 6, h.g(), h.s());

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private static final d f59587l0 = new a("monthOfYear", (byte) 7, h.o(), h.s());

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private static final d f59588m0 = new a("dayOfMonth", (byte) 8, h.g(), h.o());

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private static final d f59589n0 = new a("weekyearOfCentury", (byte) 9, h.r(), h.f());

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private static final d f59590o0 = new a("weekyear", (byte) 10, h.r(), null);

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private static final d f59591p0 = new a("weekOfWeekyear", (byte) 11, h.q(), h.r());

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private static final d f59592q0 = new a("dayOfWeek", (byte) 12, h.g(), h.q());

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private static final d f59593r0 = new a("halfdayOfDay", (byte) 13, h.k(), h.g());

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private static final d f59594s0 = new a("hourOfHalfday", (byte) 14, h.l(), h.k());

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private static final d f59595t0 = new a("clockhourOfHalfday", (byte) 15, h.l(), h.k());

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private static final d f59596u0 = new a("clockhourOfDay", (byte) 16, h.l(), h.g());

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private static final d f59597v0 = new a("hourOfDay", (byte) 17, h.l(), h.g());

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private static final d f59598w0 = new a("minuteOfDay", (byte) 18, h.n(), h.g());

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private static final d f59599x0 = new a("minuteOfHour", (byte) 19, h.n(), h.l());

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private static final d f59600y0 = new a("secondOfDay", (byte) 20, h.p(), h.g());

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private static final d f59601z0 = new a("secondOfMinute", (byte) 21, h.p(), h.n());
    private static final d A0 = new a("millisOfDay", (byte) 22, h.m(), h.g());
    private static final d B0 = new a("millisOfSecond", (byte) 23, h.m(), h.p());

    private static class a extends d {
        private static final long serialVersionUID = -9937958251642L;
        private final byte C0;
        private final transient h D0;
        private final transient h E0;

        a(String str, byte b7, h hVar, h hVar2) {
            super(str);
            this.C0 = b7;
            this.D0 = hVar;
            this.E0 = hVar2;
        }

        private Object readResolve() {
            switch (this.C0) {
                case 1:
                    return d.f59581f0;
                case 2:
                    return d.f59582g0;
                case 3:
                    return d.f59583h0;
                case 4:
                    return d.f59584i0;
                case 5:
                    return d.f59585j0;
                case 6:
                    return d.f59586k0;
                case 7:
                    return d.f59587l0;
                case 8:
                    return d.f59588m0;
                case 9:
                    return d.f59589n0;
                case 10:
                    return d.f59590o0;
                case 11:
                    return d.f59591p0;
                case 12:
                    return d.f59592q0;
                case 13:
                    return d.f59593r0;
                case 14:
                    return d.f59594s0;
                case 15:
                    return d.f59595t0;
                case 16:
                    return d.f59596u0;
                case 17:
                    return d.f59597v0;
                case 18:
                    return d.f59598w0;
                case 19:
                    return d.f59599x0;
                case 20:
                    return d.f59600y0;
                case 21:
                    return d.f59601z0;
                case 22:
                    return d.A0;
                case 23:
                    return d.B0;
                default:
                    return this;
            }
        }

        @Override // org.joda.time.d
        public h J() {
            return this.D0;
        }

        @Override // org.joda.time.d
        public c K(org.joda.time.a aVar) {
            org.joda.time.a aVarC = e.c(aVar);
            switch (this.C0) {
                case 1:
                    return aVarC.n();
                case 2:
                    return aVarC.P();
                case 3:
                    return aVarC.g();
                case 4:
                    return aVarC.O();
                case 5:
                    return aVarC.N();
                case 6:
                    return aVarC.l();
                case 7:
                    return aVarC.B();
                case 8:
                    return aVarC.j();
                case 9:
                    return aVarC.J();
                case 10:
                    return aVarC.I();
                case 11:
                    return aVarC.G();
                case 12:
                    return aVarC.k();
                case 13:
                    return aVarC.q();
                case 14:
                    return aVarC.t();
                case 15:
                    return aVarC.i();
                case 16:
                    return aVarC.h();
                case 17:
                    return aVarC.s();
                case 18:
                    return aVarC.y();
                case 19:
                    return aVarC.z();
                case 20:
                    return aVarC.D();
                case 21:
                    return aVarC.E();
                case 22:
                    return aVarC.w();
                case 23:
                    return aVarC.x();
                default:
                    throw new InternalError();
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && this.C0 == ((a) obj).C0;
        }

        public int hashCode() {
            return 1 << this.C0;
        }
    }

    protected d(String str) {
        this.f59602b = str;
    }

    public static d C() {
        return f59583h0;
    }

    public static d D() {
        return f59596u0;
    }

    public static d E() {
        return f59595t0;
    }

    public static d F() {
        return f59588m0;
    }

    public static d G() {
        return f59592q0;
    }

    public static d H() {
        return f59586k0;
    }

    public static d I() {
        return f59581f0;
    }

    public static d M() {
        return f59593r0;
    }

    public static d N() {
        return f59597v0;
    }

    public static d O() {
        return f59594s0;
    }

    public static d P() {
        return A0;
    }

    public static d Q() {
        return B0;
    }

    public static d R() {
        return f59598w0;
    }

    public static d S() {
        return f59599x0;
    }

    public static d T() {
        return f59587l0;
    }

    public static d U() {
        return f59600y0;
    }

    public static d V() {
        return f59601z0;
    }

    public static d W() {
        return f59591p0;
    }

    public static d X() {
        return f59590o0;
    }

    public static d Y() {
        return f59589n0;
    }

    public static d Z() {
        return f59585j0;
    }

    public static d a0() {
        return f59584i0;
    }

    public static d b0() {
        return f59582g0;
    }

    public abstract h J();

    public abstract c K(org.joda.time.a aVar);

    public String L() {
        return this.f59602b;
    }

    public String toString() {
        return L();
    }
}

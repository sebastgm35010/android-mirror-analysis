package org.joda.time;

import java.io.Serializable;

/* JADX INFO: loaded from: classes8.dex */
public abstract class h implements Serializable {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    static final h f59705f0 = new a("eras", (byte) 1);

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    static final h f59706g0 = new a("centuries", (byte) 2);

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    static final h f59707h0 = new a("weekyears", (byte) 3);

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    static final h f59708i0 = new a("years", (byte) 4);

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    static final h f59709j0 = new a("months", (byte) 5);

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    static final h f59710k0 = new a("weeks", (byte) 6);

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    static final h f59711l0 = new a("days", (byte) 7);

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    static final h f59712m0 = new a("halfdays", (byte) 8);

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    static final h f59713n0 = new a("hours", (byte) 9);

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    static final h f59714o0 = new a("minutes", (byte) 10);

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    static final h f59715p0 = new a("seconds", (byte) 11);

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    static final h f59716q0 = new a("millis", (byte) 12);
    private static final long serialVersionUID = 8765135187319L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f59717b;

    private static class a extends h {
        private static final long serialVersionUID = 31156755687123L;

        /* JADX INFO: renamed from: r0, reason: collision with root package name */
        private final byte f59718r0;

        a(String str, byte b7) {
            super(str);
            this.f59718r0 = b7;
        }

        private Object readResolve() {
            switch (this.f59718r0) {
                case 1:
                    return h.f59705f0;
                case 2:
                    return h.f59706g0;
                case 3:
                    return h.f59707h0;
                case 4:
                    return h.f59708i0;
                case 5:
                    return h.f59709j0;
                case 6:
                    return h.f59710k0;
                case 7:
                    return h.f59711l0;
                case 8:
                    return h.f59712m0;
                case 9:
                    return h.f59713n0;
                case 10:
                    return h.f59714o0;
                case 11:
                    return h.f59715p0;
                case 12:
                    return h.f59716q0;
                default:
                    return this;
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && this.f59718r0 == ((a) obj).f59718r0;
        }

        public int hashCode() {
            return 1 << this.f59718r0;
        }

        @Override // org.joda.time.h
        public g i(org.joda.time.a aVar) {
            org.joda.time.a aVarC = e.c(aVar);
            switch (this.f59718r0) {
                case 1:
                    return aVarC.o();
                case 2:
                    return aVarC.f();
                case 3:
                    return aVarC.K();
                case 4:
                    return aVarC.Q();
                case 5:
                    return aVarC.C();
                case 6:
                    return aVarC.H();
                case 7:
                    return aVarC.m();
                case 8:
                    return aVarC.r();
                case 9:
                    return aVarC.u();
                case 10:
                    return aVarC.A();
                case 11:
                    return aVarC.F();
                case 12:
                    return aVarC.v();
                default:
                    throw new InternalError();
            }
        }
    }

    protected h(String str) {
        this.f59717b = str;
    }

    public static h f() {
        return f59706g0;
    }

    public static h g() {
        return f59711l0;
    }

    public static h h() {
        return f59705f0;
    }

    public static h k() {
        return f59712m0;
    }

    public static h l() {
        return f59713n0;
    }

    public static h m() {
        return f59716q0;
    }

    public static h n() {
        return f59714o0;
    }

    public static h o() {
        return f59709j0;
    }

    public static h p() {
        return f59715p0;
    }

    public static h q() {
        return f59710k0;
    }

    public static h r() {
        return f59707h0;
    }

    public static h s() {
        return f59708i0;
    }

    public abstract g i(org.joda.time.a aVar);

    public String j() {
        return this.f59717b;
    }

    public String toString() {
        return j();
    }
}

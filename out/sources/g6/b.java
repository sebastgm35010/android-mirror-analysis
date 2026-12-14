package g6;

import java.util.Locale;

/* JADX INFO: loaded from: classes8.dex */
public abstract class b extends org.joda.time.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final org.joda.time.d f47736b;

    protected b(org.joda.time.d dVar) {
        if (dVar == null) {
            throw new IllegalArgumentException("The type must not be null");
        }
        this.f47736b = dVar;
    }

    protected int A(String str, Locale locale) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            throw new org.joda.time.i(n(), str);
        }
    }

    public int B(long j7) {
        return j();
    }

    @Override // org.joda.time.c
    public long a(long j7, int i7) {
        return g().a(j7, i7);
    }

    @Override // org.joda.time.c
    public abstract int b(long j7);

    @Override // org.joda.time.c
    public String c(int i7, Locale locale) {
        return e(i7, locale);
    }

    @Override // org.joda.time.c
    public String d(long j7, Locale locale) {
        return c(b(j7), locale);
    }

    @Override // org.joda.time.c
    public String e(int i7, Locale locale) {
        return Integer.toString(i7);
    }

    @Override // org.joda.time.c
    public String f(long j7, Locale locale) {
        return e(b(j7), locale);
    }

    @Override // org.joda.time.c
    public abstract org.joda.time.g g();

    @Override // org.joda.time.c
    public org.joda.time.g h() {
        return null;
    }

    @Override // org.joda.time.c
    public int i(Locale locale) {
        int iJ = j();
        if (iJ >= 0) {
            if (iJ < 10) {
                return 1;
            }
            if (iJ < 100) {
                return 2;
            }
            if (iJ < 1000) {
                return 3;
            }
        }
        return Integer.toString(iJ).length();
    }

    @Override // org.joda.time.c
    public abstract int j();

    @Override // org.joda.time.c
    public final String l() {
        return this.f47736b.L();
    }

    @Override // org.joda.time.c
    public final org.joda.time.d n() {
        return this.f47736b;
    }

    @Override // org.joda.time.c
    public boolean o(long j7) {
        return false;
    }

    @Override // org.joda.time.c
    public final boolean q() {
        return true;
    }

    @Override // org.joda.time.c
    public long r(long j7) {
        return j7 - t(j7);
    }

    @Override // org.joda.time.c
    public long s(long j7) {
        long jT = t(j7);
        return jT != j7 ? a(jT, 1) : j7;
    }

    @Override // org.joda.time.c
    public abstract long t(long j7);

    public String toString() {
        return "DateTimeField[" + l() + ']';
    }

    @Override // org.joda.time.c
    public long u(long j7) {
        long jT = t(j7);
        long jS = s(j7);
        return jS - j7 <= j7 - jT ? jS : jT;
    }

    @Override // org.joda.time.c
    public long v(long j7) {
        long jT = t(j7);
        long jS = s(j7);
        long j8 = j7 - jT;
        long j9 = jS - j7;
        if (j8 < j9) {
            return jT;
        }
        return (j9 >= j8 && (b(jS) & 1) != 0) ? jT : jS;
    }

    @Override // org.joda.time.c
    public long w(long j7) {
        long jT = t(j7);
        long jS = s(j7);
        return j7 - jT <= jS - j7 ? jT : jS;
    }

    @Override // org.joda.time.c
    public abstract long x(long j7, int i7);

    @Override // org.joda.time.c
    public long y(long j7, String str, Locale locale) {
        return x(j7, A(str, locale));
    }
}

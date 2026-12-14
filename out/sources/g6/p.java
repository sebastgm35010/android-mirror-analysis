package g6;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: loaded from: classes8.dex */
public final class p extends org.joda.time.c implements Serializable {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private static HashMap f47761g0 = null;
    private static final long serialVersionUID = -1934618396111902255L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final org.joda.time.d f47762b;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final org.joda.time.g f47763f0;

    private p(org.joda.time.d dVar, org.joda.time.g gVar) {
        if (dVar == null || gVar == null) {
            throw new IllegalArgumentException();
        }
        this.f47762b = dVar;
        this.f47763f0 = gVar;
    }

    public static synchronized p A(org.joda.time.d dVar, org.joda.time.g gVar) {
        p pVar;
        try {
            HashMap map = f47761g0;
            pVar = null;
            if (map == null) {
                f47761g0 = new HashMap(7);
            } else {
                p pVar2 = (p) map.get(dVar);
                if (pVar2 == null || pVar2.g() == gVar) {
                    pVar = pVar2;
                }
            }
            if (pVar == null) {
                pVar = new p(dVar, gVar);
                f47761g0.put(dVar, pVar);
            }
        } catch (Throwable th) {
            throw th;
        }
        return pVar;
    }

    private UnsupportedOperationException B() {
        return new UnsupportedOperationException(this.f47762b + " field is unsupported");
    }

    private Object readResolve() {
        return A(this.f47762b, this.f47763f0);
    }

    @Override // org.joda.time.c
    public long a(long j7, int i7) {
        return g().a(j7, i7);
    }

    @Override // org.joda.time.c
    public int b(long j7) {
        throw B();
    }

    @Override // org.joda.time.c
    public String c(int i7, Locale locale) {
        throw B();
    }

    @Override // org.joda.time.c
    public String d(long j7, Locale locale) {
        throw B();
    }

    @Override // org.joda.time.c
    public String e(int i7, Locale locale) {
        throw B();
    }

    @Override // org.joda.time.c
    public String f(long j7, Locale locale) {
        throw B();
    }

    @Override // org.joda.time.c
    public org.joda.time.g g() {
        return this.f47763f0;
    }

    @Override // org.joda.time.c
    public org.joda.time.g h() {
        return null;
    }

    @Override // org.joda.time.c
    public int i(Locale locale) {
        throw B();
    }

    @Override // org.joda.time.c
    public int j() {
        throw B();
    }

    @Override // org.joda.time.c
    public int k() {
        throw B();
    }

    @Override // org.joda.time.c
    public String l() {
        return this.f47762b.L();
    }

    @Override // org.joda.time.c
    public org.joda.time.g m() {
        return null;
    }

    @Override // org.joda.time.c
    public org.joda.time.d n() {
        return this.f47762b;
    }

    @Override // org.joda.time.c
    public boolean o(long j7) {
        throw B();
    }

    @Override // org.joda.time.c
    public boolean p() {
        return false;
    }

    @Override // org.joda.time.c
    public boolean q() {
        return false;
    }

    @Override // org.joda.time.c
    public long r(long j7) {
        throw B();
    }

    @Override // org.joda.time.c
    public long s(long j7) {
        throw B();
    }

    @Override // org.joda.time.c
    public long t(long j7) {
        throw B();
    }

    public String toString() {
        return "UnsupportedDateTimeField";
    }

    @Override // org.joda.time.c
    public long u(long j7) {
        throw B();
    }

    @Override // org.joda.time.c
    public long v(long j7) {
        throw B();
    }

    @Override // org.joda.time.c
    public long w(long j7) {
        throw B();
    }

    @Override // org.joda.time.c
    public long x(long j7, int i7) {
        throw B();
    }

    @Override // org.joda.time.c
    public long y(long j7, String str, Locale locale) {
        throw B();
    }
}

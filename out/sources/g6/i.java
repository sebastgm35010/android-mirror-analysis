package g6;

import java.io.Serializable;

/* JADX INFO: loaded from: classes8.dex */
public final class i extends org.joda.time.g implements Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final org.joda.time.g f47748b = new i();
    private static final long serialVersionUID = 2656707858124633367L;

    private i() {
    }

    private Object readResolve() {
        return f47748b;
    }

    @Override // org.joda.time.g
    public long a(long j7, int i7) {
        return g.c(j7, i7);
    }

    @Override // org.joda.time.g
    public long b(long j7, long j8) {
        return g.c(j7, j8);
    }

    public boolean equals(Object obj) {
        return (obj instanceof i) && g() == ((i) obj).g();
    }

    @Override // org.joda.time.g
    public org.joda.time.h f() {
        return org.joda.time.h.m();
    }

    @Override // org.joda.time.g
    public final long g() {
        return 1L;
    }

    public int hashCode() {
        return (int) g();
    }

    @Override // org.joda.time.g
    public final boolean k() {
        return true;
    }

    @Override // org.joda.time.g
    public boolean l() {
        return true;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public int compareTo(org.joda.time.g gVar) {
        long jG = gVar.g();
        long jG2 = g();
        if (jG2 == jG) {
            return 0;
        }
        return jG2 < jG ? -1 : 1;
    }

    public String toString() {
        return "DurationField[millis]";
    }
}

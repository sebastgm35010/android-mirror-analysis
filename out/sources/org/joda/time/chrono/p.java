package org.joda.time.chrono;

import java.util.concurrent.ConcurrentHashMap;
import org.joda.time.DateTimeZone;

/* JADX INFO: loaded from: classes8.dex */
public final class p extends f {
    private static final long serialVersionUID = -861407383323710522L;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private static final ConcurrentHashMap f59570p1 = new ConcurrentHashMap();

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    private static final p f59569o1 = J0(DateTimeZone.UTC);

    private p(org.joda.time.a aVar, Object obj, int i7) {
        super(aVar, obj, i7);
    }

    public static p J0(DateTimeZone dateTimeZone) {
        return K0(dateTimeZone, 4);
    }

    public static p K0(DateTimeZone dateTimeZone, int i7) {
        if (dateTimeZone == null) {
            dateTimeZone = DateTimeZone.getDefault();
        }
        ConcurrentHashMap concurrentHashMap = f59570p1;
        p[] pVarArr = (p[]) concurrentHashMap.get(dateTimeZone);
        if (pVarArr == null) {
            pVarArr = new p[7];
            p[] pVarArr2 = (p[]) concurrentHashMap.putIfAbsent(dateTimeZone, pVarArr);
            if (pVarArr2 != null) {
                pVarArr = pVarArr2;
            }
        }
        int i8 = i7 - 1;
        try {
            p pVar = pVarArr[i8];
            if (pVar == null) {
                synchronized (pVarArr) {
                    try {
                        pVar = pVarArr[i8];
                        if (pVar == null) {
                            DateTimeZone dateTimeZone2 = DateTimeZone.UTC;
                            p pVar2 = dateTimeZone == dateTimeZone2 ? new p(null, null, i7) : new p(r.X(K0(dateTimeZone2, i7), dateTimeZone), null, i7);
                            pVarArr[i8] = pVar2;
                            pVar = pVar2;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return pVar;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new IllegalArgumentException("Invalid min days in first week: " + i7);
        }
    }

    public static p L0() {
        return f59569o1;
    }

    private Object readResolve() {
        org.joda.time.a aVarS = S();
        int iT0 = t0();
        if (iT0 == 0) {
            iT0 = 4;
        }
        return aVarS == null ? K0(DateTimeZone.UTC, iT0) : K0(aVarS.p(), iT0);
    }

    @Override // org.joda.time.chrono.c
    boolean H0(int i7) {
        return (i7 & 3) == 0 && (i7 % 100 != 0 || i7 % 400 == 0);
    }

    @Override // org.joda.time.a
    public org.joda.time.a L() {
        return f59569o1;
    }

    @Override // org.joda.time.a
    public org.joda.time.a M(DateTimeZone dateTimeZone) {
        if (dateTimeZone == null) {
            dateTimeZone = DateTimeZone.getDefault();
        }
        return dateTimeZone == p() ? this : J0(dateTimeZone);
    }

    @Override // org.joda.time.chrono.c, org.joda.time.chrono.a
    protected void R(a.C0324a c0324a) {
        if (S() == null) {
            super.R(c0324a);
        }
    }

    @Override // org.joda.time.chrono.c
    long X(int i7) {
        int i8;
        int i9 = i7 / 100;
        if (i7 < 0) {
            i8 = ((((i7 + 3) >> 2) - i9) + ((i9 + 3) >> 2)) - 1;
        } else {
            i8 = ((i7 >> 2) - i9) + (i9 >> 2);
            if (H0(i7)) {
                i8--;
            }
        }
        return ((((long) i7) * 365) + ((long) (i8 - 719527))) * 86400000;
    }

    @Override // org.joda.time.chrono.c
    long Y() {
        return 31083597720000L;
    }

    @Override // org.joda.time.chrono.c
    long Z() {
        return 2629746000L;
    }

    @Override // org.joda.time.chrono.c
    long a0() {
        return 31556952000L;
    }

    @Override // org.joda.time.chrono.c
    long b0() {
        return 15778476000L;
    }

    @Override // org.joda.time.chrono.c
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // org.joda.time.chrono.c
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // org.joda.time.chrono.c, org.joda.time.chrono.a, org.joda.time.a
    public /* bridge */ /* synthetic */ DateTimeZone p() {
        return super.p();
    }

    @Override // org.joda.time.chrono.c
    int q0() {
        return 292278993;
    }

    @Override // org.joda.time.chrono.c
    int s0() {
        return -292275054;
    }

    @Override // org.joda.time.chrono.c
    public /* bridge */ /* synthetic */ int t0() {
        return super.t0();
    }

    @Override // org.joda.time.chrono.c
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }
}

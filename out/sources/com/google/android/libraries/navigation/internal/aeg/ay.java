package com.google.android.libraries.navigation.internal.aeg;

import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class ay extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ay f17773a;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static volatile dg f17774k;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17775b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f17776c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f17777d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f17778e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f17779f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f17780g = 3;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f17781h = 80000000;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f17782i = -90000000;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f17783j = 90000000;

    static {
        ay ayVar = new ay();
        f17773a = ayVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ay.class, ayVar);
    }

    private ay() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f17773a, "\u0004\b\u0000\u0001\")\b\u0000\u0000\u0000\"င\u0000#င\u0001$င\u0002%င\u0003&᠌\u0004'င\u0005(င\u0006)င\u0007", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e", "f", "g", az.f17784a, com.umeng.analytics.pro.bc.aM, com.umeng.analytics.pro.bc.aI, "j"});
        }
        if (i8 == 3) {
            return new ay();
        }
        if (i8 == 4) {
            return new ax();
        }
        if (i8 == 5) {
            return f17773a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f17774k;
        if (bcVar == null) {
            synchronized (ay.class) {
                try {
                    bcVar = f17774k;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17773a);
                        f17774k = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

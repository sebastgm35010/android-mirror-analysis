package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class cz extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final cz f13599a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f13600d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13601b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13602c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private cy f13603e;

    static {
        cz czVar = new cz();
        f13599a = czVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(cz.class, czVar);
    }

    private cz() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f13599a, "\u0001\u0002\u0000\u0001\u0002\u0006\u0002\u0000\u0000\u0000\u0002᠌\u0001\u0006ဉ\u0003", new Object[]{"b", com.umeng.analytics.pro.bc.aL, cv.f13593a, "e"});
        }
        if (i8 == 3) {
            return new cz();
        }
        if (i8 == 4) {
            return new cu();
        }
        if (i8 == 5) {
            return f13599a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f13600d;
        if (bcVar == null) {
            synchronized (cz.class) {
                try {
                    bcVar = f13600d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13599a);
                        f13600d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

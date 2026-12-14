package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class bu extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bu f11635a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f11636g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11637b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11638c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11639d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11640e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bq f11641f = com.google.android.libraries.navigation.internal.adh.bj.f15127a;

    static {
        bu buVar = new bu();
        f11635a = buVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bu.class, buVar);
    }

    private bu() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f11635a, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002\u0004\u0016", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e", "f"});
        }
        if (i8 == 3) {
            return new bu();
        }
        if (i8 == 4) {
            return new bt();
        }
        if (i8 == 5) {
            return f11635a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f11636g;
        if (bcVar == null) {
            synchronized (bu.class) {
                try {
                    bcVar = f11636g;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11635a);
                        f11636g = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

package com.google.android.libraries.navigation.internal.abd;

/* JADX INFO: loaded from: classes4.dex */
public final class bu extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bu f10056a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f10057f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10058b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f10059c = com.google.android.libraries.navigation.internal.adh.dj.f15216a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public br f10060d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public bn f10061e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f10062g;

    static {
        bu buVar = new bu();
        f10056a = buVar;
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
            return new com.google.android.libraries.navigation.internal.adh.dk(f10056a, "\u0001\u0004\u0000\u0001\u0001\u0007\u0004\u0000\u0001\u0000\u0001᠌\u0000\u0002\u001b\u0006ဉ\u0001\u0007ဉ\u0002", new Object[]{"g", "b", bs.f10051a, com.umeng.analytics.pro.bc.aL, com.google.android.libraries.navigation.internal.acg.bp.class, "d", "e"});
        }
        if (i8 == 3) {
            return new bu();
        }
        if (i8 == 4) {
            return new bo();
        }
        if (i8 == 5) {
            return f10056a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f10057f;
        if (bcVar == null) {
            synchronized (bu.class) {
                try {
                    bcVar = f10057f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10056a);
                        f10057f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

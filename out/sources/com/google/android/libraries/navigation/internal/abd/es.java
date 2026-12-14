package com.google.android.libraries.navigation.internal.abd;

/* JADX INFO: loaded from: classes4.dex */
public final class es extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final es f10278a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f10279e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10280b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10281c = 3;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f10282d = com.google.android.libraries.navigation.internal.adh.dj.f15216a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f10283f;

    static {
        es esVar = new es();
        f10278a = esVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(es.class, esVar);
    }

    private es() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f10278a, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001င\u0000\u0002င\u0001\u0003\u001b", new Object[]{"f", "b", com.umeng.analytics.pro.bc.aL, "d", er.class});
        }
        if (i8 == 3) {
            return new es();
        }
        if (i8 == 4) {
            return new ep();
        }
        if (i8 == 5) {
            return f10278a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f10279e;
        if (bcVar == null) {
            synchronized (es.class) {
                try {
                    bcVar = f10279e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10278a);
                        f10279e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

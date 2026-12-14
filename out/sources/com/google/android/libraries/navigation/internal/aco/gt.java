package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class gt extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final gt f13999a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f14000f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14001b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14002c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f14003d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f14004e;

    static {
        gt gtVar = new gt();
        f13999a = gtVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(gt.class, gtVar);
    }

    private gt() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f13999a, "\u0001\u0003\u0000\u0001\u0001\u0004\u0003\u0000\u0000\u0000\u0001င\u0000\u0002ဂ\u0001\u0004᠌\u0002", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e", gr.f13992a});
        }
        if (i8 == 3) {
            return new gt();
        }
        if (i8 == 4) {
            return new gq();
        }
        if (i8 == 5) {
            return f13999a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f14000f;
        if (bcVar == null) {
            synchronized (gt.class) {
                try {
                    bcVar = f14000f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13999a);
                        f14000f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

package com.google.android.libraries.navigation.internal.yv;

/* JADX INFO: loaded from: classes4.dex */
public final class eb extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final eb f41760a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f41761g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f41762b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f41763c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f41764d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f41765e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f41766f = 1;

    static {
        eb ebVar = new eb();
        f41760a = ebVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(eb.class, ebVar);
    }

    private eb() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f41760a, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003᠌\u0002\u0004᠌\u0003", new Object[]{"b", com.umeng.analytics.pro.bc.aL, dz.f41729a, "d", com.google.android.libraries.navigation.internal.aco.ei.f13727a, "e", com.google.android.libraries.navigation.internal.aco.fm.f13856a, "f", com.google.android.libraries.navigation.internal.aco.dl.f13650a});
        }
        if (i8 == 3) {
            return new eb();
        }
        if (i8 == 4) {
            return new dy();
        }
        if (i8 == 5) {
            return f41760a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f41761g;
        if (bcVar == null) {
            synchronized (eb.class) {
                try {
                    bcVar = f41761g;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f41760a);
                        f41761g = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

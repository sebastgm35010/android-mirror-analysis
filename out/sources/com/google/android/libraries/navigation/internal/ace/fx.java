package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class fx extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final fx f12094a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f12095d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f12098e = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bq f12096b = com.google.android.libraries.navigation.internal.adh.bj.f15127a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f12097c = com.google.android.libraries.navigation.internal.adh.dj.f15216a;

    static {
        fx fxVar = new fx();
        f12094a = fxVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(fx.class, fxVar);
    }

    private fx() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f12098e);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f12094a, "\u0001\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0002\u0001\u0001ࠞ\u0002Л", new Object[]{"b", com.google.android.libraries.navigation.internal.acg.bn.f12718a, com.umeng.analytics.pro.bc.aL, db.class});
        }
        if (i8 == 3) {
            return new fx();
        }
        if (i8 == 4) {
            return new fw();
        }
        if (i8 == 5) {
            return f12094a;
        }
        if (i8 != 6) {
            this.f12098e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f12095d;
        if (bcVar == null) {
            synchronized (fx.class) {
                try {
                    bcVar = f12095d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12094a);
                        f12095d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

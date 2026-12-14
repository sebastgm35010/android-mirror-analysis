package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class bq extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bq f11623a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f11624f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11625b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f11626c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f11627d = com.google.android.libraries.navigation.internal.adh.dj.f15216a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11628e;

    static {
        bq bqVar = new bq();
        f11623a = bqVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bq.class, bqVar);
    }

    private bq() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f11623a, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဂ\u0000\u0002\u001b\u0003င\u0001", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", bo.class, "e"});
        }
        if (i8 == 3) {
            return new bq();
        }
        if (i8 == 4) {
            return new bp();
        }
        if (i8 == 5) {
            return f11623a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f11624f;
        if (bcVar == null) {
            synchronized (bq.class) {
                try {
                    bcVar = f11624f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11623a);
                        f11624f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

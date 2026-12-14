package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class bq extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bq f13482a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f13483f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13484b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ft f13485c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public bo f13486d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public bo f13487e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte f13488g = 2;

    static {
        bq bqVar = new bq();
        f13482a = bqVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bq.class, bqVar);
    }

    private bq() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f13488g);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f13482a, "\u0001\u0003\u0000\u0001\u0001\u0004\u0003\u0000\u0000\u0001\u0001ᐉ\u0000\u0002ဉ\u0001\u0004ဉ\u0002", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new bq();
        }
        if (i8 == 4) {
            return new bp();
        }
        if (i8 == 5) {
            return f13482a;
        }
        if (i8 != 6) {
            this.f13488g = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f13483f;
        if (bcVar == null) {
            synchronized (bq.class) {
                try {
                    bcVar = f13483f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13482a);
                        f13483f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

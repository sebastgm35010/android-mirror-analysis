package com.google.android.libraries.navigation.internal.yu;

/* JADX INFO: loaded from: classes4.dex */
public final class bq extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bq f41093a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f41094g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f41095b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f41097d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f41098e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f41096c = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f41099f = "";

    static {
        bq bqVar = new bq();
        f41093a = bqVar;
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
            return new com.google.android.libraries.navigation.internal.adh.dk(f41093a, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002᠌\u0001\u0003ဂ\u0002\u0004ဈ\u0003", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", bo.f41083a, "e", "f"});
        }
        if (i8 == 3) {
            return new bq();
        }
        if (i8 == 4) {
            return new bn();
        }
        if (i8 == 5) {
            return f41093a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f41094g;
        if (bcVar == null) {
            synchronized (bq.class) {
                try {
                    bcVar = f41094g;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f41093a);
                        f41094g = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

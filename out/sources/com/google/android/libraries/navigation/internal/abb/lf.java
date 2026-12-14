package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class lf extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final lf f9296a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9297f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9298b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9299c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9300d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9301e;

    static {
        lf lfVar = new lf();
        f9296a = lfVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(lf.class, lfVar);
    }

    private lf() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9296a, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003ဏ\u0002", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new lf();
        }
        if (i8 == 4) {
            return new le();
        }
        if (i8 == 5) {
            return f9296a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9297f;
        if (bcVar == null) {
            synchronized (lf.class) {
                try {
                    bcVar = f9297f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9296a);
                        f9297f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

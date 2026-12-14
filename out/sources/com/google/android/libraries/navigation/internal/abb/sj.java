package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class sj extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final sj f9862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9863b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9864c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private nx f9865d;

    static {
        sj sjVar = new sj();
        f9862a = sjVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(sj.class, sjVar);
    }

    private sj() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9862a, "\u0001\u0001\u0000\u0001\u0005\u0005\u0001\u0000\u0000\u0000\u0005ဉ\b", new Object[]{com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new sj();
        }
        if (i8 == 4) {
            return new si();
        }
        if (i8 == 5) {
            return f9862a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9863b;
        if (bcVar == null) {
            synchronized (sj.class) {
                try {
                    bcVar = f9863b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9862a);
                        f9863b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

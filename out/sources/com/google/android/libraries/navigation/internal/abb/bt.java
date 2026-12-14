package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class bt extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bt f8583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f8584b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8585c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private nx f8586d;

    static {
        bt btVar = new bt();
        f8583a = btVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bt.class, btVar);
    }

    private bt() {
        com.google.android.libraries.navigation.internal.adh.cm cmVar = com.google.android.libraries.navigation.internal.adh.cm.f15173a;
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f8583a, "\u0001\u0001\u0000\u0001\u0004\u0004\u0001\u0000\u0000\u0000\u0004ဉ\u0000", new Object[]{com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new bt();
        }
        if (i8 == 4) {
            return new bs();
        }
        if (i8 == 5) {
            return f8583a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f8584b;
        if (bcVar == null) {
            synchronized (bt.class) {
                try {
                    bcVar = f8584b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f8583a);
                        f8584b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

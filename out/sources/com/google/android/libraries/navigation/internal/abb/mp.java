package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class mp extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final mp f9421a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9422b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9423c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private nx f9424d;

    static {
        mp mpVar = new mp();
        f9421a = mpVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(mp.class, mpVar);
    }

    private mp() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9421a, "\u0001\u0001\u0000\u0001\u0006\u0006\u0001\u0000\u0000\u0000\u0006ဉ\n", new Object[]{com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new mp();
        }
        if (i8 == 4) {
            return new mo();
        }
        if (i8 == 5) {
            return f9421a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9422b;
        if (bcVar == null) {
            synchronized (mp.class) {
                try {
                    bcVar = f9422b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9421a);
                        f9422b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

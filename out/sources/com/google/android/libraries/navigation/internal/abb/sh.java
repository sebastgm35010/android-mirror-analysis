package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class sh extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final sh f9858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9859b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9860c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private nz f9861d;

    static {
        sh shVar = new sh();
        f9858a = shVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(sh.class, shVar);
    }

    private sh() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9858a, "\u0001\u0001\u0000\u0001\u0002\u0002\u0001\u0000\u0000\u0000\u0002ဉ\u0000", new Object[]{com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new sh();
        }
        if (i8 == 4) {
            return new sg();
        }
        if (i8 == 5) {
            return f9858a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9859b;
        if (bcVar == null) {
            synchronized (sh.class) {
                try {
                    bcVar = f9859b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9858a);
                        f9859b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

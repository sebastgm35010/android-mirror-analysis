package com.google.android.libraries.navigation.internal.yu;

/* JADX INFO: loaded from: classes4.dex */
public final class ee extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ee f41301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f41302b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f41303c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ec f41304d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.adh.cs f41305e = com.google.android.libraries.navigation.internal.adh.cs.f15184a;

    static {
        ee eeVar = new ee();
        f41301a = eeVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ee.class, eeVar);
    }

    private ee() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f41301a, "\u0001\u0002\u0000\u0001\u0003\u0011\u0002\u0001\u0000\u0000\u0003ဉ\u0002\u00112", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e", ed.f41300a});
        }
        if (i8 == 3) {
            return new ee();
        }
        if (i8 == 4) {
            return new du();
        }
        if (i8 == 5) {
            return f41301a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f41302b;
        if (bcVar == null) {
            synchronized (ee.class) {
                try {
                    bcVar = f41302b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f41301a);
                        f41302b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

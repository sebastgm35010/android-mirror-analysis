package com.google.android.libraries.navigation.internal.abd;

/* JADX INFO: loaded from: classes4.dex */
public final class az extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final az f9974a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9975b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.adh.cs f9976c = com.google.android.libraries.navigation.internal.adh.cs.f15184a;

    static {
        az azVar = new az();
        f9974a = azVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(az.class, azVar);
    }

    private az() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9974a, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{com.umeng.analytics.pro.bc.aL, ay.f9973a});
        }
        if (i8 == 3) {
            return new az();
        }
        if (i8 == 4) {
            return new au();
        }
        if (i8 == 5) {
            return f9974a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9975b;
        if (bcVar == null) {
            synchronized (az.class) {
                try {
                    bcVar = f9975b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9974a);
                        f9975b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class cc extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final cc f11656a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f11657b;

    static {
        cc ccVar = new cc();
        f11656a = ccVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(cc.class, ccVar);
    }

    private cc() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f11656a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new cc();
        }
        if (i8 == 4) {
            return new cb();
        }
        if (i8 == 5) {
            return f11656a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f11657b;
        if (bcVar == null) {
            synchronized (cc.class) {
                try {
                    bcVar = f11657b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11656a);
                        f11657b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

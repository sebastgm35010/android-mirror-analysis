package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class da extends com.google.android.libraries.navigation.internal.adh.bi<da, ct> implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final da f13610a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f13611c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f13612b = com.google.android.libraries.navigation.internal.adh.dj.f15216a;

    static {
        da daVar = new da();
        f13610a = daVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(da.class, daVar);
    }

    private da() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f13610a, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"b", cz.class});
        }
        if (i8 == 3) {
            return new da();
        }
        if (i8 == 4) {
            return new ct();
        }
        if (i8 == 5) {
            return f13610a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f13611c;
        if (bcVar == null) {
            synchronized (da.class) {
                try {
                    bcVar = f13611c;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13610a);
                        f13611c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

package com.google.android.libraries.navigation.internal.yv;

/* JADX INFO: loaded from: classes4.dex */
public final class bt extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bt f41561a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f41562b;

    static {
        bt btVar = new bt();
        f41561a = btVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bt.class, btVar);
    }

    private bt() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f41561a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new bt();
        }
        if (i8 == 4) {
            return new bs();
        }
        if (i8 == 5) {
            return f41561a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f41562b;
        if (bcVar == null) {
            synchronized (bt.class) {
                try {
                    bcVar = f41562b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f41561a);
                        f41562b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

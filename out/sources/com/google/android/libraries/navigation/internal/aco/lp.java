package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class lp extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final lp f14459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f14460b;

    static {
        lp lpVar = new lp();
        f14459a = lpVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(lp.class, lpVar);
    }

    private lp() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f14459a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new lp();
        }
        if (i8 == 4) {
            return new lo();
        }
        if (i8 == 5) {
            return f14459a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f14460b;
        if (bcVar == null) {
            synchronized (lp.class) {
                try {
                    bcVar = f14460b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f14459a);
                        f14460b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

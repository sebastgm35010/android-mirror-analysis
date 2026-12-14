package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class lc extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final lc f14417a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f14418b;

    static {
        lc lcVar = new lc();
        f14417a = lcVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(lc.class, lcVar);
    }

    private lc() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f14417a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new lc();
        }
        if (i8 == 4) {
            return new lb();
        }
        if (i8 == 5) {
            return f14417a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f14418b;
        if (bcVar == null) {
            synchronized (lc.class) {
                try {
                    bcVar = f14418b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f14417a);
                        f14418b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class fu extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final fu f12090a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f12091d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12092b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f12093c = "";

    static {
        fu fuVar = new fu();
        f12090a = fuVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(fu.class, fuVar);
    }

    private fu() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f12090a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"b", com.umeng.analytics.pro.bc.aL});
        }
        if (i8 == 3) {
            return new fu();
        }
        if (i8 == 4) {
            return new ft();
        }
        if (i8 == 5) {
            return f12090a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f12091d;
        if (bcVar == null) {
            synchronized (fu.class) {
                try {
                    bcVar = f12091d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12090a);
                        f12091d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

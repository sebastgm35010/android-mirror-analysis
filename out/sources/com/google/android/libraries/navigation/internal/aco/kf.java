package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class kf extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final kf f14335a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f14336e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14337b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14338c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f14339d;

    static {
        kf kfVar = new kf();
        f14335a = kfVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(kf.class, kfVar);
    }

    private kf() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f14335a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new kf();
        }
        if (i8 == 4) {
            return new ke();
        }
        if (i8 == 5) {
            return f14335a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f14336e;
        if (bcVar == null) {
            synchronized (kf.class) {
                try {
                    bcVar = f14336e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f14335a);
                        f14336e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

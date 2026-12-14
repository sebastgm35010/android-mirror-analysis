package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class gz extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final gz f14016a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f14017d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f14018b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f14019c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f14020e;

    static {
        gz gzVar = new gz();
        f14016a = gzVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(gz.class, gzVar);
    }

    private gz() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f14016a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001စ\u0000\u0002စ\u0001", new Object[]{"e", "b", com.umeng.analytics.pro.bc.aL});
        }
        if (i8 == 3) {
            return new gz();
        }
        if (i8 == 4) {
            return new gy();
        }
        if (i8 == 5) {
            return f14016a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f14017d;
        if (bcVar == null) {
            synchronized (gz.class) {
                try {
                    bcVar = f14017d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f14016a);
                        f14017d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class dz extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final dz f8747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f8748b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8749c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f8750d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f8751e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f8752f = 2;

    static {
        dz dzVar = new dz();
        f8747a = dzVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(dz.class, dzVar);
    }

    private dz() {
        com.google.android.libraries.navigation.internal.adh.x xVar = com.google.android.libraries.navigation.internal.adh.x.f15339b;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f8752f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f8747a, "\u0001\u0002\u0000\u0001\u0006\u0007\u0002\u0000\u0000\u0001\u0006ᐉ\u0004\u0007ဉ\u0005", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new dz();
        }
        if (i8 == 4) {
            return new dy();
        }
        if (i8 == 5) {
            return f8747a;
        }
        if (i8 != 6) {
            this.f8752f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f8748b;
        if (bcVar == null) {
            synchronized (dz.class) {
                try {
                    bcVar = f8748b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f8747a);
                        f8748b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

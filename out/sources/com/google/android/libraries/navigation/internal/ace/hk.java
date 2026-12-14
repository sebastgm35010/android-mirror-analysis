package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class hk extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final hk f12232a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f12233e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12234b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f12235c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ae f12236d;

    static {
        hk hkVar = new hk();
        f12232a = hkVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(hk.class, hkVar);
    }

    private hk() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f12232a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001စ\u0000\u0002ဉ\u0001", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new hk();
        }
        if (i8 == 4) {
            return new hj();
        }
        if (i8 == 5) {
            return f12232a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f12233e;
        if (bcVar == null) {
            synchronized (hk.class) {
                try {
                    bcVar = f12233e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12232a);
                        f12233e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

package com.google.android.libraries.navigation.internal.yv;

/* JADX INFO: loaded from: classes4.dex */
public final class cb extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final cb f41580a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f41581e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f41582b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f41583c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f41584d;

    static {
        cb cbVar = new cb();
        f41580a = cbVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(cb.class, cbVar);
    }

    private cb() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f41580a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဆ\u0000\u0002᠌\u0001", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", bz.f41573a});
        }
        if (i8 == 3) {
            return new cb();
        }
        if (i8 == 4) {
            return new by();
        }
        if (i8 == 5) {
            return f41580a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f41581e;
        if (bcVar == null) {
            synchronized (cb.class) {
                try {
                    bcVar = f41581e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f41580a);
                        f41581e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

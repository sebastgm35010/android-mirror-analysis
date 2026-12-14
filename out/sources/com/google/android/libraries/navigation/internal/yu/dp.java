package com.google.android.libraries.navigation.internal.yu;

/* JADX INFO: loaded from: classes4.dex */
public final class dp extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final dp f41269a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f41270g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f41271b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f41272c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f41273d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f41274e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f41275f;

    static {
        dp dpVar = new dp();
        f41269a = dpVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(dp.class, dpVar);
    }

    private dp() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f41269a, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004င\u0003", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e", "f"});
        }
        if (i8 == 3) {
            return new dp();
        }
        if (i8 == 4) {
            return new Cdo();
        }
        if (i8 == 5) {
            return f41269a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f41270g;
        if (bcVar == null) {
            synchronized (dp.class) {
                try {
                    bcVar = f41270g;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f41269a);
                        f41270g = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

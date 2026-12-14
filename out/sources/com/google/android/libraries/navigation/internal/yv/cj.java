package com.google.android.libraries.navigation.internal.yv;

/* JADX INFO: loaded from: classes4.dex */
public final class cj extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final cj f41594a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f41595g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f41596b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f41597c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f41598d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f41599e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f41600f;

    static {
        cj cjVar = new cj();
        f41594a = cjVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(cj.class, cjVar);
    }

    private cj() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f41594a, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004ဇ\u0003", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e", "f"});
        }
        if (i8 == 3) {
            return new cj();
        }
        if (i8 == 4) {
            return new ci();
        }
        if (i8 == 5) {
            return f41594a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f41595g;
        if (bcVar == null) {
            synchronized (cj.class) {
                try {
                    bcVar = f41595g;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f41594a);
                        f41595g = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

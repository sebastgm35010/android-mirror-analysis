package com.google.android.libraries.navigation.internal.yu;

/* JADX INFO: loaded from: classes4.dex */
public final class g extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f41355a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f41356g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f41357b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f41358c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f41359d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f41360e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public dt f41361f;

    static {
        g gVar = new g();
        f41355a = gVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(g.class, gVar);
    }

    private g() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f41355a, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004ဉ\u0003", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e", "f"});
        }
        if (i8 == 3) {
            return new g();
        }
        if (i8 == 4) {
            return new f();
        }
        if (i8 == 5) {
            return f41355a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f41356g;
        if (bcVar == null) {
            synchronized (g.class) {
                try {
                    bcVar = f41356g;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f41355a);
                        f41356g = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

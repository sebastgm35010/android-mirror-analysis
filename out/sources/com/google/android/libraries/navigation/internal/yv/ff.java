package com.google.android.libraries.navigation.internal.yv;

/* JADX INFO: loaded from: classes4.dex */
public final class ff extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ff f41870a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f41871g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f41872b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.am f41873c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f41874d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f41875e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f41876f;

    static {
        ff ffVar = new ff();
        f41870a = ffVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ff.class, ffVar);
    }

    private ff() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f41870a, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e", "f"});
        }
        if (i8 == 3) {
            return new ff();
        }
        if (i8 == 4) {
            return new fe();
        }
        if (i8 == 5) {
            return f41870a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f41871g;
        if (bcVar == null) {
            synchronized (ff.class) {
                try {
                    bcVar = f41871g;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f41870a);
                        f41871g = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

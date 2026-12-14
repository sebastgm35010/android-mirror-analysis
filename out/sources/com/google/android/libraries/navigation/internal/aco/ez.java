package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class ez extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ez f13801a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f13802h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13803b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13804c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.zp.r f13805d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f13806e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f13807f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f13808g = "";

    static {
        ez ezVar = new ez();
        f13801a = ezVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ez.class, ezVar);
    }

    private ez() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f13801a, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001င\u0000\u0002င\u0002\u0003ဇ\u0003\u0004ဈ\u0004\u0005ဉ\u0001", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "e", "f", "g", "d"});
        }
        if (i8 == 3) {
            return new ez();
        }
        if (i8 == 4) {
            return new ey();
        }
        if (i8 == 5) {
            return f13801a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f13802h;
        if (bcVar == null) {
            synchronized (ez.class) {
                try {
                    bcVar = f13802h;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13801a);
                        f13802h = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

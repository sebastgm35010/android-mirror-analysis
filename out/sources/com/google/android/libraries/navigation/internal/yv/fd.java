package com.google.android.libraries.navigation.internal.yv;

/* JADX INFO: loaded from: classes4.dex */
public final class fd extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final fd f41858a;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f41859l;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f41860b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f41861c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f41862d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f41863e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f41864f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f41865g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f41866h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f41867i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f41868j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f41869k = "";

    static {
        fd fdVar = new fd();
        f41858a = fdVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(fd.class, fdVar);
    }

    private fd() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f41858a, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004ဆ\u0003\u0005င\u0004\u0006ဆ\u0005\u0007င\u0006\bင\u0007\tဈ\b", new Object[]{"b", com.umeng.analytics.pro.bc.aL, fb.f41852a, "d", "e", "f", "g", com.umeng.analytics.pro.bc.aM, com.umeng.analytics.pro.bc.aI, "j", "k"});
        }
        if (i8 == 3) {
            return new fd();
        }
        if (i8 == 4) {
            return new fa();
        }
        if (i8 == 5) {
            return f41858a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f41859l;
        if (bcVar == null) {
            synchronized (fd.class) {
                try {
                    bcVar = f41859l;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f41858a);
                        f41859l = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

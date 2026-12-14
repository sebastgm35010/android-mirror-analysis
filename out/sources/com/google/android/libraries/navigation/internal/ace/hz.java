package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class hz extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final hz f12260a;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f12261m;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12262b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12263c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f12264d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12265e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f12267g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f12269i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f12270j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public bw f12271k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public bw f12272l;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bq f12266f = com.google.android.libraries.navigation.internal.adh.bj.f15127a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f12268h = "";

    static {
        hz hzVar = new hz();
        f12260a = hzVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(hz.class, hzVar);
    }

    private hz() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f12260a, "\u0001\n\u0000\u0001\u0001\u000f\n\u0000\u0001\u0000\u0001ဆ\u0000\u0002င\u0003\u0003\u0016\u0004ဈ\u0006\bဏ\u0005\nဉ\n\u000bဉ\u000b\fင\b\u000eင\t\u000fဆ\u0002", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "e", "f", com.umeng.analytics.pro.bc.aM, "g", "k", "l", com.umeng.analytics.pro.bc.aI, "j", "d"});
        }
        if (i8 == 3) {
            return new hz();
        }
        if (i8 == 4) {
            return new hy();
        }
        if (i8 == 5) {
            return f12260a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f12261m;
        if (bcVar == null) {
            synchronized (hz.class) {
                try {
                    bcVar = f12261m;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12260a);
                        f12261m = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

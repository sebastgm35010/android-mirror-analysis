package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class ay extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ay f11519a;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f11520q;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11521b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11524e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11525f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f11526g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f11527h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f11528i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f11530k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f11532m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f11533n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f11534o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f11535p;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f11522c = com.google.android.libraries.navigation.internal.adh.dj.f15216a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bq f11523d = com.google.android.libraries.navigation.internal.adh.bj.f15127a;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f11529j = "";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f11531l = "";

    static {
        ay ayVar = new ay();
        f11519a = ayVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ay.class, ayVar);
    }

    private ay() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f11519a, "\u0001\u000e\u0000\u0001\u0001\u000e\u000e\u0000\u0002\u0000\u0001\u001b\u0002ဆ\u0001\u0003င\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006\u0016\u0007ဈ\u0005\bင\u0006\tင\u0000\nဈ\u0007\u000bင\b\f᠌\t\r᠌\n\u000e᠌\u000b", new Object[]{"b", com.umeng.analytics.pro.bc.aL, hz.class, "f", "g", com.umeng.analytics.pro.bc.aM, com.umeng.analytics.pro.bc.aI, "d", "j", "k", "e", "l", "m", "n", aw.f11513a, "o", as.f11503a, "p", au.f11508a});
        }
        if (i8 == 3) {
            return new ay();
        }
        if (i8 == 4) {
            return new ar();
        }
        if (i8 == 5) {
            return f11519a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f11520q;
        if (bcVar == null) {
            synchronized (ay.class) {
                try {
                    bcVar = f11520q;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11519a);
                        f11520q = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

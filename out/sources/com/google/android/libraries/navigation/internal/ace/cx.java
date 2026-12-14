package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class cx extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final cx f11733a;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f11734q;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11735b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f11739f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f11740g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.acy.b f11741h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f11744k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f11745l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f11746m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f11747n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f11748o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f11749p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.zu.b f11750r;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f11736c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f11737d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f11738e = "";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f11742i = "";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f11743j = "";

    static {
        cx cxVar = new cx();
        f11733a = cxVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(cx.class, cxVar);
    }

    private cx() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f11733a, "\u0001\u000f\u0000\u0001\u0001\u0014\u000f\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003စ\u0004\u0004စ\u0005\u0005ဈ\t\u0006ဇ\u000b\bဇ\u000e\tဈ\u0003\nဇ\u000f\rဈ\n\u000eင\u0010\u000fင\u0012\u0010ဇ\f\u0011ဉ\u0002\u0014ဉ\u0007", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "f", "g", com.umeng.analytics.pro.bc.aI, "k", "m", "e", "n", "j", "o", "p", "l", "r", com.umeng.analytics.pro.bc.aM});
        }
        if (i8 == 3) {
            return new cx();
        }
        if (i8 == 4) {
            return new cw();
        }
        if (i8 == 5) {
            return f11733a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f11734q;
        if (bcVar == null) {
            synchronized (cx.class) {
                try {
                    bcVar = f11734q;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11733a);
                        f11734q = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

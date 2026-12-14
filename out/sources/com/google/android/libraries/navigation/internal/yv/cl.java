package com.google.android.libraries.navigation.internal.yv;

/* JADX INFO: loaded from: classes4.dex */
public final class cl extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final cl f41601a;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f41602r;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f41603b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f41604c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f41605d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.ed f41606e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.aed.b f41607f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f41608g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f41609h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f41610i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f41611j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f41612k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f41613l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f41614m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f41615n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f41616o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f41617p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f41618q;

    static {
        cl clVar = new cl();
        f41601a = clVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(cl.class, clVar);
    }

    private cl() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f41601a, "\u0001\u000f\u0000\u0001\u0001\u001c\u000f\u0000\u0000\u0000\u0001᠌\u0000\u0002ဇ\u0001\u0003ဉ\u0002\u0006ဉ\u0003\u0007င\u0005\bင\u0006\t᠌\u0007\nဇ\b\fင\t\rင\n\u000eဏ\u000b\u000fင\f\u0011င\u000f\u001bဂ\u0004\u001cဏ\r", new Object[]{"b", com.umeng.analytics.pro.bc.aL, cm.f41619a, "d", "e", "f", com.umeng.analytics.pro.bc.aM, com.umeng.analytics.pro.bc.aI, "j", com.google.android.libraries.navigation.internal.acv.ak.f14764a, "k", "l", "m", "n", "o", "q", "g", "p"});
        }
        if (i8 == 3) {
            return new cl();
        }
        if (i8 == 4) {
            return new ck();
        }
        if (i8 == 5) {
            return f41601a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f41602r;
        if (bcVar == null) {
            synchronized (cl.class) {
                try {
                    bcVar = f41602r;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f41601a);
                        f41602r = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

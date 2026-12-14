package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class lq extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final lq f14461a;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f14462v;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14463b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14464c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.acn.z f14467f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f14469h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f14470i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.acn.h f14473l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f14476o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ll f14477p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public co f14478q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f14479r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f14480s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public cq f14481t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public lp f14482u;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f14465d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f14466e = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f14468g = "";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f14471j = "";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f14472k = 4;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f14474m = "";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f14475n = "";

    static {
        lq lqVar = new lq();
        f14461a = lqVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(lq.class, lqVar);
    }

    private lq() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f14461a, "\u0001\u0013\u0000\u0001\u0001\u001d\u0013\u0000\u0000\u0000\u0001ဈ\u0001\u0002ဈ\u0002\u0003ဉ\u0003\u0004ဈ\b\u0005᠌\t\u0006᠌\u0000\u0007ဉ\n\rဈ\f\u000eဈ\u000e\u0012ဇ\u0010\u0013ဈ\u0004\u0015ဇ\u0006\u0016င\u0007\u0017ဉ\u0011\u0018ဉ\u0012\u0019᠌\u0013\u001bင\u0014\u001cဉ\u0015\u001dဉ\u0016", new Object[]{"b", "d", "e", "f", "j", "k", lg.f14431a, com.umeng.analytics.pro.bc.aL, lm.f14452a, "l", "m", "n", "o", "g", com.umeng.analytics.pro.bc.aM, com.umeng.analytics.pro.bc.aI, "p", "q", "r", li.f14441a, com.umeng.analytics.pro.bc.aH, com.umeng.analytics.pro.bc.aO, com.umeng.analytics.pro.bc.aN});
        }
        if (i8 == 3) {
            return new lq();
        }
        if (i8 == 4) {
            return new lf();
        }
        if (i8 == 5) {
            return f14461a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f14462v;
        if (bcVar == null) {
            synchronized (lq.class) {
                try {
                    bcVar = f14462v;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f14461a);
                        f14462v = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

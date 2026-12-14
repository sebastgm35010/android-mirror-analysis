package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class ht extends com.google.android.libraries.navigation.internal.adh.be implements com.google.android.libraries.navigation.internal.adh.bf {
    private static volatile com.google.android.libraries.navigation.internal.adh.dg B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ht f14083a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14084b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public id f14086d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.zq.ap f14087e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ho f14088f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ib f14089g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ah f14090h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f14091i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f14092j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f14094l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f14095m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f14096n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f14097o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f14098p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.acn.h f14099q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f14100r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f14101s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f14102t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f14103u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f14104v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f14105w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f14106x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f14107y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f14108z;
    private byte C = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f14085c = "";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f14093k = 3;

    static {
        ht htVar = new ht();
        f14083a = htVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ht.class, htVar);
    }

    private ht() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
        this.f14097o = djVar;
        this.f14098p = djVar;
        this.f14100r = djVar;
        this.f14103u = true;
        this.f14104v = djVar;
        this.f14106x = djVar;
        this.f14107y = djVar;
        this.f14108z = djVar;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.C);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f14083a, "\u0001\u0018\u0000\u0001\u0001\u001b\u0018\u0000\u0007\u0004\u0001ᐉ\u0001\u0003ဉ\u0004\u0005ᐉ\u0005\u0006ဈ\u0000\u0007᠌\u0006\b᠌\u0007\t᠌\b\n᠌\t\u000bင\n\fЛ\r\u001b\u000eဉ\f\u000fЛ\u0010င\r\u0012င\u000b\u0013ဉ\u0003\u0014\u001b\u0015᠌\u0011\u0016\u001b\u0017ဇ\u000e\u0018ဇ\u0010\u0019\u001b\u001a\u001b\u001bဉ\u0002", new Object[]{"b", "d", "g", com.umeng.analytics.pro.bc.aM, com.umeng.analytics.pro.bc.aL, com.umeng.analytics.pro.bc.aI, com.google.android.libraries.navigation.internal.zp.k.f42574a, "j", hr.f14071a, "k", hp.f14065a, "l", gv.f14005a, "m", "o", bh.class, "p", dq.class, "q", "r", dk.class, com.umeng.analytics.pro.bc.aH, "n", "f", com.umeng.analytics.pro.bc.aK, hg.class, "w", ek.f13760a, "x", hm.class, com.umeng.analytics.pro.bc.aO, com.umeng.analytics.pro.bc.aN, com.umeng.analytics.pro.bc.aJ, hc.class, "y", hi.class, "e"});
        }
        if (i8 == 3) {
            return new ht();
        }
        if (i8 == 4) {
            return new gu();
        }
        if (i8 == 5) {
            return f14083a;
        }
        if (i8 != 6) {
            this.C = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = B;
        if (bcVar == null) {
            synchronized (ht.class) {
                try {
                    bcVar = B;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f14083a);
                        B = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

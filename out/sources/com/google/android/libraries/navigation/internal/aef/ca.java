package com.google.android.libraries.navigation.internal.aef;

/* JADX INFO: loaded from: classes4.dex */
public final class ca extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ca f16539a;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f16540v;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f16541b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16542c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f16543d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f16544e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f16545f = 20160;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f16546g = 10;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bq f16547h = com.google.android.libraries.navigation.internal.adh.bj.f15127a;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f16548i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f16549j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f16550k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.yu.q f16551l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f16552m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f16553n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f16554o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f16555p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f16556q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f16557r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f16558s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f16559t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f16560u;

    static {
        ca caVar = new ca();
        f16539a = caVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ca.class, caVar);
    }

    private ca() {
        com.google.android.libraries.navigation.internal.adh.x xVar = com.google.android.libraries.navigation.internal.adh.x.f15339b;
        this.f16548i = 1;
        this.f16549j = 60;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f16539a, "\u0001\u0010\u0000\u0004\u0004\u0085\u0010\u0000\u0001\u0000\u0004င\u0002\u0005င\u0003\n\u0016\u000b᠌\u0012/ဇ15င/Dဉ?FဇAMဇHYဇSmဇTuဇmvဇnw᠌o\u0081ဇy\u0085ဇ{", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e", "f", "g", com.umeng.analytics.pro.bc.aM, com.umeng.analytics.pro.bc.aI, by.f16531a, "k", "j", "l", "m", "n", "o", "p", "q", "r", com.umeng.analytics.pro.bc.aH, bw.f16524a, com.umeng.analytics.pro.bc.aO, com.umeng.analytics.pro.bc.aN});
        }
        if (i8 == 3) {
            return new ca();
        }
        if (i8 == 4) {
            return new bv();
        }
        if (i8 == 5) {
            return f16539a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f16540v;
        if (bcVar == null) {
            synchronized (ca.class) {
                try {
                    bcVar = f16540v;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f16539a);
                        f16540v = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

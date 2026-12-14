package com.google.android.libraries.navigation.internal.abd;

/* JADX INFO: loaded from: classes4.dex */
public final class m extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f10360a;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f10361p;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10362b;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f10370j;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f10373m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f10374n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f10375o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f10376q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f10377r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f10378s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f10379t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f10380u;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f10363c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f10364d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f10365e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f10366f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f10367g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f10368h = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f10369i = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f10371k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f10372l = 360;

    static {
        m mVar = new m();
        f10360a = mVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(m.class, mVar);
    }

    private m() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f10360a, "\u0001\r\u0000\u0006\u0001Ƴ\r\u0000\u0000\u0000\u0001ဇ\u0000\tဇ\u0007\u0012ဇ\u0011\u0016ဇ\u0016\u0017ဇ\u0012\u0018ဇ\u0017\u0019ဇ\b©ဇ*ãင_æငaĄဇiƞဇ\u0081Ƴဇ¢", new Object[]{"b", "q", "r", com.umeng.analytics.pro.bc.aH, com.umeng.analytics.pro.bc.aO, com.umeng.analytics.pro.bc.aN, com.umeng.analytics.pro.bc.aL, "d", "f", com.umeng.analytics.pro.bc.aM, "g", com.umeng.analytics.pro.bc.aI, "e", "j", "k", "l", "m", "n", "o"});
        }
        if (i8 == 3) {
            return new m();
        }
        if (i8 == 4) {
            return new l();
        }
        if (i8 == 5) {
            return f10360a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f10361p;
        if (bcVar == null) {
            synchronized (m.class) {
                try {
                    bcVar = f10361p;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10360a);
                        f10361p = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

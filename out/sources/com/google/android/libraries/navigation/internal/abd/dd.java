package com.google.android.libraries.navigation.internal.abd;

/* JADX INFO: loaded from: classes4.dex */
public final class dd extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final dd f10166a;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f10167q;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10168b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f10169c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f10170d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f10171e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f10172f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f10173g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f10174h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f10175i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f10176j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f10177k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f10178l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f10179m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f10180n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f10181o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f10182p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f10183r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f10184s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f10185t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f10186u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f10187v;

    static {
        dd ddVar = new dd();
        f10166a = ddVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(dd.class, ddVar);
    }

    private dd() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
        this.f10173g = 131072;
        this.f10174h = 10;
        this.f10177k = -1;
        this.f10182p = -1;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f10166a, "\u0001\r\u0000\u0005+¹\r\u0000\u0000\u0000+ဇ\u000e.ဇ\u0011`ဇ=kငH\u0088ငe¢ဇ\u0081¤ဇ\u0083¥င\u0084¦ဇ\u0085°ဇ\u008e¶ဇ\u0093·ဇ\u0094¹င\u0095", new Object[]{"b", com.umeng.analytics.pro.bc.aH, com.umeng.analytics.pro.bc.aO, com.umeng.analytics.pro.bc.aN, com.umeng.analytics.pro.bc.aK, "d", "e", "f", "g", com.umeng.analytics.pro.bc.aM, com.umeng.analytics.pro.bc.aI, "j", "k", "l", "m", "n", "o", "p"});
        }
        if (i8 == 3) {
            return new dd();
        }
        if (i8 == 4) {
            return new dc();
        }
        if (i8 == 5) {
            return f10166a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f10167q;
        if (bcVar == null) {
            synchronized (dd.class) {
                try {
                    bcVar = f10167q;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10166a);
                        f10167q = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

package com.google.android.libraries.navigation.internal.aef;

/* JADX INFO: loaded from: classes4.dex */
public final class hn extends com.google.android.libraries.navigation.internal.adh.be implements com.google.android.libraries.navigation.internal.adh.bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final hn f17108a;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f17109q;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17110b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f17111c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.aba.b f17112d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f17113e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f17114f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public hv f17115g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f17116h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f17117i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f17118j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f17119k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.acn.al f17120l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f17121m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public in f17122n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f17123o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.acv.h f17124p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private byte f17125r = 2;

    static {
        hn hnVar = new hn();
        f17108a = hnVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(hn.class, hnVar);
    }

    private hn() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
        this.f17111c = djVar;
        this.f17113e = 2;
        this.f17114f = djVar;
        this.f17116h = 2;
        this.f17117i = djVar;
        com.google.android.libraries.navigation.internal.adh.x xVar = com.google.android.libraries.navigation.internal.adh.x.f15339b;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f17125r);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f17108a, "\u0001\u000e\u0000\u0001\u0001%\u000e\u0000\u0003\u0001\u0001\u001b\u0003ဉ\u0000\u0005᠌\u0001\u0006ဉ\u0002\u0007᠌\u0003\t\u001b\u000eဇ\b\u000fᐉ\t\u0010ဇ\n\u0013ဉ\f\u0016ဇ\r ဇ\u0007\"ဉ\u000f%\u001b", new Object[]{"b", com.umeng.analytics.pro.bc.aL, com.google.android.libraries.navigation.internal.aco.lq.class, "d", "e", com.google.android.libraries.navigation.internal.aco.fv.f13903a, "g", com.umeng.analytics.pro.bc.aM, com.google.android.libraries.navigation.internal.aco.bl.f13464a, com.umeng.analytics.pro.bc.aI, com.google.android.libraries.navigation.internal.aco.ky.class, "k", "l", "m", "n", "o", "j", "p", "f", com.google.android.libraries.navigation.internal.aco.gc.class});
        }
        if (i8 == 3) {
            return new hn();
        }
        if (i8 == 4) {
            return new hm();
        }
        if (i8 == 5) {
            return f17108a;
        }
        if (i8 != 6) {
            this.f17125r = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f17109q;
        if (bcVar == null) {
            synchronized (hn.class) {
                try {
                    bcVar = f17109q;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17108a);
                        f17109q = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

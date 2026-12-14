package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class ff extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ff f13822a;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f13823r;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13824b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.zp.d f13826d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public bm f13827e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.zp.d f13828f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f13829g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.zp.d f13830h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ev f13831i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f13832j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public fe f13833k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public gl f13834l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ez f13835m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ex f13836n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public n f13837o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f13838p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f13839q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private byte f13840s = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f13825c = "";

    static {
        ff ffVar = new ff();
        f13822a = ffVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ff.class, ffVar);
    }

    private ff() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
        this.f13832j = djVar;
        this.f13839q = djVar;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f13840s);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f13822a, "\u0001\u000f\u0000\u0001\u0001\u0011\u000f\u0000\u0002\u0001\u0001ဉ\u0002\u0002ဉ\u0004\u0003ဉ\b\u0004\u001a\u0006ဉ\t\u0007ဈ\u0000\tဉ\u0005\nခ\u0006\u000bဉ\u0007\fဉ\u000b\rဉ\r\u000e᠌\u000e\u000f\u001b\u0010ᐉ\n\u0011ဉ\f", new Object[]{"b", "d", "e", com.umeng.analytics.pro.bc.aI, "j", "k", com.umeng.analytics.pro.bc.aL, "f", "g", com.umeng.analytics.pro.bc.aM, "m", "o", "p", er.f13786a, "q", com.google.android.libraries.navigation.internal.acv.k.class, "l", "n"});
        }
        if (i8 == 3) {
            return new ff();
        }
        if (i8 == 4) {
            return new et();
        }
        if (i8 == 5) {
            return f13822a;
        }
        if (i8 != 6) {
            this.f13840s = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f13823r;
        if (bcVar == null) {
            synchronized (ff.class) {
                try {
                    bcVar = f13823r;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13822a);
                        f13823r = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

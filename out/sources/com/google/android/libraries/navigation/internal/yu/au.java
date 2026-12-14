package com.google.android.libraries.navigation.internal.yu;

/* JADX INFO: loaded from: classes4.dex */
public final class au extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final au f41011a;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f41012t;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f41013b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f41014c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f41015d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ek f41016e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public y f41017f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f41018g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public m f41020i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public em f41022k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public es f41023l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public aa f41024m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public cq f41025n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public i f41026o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public cu f41027p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f41028q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public dg f41029r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ba f41030s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private s f41031u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private bm f41032v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private eg f41033w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private byte f41034x = 2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f41019h = com.google.android.libraries.navigation.internal.adh.dj.f15216a;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bq f41021j = com.google.android.libraries.navigation.internal.adh.bj.f15127a;

    static {
        au auVar = new au();
        f41011a = auVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(au.class, auVar);
    }

    private au() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f41034x);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f41011a, "\u0001\u0013\u0000\u0002\u0003?\u0013\u0000\u0002\u0006\u0003င\u0002\u0010ᐉ\f\u0011ᐉ\r\u0012ဉ\u0006\u0013ဉ\u000e\u0014ဉ\u000f\u0015ဉ\u0010\u0016ᐉ\u0011\u0018ဂ\u0007\u0019င\u0013\u001bЛ\u001cဉ\u0015\u001dᐉ\u0016\u001fဉ\t#'$ᐉ\b/ဉ 3ဉ$?ဉ\u0005", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "k", "l", "f", "m", "n", "o", "p", "g", "q", com.umeng.analytics.pro.bc.aM, as.class, "r", com.umeng.analytics.pro.bc.aK, com.umeng.analytics.pro.bc.aI, "j", com.umeng.analytics.pro.bc.aN, com.umeng.analytics.pro.bc.aH, "w", "e"});
        }
        if (i8 == 3) {
            return new au();
        }
        if (i8 == 4) {
            return new at();
        }
        if (i8 == 5) {
            return f41011a;
        }
        if (i8 != 6) {
            this.f41034x = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f41012t;
        if (bcVar == null) {
            synchronized (au.class) {
                try {
                    bcVar = f41012t;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f41011a);
                        f41012t = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

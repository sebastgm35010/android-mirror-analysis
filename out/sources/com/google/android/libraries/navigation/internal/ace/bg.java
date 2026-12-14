package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class bg extends com.google.android.libraries.navigation.internal.adh.be implements com.google.android.libraries.navigation.internal.adh.bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bg f11563a;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f11564q;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11565b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ir f11566c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f11567d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11568e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ge f11569f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public fg f11570g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public aq f11571h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public jj f11572i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ef f11573j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public gy f11574k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public hi f11575l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public gu f11576m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f11577n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f11578o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f11579p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.adc.d f11580r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private cl f11581s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private byte f11582t = 2;

    static {
        bg bgVar = new bg();
        f11563a = bgVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bg.class, bgVar);
    }

    private bg() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
        this.f11567d = djVar;
        com.google.android.libraries.navigation.internal.adh.x xVar = com.google.android.libraries.navigation.internal.adh.x.f15339b;
        this.f11578o = djVar;
        this.f11579p = djVar;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f11582t);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f11563a, "\u0001\u0010\u0000\u0001\u0001\u0014\u0010\u0000\u0003\n\u0001ᐉ\u0000\u0002ဉ\u0001\u0003Л\u0006ᐉ\u0005\u0007ᐉ\u0006\bᐉ\u0007\tᐉ\b\nᐉ\t\u000bᐉ\u000b\rဉ\u0012\u000eင\u0013\u000f\u001b\u0010ဋ\u0002\u0011ᐉ\r\u0013\u001b\u0014ᐉ\u000e", new Object[]{"b", "r", com.umeng.analytics.pro.bc.aL, "d", fy.class, "f", "g", com.umeng.analytics.pro.bc.aM, com.umeng.analytics.pro.bc.aI, "j", "k", "m", "n", "o", eo.class, "e", "l", "p", bu.class, com.umeng.analytics.pro.bc.aH});
        }
        if (i8 == 3) {
            return new bg();
        }
        if (i8 == 4) {
            return new bf();
        }
        if (i8 == 5) {
            return f11563a;
        }
        if (i8 != 6) {
            this.f11582t = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f11564q;
        if (bcVar == null) {
            synchronized (bg.class) {
                try {
                    bcVar = f11564q;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11563a);
                        f11564q = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

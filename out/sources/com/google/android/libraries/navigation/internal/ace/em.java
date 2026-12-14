package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class em extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final em f11905a;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f11906x;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11907b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11908c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11909d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f11910e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bq f11911f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ch f11912g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public il f11913h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f11914i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f11915j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f11916k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f11917l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f11918m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f11919n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f11920o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f11921p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ai f11922q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f11923r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f11924s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public n f11925t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f11926u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f11927v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f11928w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private byte f11929y = 2;

    static {
        em emVar = new em();
        f11905a = emVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(em.class, emVar);
    }

    private em() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
        this.f11910e = djVar;
        this.f11911f = com.google.android.libraries.navigation.internal.adh.bj.f15127a;
        this.f11915j = 1;
        this.f11916k = 1;
        this.f11928w = djVar;
    }

    public static /* synthetic */ void c(em emVar) {
        emVar.f11907b |= 64;
        emVar.f11914i = Integer.MAX_VALUE;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f11929y);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f11905a, "\u0001\u0015\u0000\u0001\u0001\u0015\u0015\u0000\u0003\u0002\u0001ဆ\u0000\u0002ဆ\u0001\u0003Л\u0004ဉ\u0004\u0005ᐉ\u0005\u0006င\u0006\u0007ဇ\t\b'\t᠌\u0007\n᠌\b\u000bဏ\n\fဏ\u000b\rဏ\f\u000e᠌\r\u000fဉ\u000e\u0010င\u0010\u0011င\u000f\u0012ဉ\u0011\u0013င\u0012\u0014\u001b\u0015င\u0013", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e", cr.class, "g", com.umeng.analytics.pro.bc.aM, com.umeng.analytics.pro.bc.aI, "l", "f", "j", a.f11455a, "k", ei.f11894a, "m", "n", "o", "p", ek.f11900a, "q", com.umeng.analytics.pro.bc.aH, "r", com.umeng.analytics.pro.bc.aO, com.umeng.analytics.pro.bc.aN, "w", dv.class, com.umeng.analytics.pro.bc.aK});
        }
        if (i8 == 3) {
            return new em();
        }
        if (i8 == 4) {
            return new eh();
        }
        if (i8 == 5) {
            return f11905a;
        }
        if (i8 != 6) {
            this.f11929y = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f11906x;
        if (bcVar == null) {
            synchronized (em.class) {
                try {
                    bcVar = f11906x;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11905a);
                        f11906x = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

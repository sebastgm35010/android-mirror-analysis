package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class ed extends com.google.android.libraries.navigation.internal.adh.be implements eg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ed f11866a;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f11867w;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11868b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public dt f11869c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public dt f11870d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public d f11871e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public gm f11872f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f11874h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f11875i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f11876j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f11877k;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f11880n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f11881o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f11883q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f11884r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f11885s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f11886t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public fq f11887u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f11888v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private byte f11889x = 2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f11873g = 9;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f11878l = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f11879m = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bq f11882p = com.google.android.libraries.navigation.internal.adh.bj.f15127a;

    static {
        ed edVar = new ed();
        f11866a = edVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ed.class, edVar);
    }

    private ed() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
        this.f11883q = djVar;
        this.f11884r = djVar;
        this.f11885s = djVar;
        this.f11886t = djVar;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f11889x);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f11866a, "\u0001\u0014\u0000\u0001\u0001Ϩ\u0014\u0000\u0005\u0006\u0001ᐉ\u0000\u0002ᐉ\u0001\u0003ᐉ\u0003\u0004ᐉ\u0004\u0005ဂ\u000e\u0007᠌\u0006\bင\r\tင\u000f\nဆ\u0010\u000bင\b\fင\t\rင\n\u000eင\u0007\u0010'\u0011\u001b\u0012Л\u0013\u001b\u0014\u001b\u0016ᐉ\u0011Ϩင\u0013", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e", "f", "m", "g", eb.f11847a, "l", "n", "o", com.umeng.analytics.pro.bc.aI, "j", "k", com.umeng.analytics.pro.bc.aM, "p", "q", u.class, "r", dy.class, com.umeng.analytics.pro.bc.aH, ea.class, com.umeng.analytics.pro.bc.aO, by.class, com.umeng.analytics.pro.bc.aN, com.umeng.analytics.pro.bc.aK});
        }
        if (i8 == 3) {
            return new ed();
        }
        if (i8 == 4) {
            return new dw();
        }
        if (i8 == 5) {
            return f11866a;
        }
        if (i8 != 6) {
            this.f11889x = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f11867w;
        if (bcVar == null) {
            synchronized (ed.class) {
                try {
                    bcVar = f11867w;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11866a);
                        f11867w = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ace.eg
    public final dt c() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.ace.eg
    public final dt d() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.ace.eg
    public final boolean e() {
        throw null;
    }
}

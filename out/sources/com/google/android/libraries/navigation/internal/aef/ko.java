package com.google.android.libraries.navigation.internal.aef;

/* JADX INFO: loaded from: classes4.dex */
public final class ko extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ko f17431a;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f17432z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17433b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f17434c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.aeg.z f17436e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.aeg.z f17437f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f17438g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f17439h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f17440i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f17441j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f17442k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f17443l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f17444m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f17445n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f17446o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.aco.fr f17447p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.zt.b f17448q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f17449r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public String f17450s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f17451t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.zp.d f17452u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.zp.d f17453v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.zp.d f17454w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public long f17455x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public long f17456y;
    private byte A = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f17435d = 127;

    static {
        ko koVar = new ko();
        f17431a = koVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ko.class, koVar);
    }

    private ko() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
        this.f17440i = "";
        this.f17441j = "";
        this.f17442k = "";
        this.f17443l = "";
        this.f17444m = "";
        this.f17445n = "";
        this.f17446o = "";
        this.f17449r = "";
        this.f17450s = "";
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.A);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f17431a, "\u0001\u0017\u0000\u0001\u0001\u0018\u0017\u0000\u0000\u0003\u0001စ\u0000\u0002᠌\u0001\u0004ᐉ\u0002\u0005ဈ\u0006\u0006ဈ\t\u0007ဈ\n\bဈ\u000b\tᐉ\u0003\nᐉ\r\u000bင\u0004\fင\u0005\rဈ\u0007\u000eဈ\u000f\u000fဈ\u0010\u0010ခ\u0011\u0011ဉ\u0012\u0012ဉ\u0013\u0013ဈ\f\u0014ဂ\u0015\u0015ဂ\u0016\u0016ဈ\b\u0017ဉ\u0014\u0018ဉ\u000e", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", km.f17404a, "e", com.umeng.analytics.pro.bc.aI, "l", "m", "n", "f", "p", "g", com.umeng.analytics.pro.bc.aM, "j", "r", com.umeng.analytics.pro.bc.aH, com.umeng.analytics.pro.bc.aO, com.umeng.analytics.pro.bc.aN, com.umeng.analytics.pro.bc.aK, "o", "x", "y", "k", "w", "q"});
        }
        if (i8 == 3) {
            return new ko();
        }
        if (i8 == 4) {
            return new kl();
        }
        if (i8 == 5) {
            return f17431a;
        }
        if (i8 != 6) {
            this.A = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f17432z;
        if (bcVar == null) {
            synchronized (ko.class) {
                try {
                    bcVar = f17432z;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17431a);
                        f17432z = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

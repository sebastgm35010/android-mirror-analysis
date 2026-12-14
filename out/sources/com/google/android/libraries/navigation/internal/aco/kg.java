package com.google.android.libraries.navigation.internal.aco;

import androidx.exifinterface.media.ExifInterface;

/* JADX INFO: loaded from: classes4.dex */
public final class kg extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {
    private static volatile com.google.android.libraries.navigation.internal.adh.dg B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final kg f14340a;
    public String A;
    private int C;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14341b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f14345f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public id f14346g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f14347h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ig f14348i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.acw.f f14349j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f14350k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f14351l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f14352m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ej f14353n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public cs f14354o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f14355p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public je f14356q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f14357r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public String f14358s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.x f14359t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.x f14360u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public kd f14361v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f14362w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f14363x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public da f14364y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f14365z;
    private byte D = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f14342c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f14343d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f14344e = 1;

    static {
        kg kgVar = new kg();
        f14340a = kgVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(kg.class, kgVar);
    }

    private kg() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
        this.f14347h = djVar;
        this.f14350k = djVar;
        com.google.android.libraries.navigation.internal.adh.x xVar = com.google.android.libraries.navigation.internal.adh.x.f15339b;
        this.f14352m = djVar;
        this.f14358s = "";
        com.google.android.libraries.navigation.internal.adh.x xVar2 = com.google.android.libraries.navigation.internal.adh.x.f15339b;
        this.f14359t = xVar2;
        this.f14360u = xVar2;
        this.f14362w = djVar;
        this.f14365z = djVar;
        this.A = "";
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.D);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f14340a, "\u0001\u0017\u0000\u0002\u00013\u0017\u0000\u0005\u0006\u0001ᐉ\u0004\u0002Л\u0004ᐉ\u0005\u0005ဈ\u0000\u0006ဈ\u0001\tင\t\f\u001a\u0012ဉ\u000f\u0016ဇ\u0010\u0017ᐉ\u0011\u001aည\u0015\u001bည\u0016\u001cᐉ\u0018!င\u0012\"\u001b$᠌\u001c(ဉ\u001e*᠌\u0002.ဈ\u0013/Л0\u001b1ဈ 3ဉ\u0006", new Object[]{"b", "C", "g", com.umeng.analytics.pro.bc.aM, gh.class, com.umeng.analytics.pro.bc.aI, com.umeng.analytics.pro.bc.aL, "d", "l", "m", "o", "p", "q", com.umeng.analytics.pro.bc.aO, com.umeng.analytics.pro.bc.aN, com.umeng.analytics.pro.bc.aK, "r", "w", kk.class, "x", ka.f14308a, "y", "e", fv.f13903a, com.umeng.analytics.pro.bc.aH, "k", ej.class, com.umeng.analytics.pro.bc.aJ, kf.class, ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "j"});
        }
        if (i8 == 3) {
            return new kg();
        }
        if (i8 == 4) {
            return new jz();
        }
        if (i8 == 5) {
            return f14340a;
        }
        if (i8 != 6) {
            this.D = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = B;
        if (bcVar == null) {
            synchronized (kg.class) {
                try {
                    bcVar = B;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f14340a);
                        B = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }

    public final void c() {
        com.google.android.libraries.navigation.internal.adh.bz bzVar = this.f14347h;
        if (bzVar.c()) {
            return;
        }
        this.f14347h = com.google.android.libraries.navigation.internal.adh.bi.y(bzVar);
    }
}

package com.google.android.libraries.navigation.internal.aef;

import androidx.exifinterface.media.ExifInterface;

/* JADX INFO: loaded from: classes4.dex */
public final class hv extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final hv f17144a;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f17145x;
    private boolean A;
    private boolean B;
    private com.google.android.libraries.navigation.internal.acv.b C;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17146b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f17147c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f17149e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.aco.jy f17150f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public il f17151g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.aco.by f17152h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.aco.ku f17153i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.aco.la f17154j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f17156l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f17158n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.acv.v f17159o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.aco.ge f17160p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.aco.ga f17161q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.aco.d f17162r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.acs.b f17163s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.acv.n f17164t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f17165u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f17166v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.zr.b f17167w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f17168y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f17169z;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f17148d = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f17155k = 3;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f17157m = 1;

    static {
        hv hvVar = new hv();
        f17144a = hvVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(hv.class, hvVar);
    }

    private hv() {
        com.google.android.libraries.navigation.internal.adh.bj bjVar = com.google.android.libraries.navigation.internal.adh.bj.f15127a;
        this.A = true;
    }

    public static /* synthetic */ void e(hv hvVar) {
        hvVar.f17146b |= 4194304;
        hvVar.f17168y = true;
    }

    public static /* synthetic */ void g(hv hvVar) {
        hvVar.f17146b |= 16777216;
        hvVar.f17169z = true;
    }

    public static /* synthetic */ void h(hv hvVar) {
        hvVar.f17146b |= 268435456;
        hvVar.A = false;
    }

    public static /* synthetic */ void i(hv hvVar) {
        hvVar.f17146b |= 536870912;
        hvVar.B = true;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f17144a, "\u0001\u0018\u0001\u0002\u0001N\u0018\u0000\u0000\u0000\u0001ဉ\u0001\u0002ဉ\u0002\u0004ဇ\u0016\u0006ဉ\u0017\u0007ဇ\f\bဇ\u0018\tဉ\u0019\u0011ဉ\u0000\u0017ဉ\u001b\u0018ဉ\u0014\u0019ဇ\u001c\u001aဇ\u001d'င\b,ဉ\u00036᠌\u000b8ဉ*9ဉ+<င\n?ဉ-@<\u0000Dဉ\u0004Hဇ1Iဇ2Nဉ7", new Object[]{"e", "d", "b", com.umeng.analytics.pro.bc.aL, "g", com.umeng.analytics.pro.bc.aM, "y", "p", "n", com.umeng.analytics.pro.bc.aJ, "q", "f", "r", "o", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "B", "k", com.umeng.analytics.pro.bc.aI, "m", ht.f17138a, com.umeng.analytics.pro.bc.aH, com.umeng.analytics.pro.bc.aO, "l", "C", com.google.android.libraries.navigation.internal.aco.fy.class, "j", com.umeng.analytics.pro.bc.aN, com.umeng.analytics.pro.bc.aK, "w"});
        }
        if (i8 == 3) {
            return new hv();
        }
        if (i8 == 4) {
            return new hs();
        }
        if (i8 == 5) {
            return f17144a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f17145x;
        if (bcVar == null) {
            synchronized (hv.class) {
                try {
                    bcVar = f17145x;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17144a);
                        f17145x = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

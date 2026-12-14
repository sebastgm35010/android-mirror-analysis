package com.google.android.libraries.navigation.internal.aef;

import androidx.exifinterface.media.ExifInterface;

/* JADX INFO: loaded from: classes4.dex */
public final class ad extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {
    private static volatile com.google.android.libraries.navigation.internal.adh.dg I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ad f16291a;
    public int A;
    public int B;
    public boolean C;
    public int D;
    public int E;
    public com.google.android.libraries.navigation.internal.adh.bz F;
    public com.google.android.libraries.navigation.internal.abb.l G;
    public long H;
    private boolean J;
    private boolean L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f16292b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16293c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f16294d;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f16299i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f16301k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f16303m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public r f16305o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bq f16306p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f16307q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f16308r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f16309s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f16310t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public String f16311u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public String f16312v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public String f16313w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f16314x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public long f16315y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f16316z;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f16295e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f16296f = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f16297g = "";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f16298h = "";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f16300j = "";
    private String K = "";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f16302l = "";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f16304n = 1;

    static {
        ad adVar = new ad();
        f16291a = adVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ad.class, adVar);
    }

    private ad() {
        com.google.android.libraries.navigation.internal.adh.bj bjVar = com.google.android.libraries.navigation.internal.adh.bj.f15127a;
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
        this.f16306p = com.google.android.libraries.navigation.internal.adh.bj.f15127a;
        this.f16307q = "";
        this.f16309s = true;
        this.f16310t = true;
        this.f16311u = "";
        this.f16312v = "";
        this.f16313w = "";
        this.f16314x = "";
        this.F = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
    }

    public static /* synthetic */ void e(ad adVar) {
        adVar.f16292b |= 256;
        adVar.J = true;
    }

    public static /* synthetic */ void g(ad adVar) {
        adVar.f16292b |= 2048;
        adVar.f16299i = true;
    }

    public static /* synthetic */ void h(ad adVar) {
        adVar.f16292b |= 65536;
        adVar.K = "SYSTEM";
    }

    public static /* synthetic */ void i(ad adVar) {
        adVar.f16292b |= 134217728;
        adVar.L = false;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f16291a, "\u0001 \u0000\u0003\u0001M \u0000\u0002\u0000\u0001ဈ\u0000\u0004ဇ\b\u0005ဈ\n\u0006ဈ\u0002\u0007ဇ\u000b\bဈ\f\tဈ\u0004\nဇ\u000e\u0012ဈ\u0010\u0013ဈ\u0011\u0016᠌\u0015\u001bဈ\u0019\u001dဇ\u001b ဇ\u001f!ဇ &ဈ%'ဈ&(ဈ'/င,0င-3ဉ\u0016;'<ဇ\u0013=᠌9>᠌:@\u001aBဈ(Cဂ)D᠌*Fဉ=LဂBMဇ\u001c", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e", "J", com.umeng.analytics.pro.bc.aM, "f", com.umeng.analytics.pro.bc.aI, "j", "g", "k", "K", "l", "n", ab.f16285a, "q", "L", com.umeng.analytics.pro.bc.aH, com.umeng.analytics.pro.bc.aO, com.umeng.analytics.pro.bc.aN, com.umeng.analytics.pro.bc.aK, "w", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "B", "o", "p", "m", "D", o.f17641a, ExifInterface.LONGITUDE_EAST, m.f17562a, "F", "x", "y", com.umeng.analytics.pro.bc.aJ, fl.f16907a, "G", "H", "r"});
        }
        if (i8 == 3) {
            return new ad();
        }
        if (i8 == 4) {
            return new aa();
        }
        if (i8 == 5) {
            return f16291a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = I;
        if (bcVar == null) {
            synchronized (ad.class) {
                try {
                    bcVar = I;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f16291a);
                        I = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

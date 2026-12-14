package com.google.android.libraries.navigation.internal.aef;

/* JADX INFO: loaded from: classes4.dex */
public final class kd extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final kd f17365a;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f17366t;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17367b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f17369d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f17370e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f17373h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f17374i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f17375j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f17376k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f17377l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f17378m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f17379n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f17380o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f17381p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f17382q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f17383r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f17384s;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f17368c = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f17371f = 30;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f17372g = "";

    static {
        kd kdVar = new kd();
        f17365a = kdVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(kd.class, kdVar);
    }

    private kd() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
        this.f17373h = djVar;
        this.f17374i = djVar;
        this.f17375j = "";
        this.f17379n = "";
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f17365a, "\u0001\u0011\u0000\u0001\u0001\u0012\u0011\u0000\u0002\u0000\u0001ဇ\u0000\u0002᠌\u0001\u0003င\u0002\u0004င\u0003\u0005ဈ\u0004\u0006\u001b\u0007\u001b\bဈ\u0005\tင\u0006\nင\u0007\u000bဇ\b\fဈ\t\rဇ\n\u000eဇ\u000b\u000fဇ\f\u0010ဇ\r\u0012ဂ\u000f", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", jz.f17356a, "e", "f", "g", com.umeng.analytics.pro.bc.aM, jx.class, com.umeng.analytics.pro.bc.aI, kc.class, "j", "k", "l", "m", "n", "o", "p", "q", "r", com.umeng.analytics.pro.bc.aH});
        }
        if (i8 == 3) {
            return new kd();
        }
        if (i8 == 4) {
            return new jy();
        }
        if (i8 == 5) {
            return f17365a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f17366t;
        if (bcVar == null) {
            synchronized (kd.class) {
                try {
                    bcVar = f17366t;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17365a);
                        f17366t = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class ao extends com.google.android.libraries.navigation.internal.adh.be implements com.google.android.libraries.navigation.internal.adh.bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ao f11484a;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f11485n;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11486b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public gi f11487c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f11488d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f11489e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11490f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f11491g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f11492h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f11495k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f11496l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public fq f11497m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private byte f11498o = 2;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f11493i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f11494j = -1;

    static {
        ao aoVar = new ao();
        f11484a = aoVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ao.class, aoVar);
    }

    private ao() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f11498o);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f11484a, "\u0001\u000b\u0000\u0001\u0001\u000f\u000b\u0000\u0000\u0002\u0001ᐉ\u0000\u0002ဇ\u0002\u0003င\u0007\u0004င\t\u0005ဆ\n\u0007ဇ\u0001\bဂ\b\u000bင\u0005\fင\u0006\r᠌\u0003\u000fᐉ\f", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "e", com.umeng.analytics.pro.bc.aI, "k", "l", "d", "j", "g", com.umeng.analytics.pro.bc.aM, "f", cy.f11751a, "m"});
        }
        if (i8 == 3) {
            return new ao();
        }
        if (i8 == 4) {
            return new an();
        }
        if (i8 == 5) {
            return f11484a;
        }
        if (i8 != 6) {
            this.f11498o = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f11485n;
        if (bcVar == null) {
            synchronized (ao.class) {
                try {
                    bcVar = f11485n;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11484a);
                        f11485n = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

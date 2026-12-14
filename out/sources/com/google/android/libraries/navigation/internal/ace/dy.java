package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class dy extends com.google.android.libraries.navigation.internal.adh.be implements com.google.android.libraries.navigation.internal.adh.bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final dy f11828a;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f11829k;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11830b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11831c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public dt f11832d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public dt f11833e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f11835g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ed f11837i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f11838j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private byte f11839l = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f11834f = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f11836h = com.google.android.libraries.navigation.internal.adh.dj.f15216a;

    static {
        dy dyVar = new dy();
        f11828a = dyVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(dy.class, dyVar);
    }

    private dy() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f11839l);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f11828a, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0001\u0003\u0001င\u0000\u0002ᐉ\u0001\u0003ᐉ\u0002\u0004ဂ\u0003\u0005င\u0005\u0006\u001b\u0007ᐉ\u0006\bင\u0007", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e", "f", "g", com.umeng.analytics.pro.bc.aM, u.class, com.umeng.analytics.pro.bc.aI, "j"});
        }
        if (i8 == 3) {
            return new dy();
        }
        if (i8 == 4) {
            return new dx();
        }
        if (i8 == 5) {
            return f11828a;
        }
        if (i8 != 6) {
            this.f11839l = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f11829k;
        if (bcVar == null) {
            synchronized (dy.class) {
                try {
                    bcVar = f11829k;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11828a);
                        f11829k = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

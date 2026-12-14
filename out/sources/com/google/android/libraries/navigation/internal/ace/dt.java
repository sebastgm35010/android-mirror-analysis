package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class dt extends com.google.android.libraries.navigation.internal.adh.be implements com.google.android.libraries.navigation.internal.adh.bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final dt f11815a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f11816g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11817b;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private byte f11822h = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f11818c = com.google.android.libraries.navigation.internal.adh.dj.f15216a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11819d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f11820e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11821f = 1;

    static {
        dt dtVar = new dt();
        f11815a = dtVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(dt.class, dtVar);
    }

    private dt() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f11822h);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f11815a, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0001\u0001Л\u0002င\u0000\u0003ဂ\u0001\u0004᠌\u0002", new Object[]{"b", com.umeng.analytics.pro.bc.aL, dp.class, "d", "e", "f", dr.f11810a});
        }
        if (i8 == 3) {
            return new dt();
        }
        if (i8 == 4) {
            return new dq();
        }
        if (i8 == 5) {
            return f11815a;
        }
        if (i8 != 6) {
            this.f11822h = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f11816g;
        if (bcVar == null) {
            synchronized (dt.class) {
                try {
                    bcVar = f11816g;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11815a);
                        f11816g = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }

    public final void c() {
        com.google.android.libraries.navigation.internal.adh.bz bzVar = this.f11818c;
        if (bzVar.c()) {
            return;
        }
        this.f11818c = com.google.android.libraries.navigation.internal.adh.bi.y(bzVar);
    }
}

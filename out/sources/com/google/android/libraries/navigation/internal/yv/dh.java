package com.google.android.libraries.navigation.internal.yv;

/* JADX INFO: loaded from: classes4.dex */
public final class dh extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final dh f41692a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f41693f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f41694b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public er f41695c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f41697e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte f41698g = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f41696d = com.google.android.libraries.navigation.internal.adh.dj.f15216a;

    static {
        dh dhVar = new dh();
        f41692a = dhVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(dh.class, dhVar);
    }

    private dh() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f41698g);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f41692a, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0001\u0001ဉ\u0000\u0002Л\u0003င\u0001", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", da.class, "e"});
        }
        if (i8 == 3) {
            return new dh();
        }
        if (i8 == 4) {
            return new cs();
        }
        if (i8 == 5) {
            return f41692a;
        }
        if (i8 != 6) {
            this.f41698g = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f41693f;
        if (bcVar == null) {
            synchronized (dh.class) {
                try {
                    bcVar = f41693f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f41692a);
                        f41693f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }

    public final void b() {
        com.google.android.libraries.navigation.internal.adh.bz bzVar = this.f41696d;
        if (bzVar.c()) {
            return;
        }
        this.f41696d = com.google.android.libraries.navigation.internal.adh.bi.y(bzVar);
    }
}

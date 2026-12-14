package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class cm extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final cm f13573a;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f13574m;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13575b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.zp.d f13576c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f13577d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.zp.d f13578e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public cb f13579f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.zp.d f13580g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.zp.r f13582i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f13583j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f13584k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f13585l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private byte f13586n = 2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.x f13581h = com.google.android.libraries.navigation.internal.adh.x.f15339b;

    static {
        cm cmVar = new cm();
        f13573a = cmVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(cm.class, cmVar);
    }

    private cm() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
        this.f13583j = djVar;
        this.f13584k = djVar;
        this.f13585l = djVar;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f13586n);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f13573a, "\u0001\n\u0000\u0001\u0001\r\n\u0000\u0003\u0003\u0001ဉ\u0000\u0003᠌\u0002\u0004ဉ\u0003\u0005ဉ\u0004\u0006ဉ\u0005\u0007ည\u0006\bဉ\u0007\nЛ\u000bЛ\rЛ", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", Cif.f14150a, "e", "f", "g", com.umeng.analytics.pro.bc.aM, com.umeng.analytics.pro.bc.aI, "j", cj.class, "k", cj.class, "l", cl.class});
        }
        if (i8 == 3) {
            return new cm();
        }
        if (i8 == 4) {
            return new bz();
        }
        if (i8 == 5) {
            return f13573a;
        }
        if (i8 != 6) {
            this.f13586n = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f13574m;
        if (bcVar == null) {
            synchronized (cm.class) {
                try {
                    bcVar = f13574m;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13573a);
                        f13574m = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

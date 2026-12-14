package com.google.android.libraries.navigation.internal.yu;

/* JADX INFO: loaded from: classes4.dex */
public final class em extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final em f41323a;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f41324k;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f41325b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f41326c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.yw.al f41327d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public eo f41329f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.ys.cb f41330g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f41331h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f41332i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.ys.bk f41333j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private byte f41334l = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f41328e = "";

    static {
        em emVar = new em();
        f41323a = emVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(em.class, emVar);
    }

    private em() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f41334l);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f41323a, "\u0001\u0006\u0000\u0001\u0002\u0010\u0006\u0000\u0000\u0003\u0002ᐉ\u0006\u0003ဈ\u0004\u0004ᐉ\u0005\u0006᠌\u0001\bဉ\u0003\u0010ᐉ\t", new Object[]{"b", "g", "e", "f", com.umeng.analytics.pro.bc.aL, com.google.android.libraries.navigation.internal.yw.an.f42020a, "d", "j"});
        }
        if (i8 == 3) {
            return new em();
        }
        if (i8 == 4) {
            return new el();
        }
        if (i8 == 5) {
            return f41323a;
        }
        if (i8 != 6) {
            this.f41334l = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f41324k;
        if (bcVar == null) {
            synchronized (em.class) {
                try {
                    bcVar = f41324k;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f41323a);
                        f41324k = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

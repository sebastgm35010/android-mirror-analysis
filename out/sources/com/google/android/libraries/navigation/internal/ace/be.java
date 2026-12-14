package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class be extends com.google.android.libraries.navigation.internal.adh.be implements com.google.android.libraries.navigation.internal.adh.bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final be f11554a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f11555g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11556b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11557c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public fg f11558d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public aq f11559e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ef f11560f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private cl f11561h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private byte f11562i = 2;

    static {
        be beVar = new be();
        f11554a = beVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(be.class, beVar);
    }

    private be() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f11562i);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f11554a, "\u0001\u0005\u0000\u0001\u0001\f\u0005\u0000\u0000\u0004\u0001᠌\u0000\u0004ᐉ\u0002\u0005ᐉ\u0003\u0007ᐉ\u0005\fᐉ\b", new Object[]{"b", com.umeng.analytics.pro.bc.aL, jm.f12435a, "d", "e", "f", com.umeng.analytics.pro.bc.aM});
        }
        if (i8 == 3) {
            return new be();
        }
        if (i8 == 4) {
            return new bd();
        }
        if (i8 == 5) {
            return f11554a;
        }
        if (i8 != 6) {
            this.f11562i = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f11555g;
        if (bcVar == null) {
            synchronized (be.class) {
                try {
                    bcVar = f11555g;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11554a);
                        f11555g = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

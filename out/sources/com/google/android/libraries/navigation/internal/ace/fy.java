package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class fy extends com.google.android.libraries.navigation.internal.adh.be implements com.google.android.libraries.navigation.internal.adh.bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final fy f12099a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f12100f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f12101b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f12102c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f12103d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ie f12104e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f12105g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private byte f12106h = 2;

    static {
        fy fyVar = new fy();
        f12099a = fyVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(fy.class, fyVar);
    }

    private fy() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
        this.f12102c = djVar;
        this.f12103d = djVar;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f12106h);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f12099a, "\u0001\u0004\u0000\u0001\u0001\u0006\u0004\u0000\u0002\u0002\u0001စ\u0000\u0002Л\u0005Л\u0006ဉ\u0003", new Object[]{"g", "b", com.umeng.analytics.pro.bc.aL, db.class, "d", fx.class, "e"});
        }
        if (i8 == 3) {
            return new fy();
        }
        if (i8 == 4) {
            return new fv();
        }
        if (i8 == 5) {
            return f12099a;
        }
        if (i8 != 6) {
            this.f12106h = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f12100f;
        if (bcVar == null) {
            synchronized (fy.class) {
                try {
                    bcVar = f12100f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12099a);
                        f12100f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

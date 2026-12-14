package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class kf extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final kf f9218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9219b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9220c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f9221d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f9222e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f9223f = 2;

    static {
        kf kfVar = new kf();
        f9218a = kfVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(kf.class, kfVar);
    }

    private kf() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f9223f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9218a, "\u0001\u0002\u0000\u0001\u0003\u0004\u0002\u0000\u0000\u0001\u0003ᐉ\u0001\u0004ဉ\u0003", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new kf();
        }
        if (i8 == 4) {
            return new ke();
        }
        if (i8 == 5) {
            return f9218a;
        }
        if (i8 != 6) {
            this.f9223f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9219b;
        if (bcVar == null) {
            synchronized (kf.class) {
                try {
                    bcVar = f9219b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9218a);
                        f9219b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

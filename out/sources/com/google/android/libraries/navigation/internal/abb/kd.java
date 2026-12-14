package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class kd extends com.google.android.libraries.navigation.internal.adh.be implements com.google.android.libraries.navigation.internal.adh.bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final kd f9212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9213b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9214c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f9215d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f9216e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f9217f = 2;

    static {
        kd kdVar = new kd();
        f9212a = kdVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(kd.class, kdVar);
    }

    private kd() {
        com.google.android.libraries.navigation.internal.adh.x xVar = com.google.android.libraries.navigation.internal.adh.x.f15339b;
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f9217f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9212a, "\u0001\u0002\u0000\u0001\u0001\u0007\u0002\u0000\u0000\u0001\u0001ᐉ\u0000\u0007ဉ\n", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new kd();
        }
        if (i8 == 4) {
            return new kc();
        }
        if (i8 == 5) {
            return f9212a;
        }
        if (i8 != 6) {
            this.f9217f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9213b;
        if (bcVar == null) {
            synchronized (kd.class) {
                try {
                    bcVar = f9213b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9212a);
                        f9213b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class kh extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final kh f9224a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9225b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9226c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f9227d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f9228e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f9229f = 2;

    static {
        kh khVar = new kh();
        f9224a = khVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(kh.class, khVar);
    }

    private kh() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f9229f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9224a, "\u0001\u0002\u0000\u0001\u0003\u0005\u0002\u0000\u0000\u0001\u0003ᐉ\u0000\u0005ဉ\u0002", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new kh();
        }
        if (i8 == 4) {
            return new kg();
        }
        if (i8 == 5) {
            return f9224a;
        }
        if (i8 != 6) {
            this.f9229f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9225b;
        if (bcVar == null) {
            synchronized (kh.class) {
                try {
                    bcVar = f9225b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9224a);
                        f9225b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class kd extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final kd f14330a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f14331c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.zp.d f14332b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f14333d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f14334e = 2;

    static {
        kd kdVar = new kd();
        f14330a = kdVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(kd.class, kdVar);
    }

    private kd() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f14334e);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f14330a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"d", "b"});
        }
        if (i8 == 3) {
            return new kd();
        }
        if (i8 == 4) {
            return new kc();
        }
        if (i8 == 5) {
            return f14330a;
        }
        if (i8 != 6) {
            this.f14334e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f14331c;
        if (bcVar == null) {
            synchronized (kd.class) {
                try {
                    bcVar = f14331c;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f14330a);
                        f14331c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

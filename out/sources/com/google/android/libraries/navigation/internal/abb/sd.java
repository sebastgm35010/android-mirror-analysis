package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class sd extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final sd f9838a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9839b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9840c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private nx f9841d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f9842e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f9843f = 2;

    static {
        sd sdVar = new sd();
        f9838a = sdVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(sd.class, sdVar);
    }

    private sd() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f9843f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9838a, "\u0001\u0002\u0000\u0001\u0003\u0005\u0002\u0000\u0000\u0001\u0003ဉ\u0001\u0005ᐉ\u0002", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new sd();
        }
        if (i8 == 4) {
            return new sc();
        }
        if (i8 == 5) {
            return f9838a;
        }
        if (i8 != 6) {
            this.f9843f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9839b;
        if (bcVar == null) {
            synchronized (sd.class) {
                try {
                    bcVar = f9839b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9838a);
                        f9839b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

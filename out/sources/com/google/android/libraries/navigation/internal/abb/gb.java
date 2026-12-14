package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class gb extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final gb f8903a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f8904b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8905c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f8906d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f8907e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f8908f = 2;

    static {
        gb gbVar = new gb();
        f8903a = gbVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(gb.class, gbVar);
    }

    private gb() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f8908f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f8903a, "\u0001\u0002\u0000\u0001\u0002\u0003\u0002\u0000\u0000\u0001\u0002ᐉ\u0000\u0003ဉ\u0001", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new gb();
        }
        if (i8 == 4) {
            return new ga();
        }
        if (i8 == 5) {
            return f8903a;
        }
        if (i8 != 6) {
            this.f8908f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f8904b;
        if (bcVar == null) {
            synchronized (gb.class) {
                try {
                    bcVar = f8904b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f8903a);
                        f8904b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

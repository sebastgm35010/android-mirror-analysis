package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class hd extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final hd f8987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f8988b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8989c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f8990d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f8991e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f8992f = 2;

    static {
        hd hdVar = new hd();
        f8987a = hdVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(hd.class, hdVar);
    }

    private hd() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f8992f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f8987a, "\u0001\u0002\u0000\u0001\u0003\u0006\u0002\u0000\u0000\u0001\u0003ᐉ\u0004\u0006ဉ\u0005", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new hd();
        }
        if (i8 == 4) {
            return new hc();
        }
        if (i8 == 5) {
            return f8987a;
        }
        if (i8 != 6) {
            this.f8992f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f8988b;
        if (bcVar == null) {
            synchronized (hd.class) {
                try {
                    bcVar = f8988b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f8987a);
                        f8988b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class eb extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final eb f8753a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f8754b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8755c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f8756d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f8757e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f8758f = 2;

    static {
        eb ebVar = new eb();
        f8753a = ebVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(eb.class, ebVar);
    }

    private eb() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f8758f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f8753a, "\u0001\u0002\u0000\u0001\u0002\u0003\u0002\u0000\u0000\u0001\u0002ᐉ\u0000\u0003ဉ\u0001", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new eb();
        }
        if (i8 == 4) {
            return new ea();
        }
        if (i8 == 5) {
            return f8753a;
        }
        if (i8 != 6) {
            this.f8758f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f8754b;
        if (bcVar == null) {
            synchronized (eb.class) {
                try {
                    bcVar = f8754b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f8753a);
                        f8754b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

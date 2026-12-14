package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class hj extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final hj f9005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9006b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9007c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f9008d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f9009e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f9010f = 2;

    static {
        hj hjVar = new hj();
        f9005a = hjVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(hj.class, hjVar);
    }

    private hj() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f9010f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9005a, "\u0001\u0002\u0000\u0001\u0004\u0006\u0002\u0000\u0000\u0001\u0004ဉ\u0005\u0006ᐉ\u0004", new Object[]{com.umeng.analytics.pro.bc.aL, "e", "d"});
        }
        if (i8 == 3) {
            return new hj();
        }
        if (i8 == 4) {
            return new hi();
        }
        if (i8 == 5) {
            return f9005a;
        }
        if (i8 != 6) {
            this.f9010f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9006b;
        if (bcVar == null) {
            synchronized (hj.class) {
                try {
                    bcVar = f9006b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9005a);
                        f9006b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class dp extends com.google.android.libraries.navigation.internal.adh.be implements com.google.android.libraries.navigation.internal.adh.bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final dp f8719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f8720b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8721c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f8722d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f8723e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f8724f = 2;

    static {
        dp dpVar = new dp();
        f8719a = dpVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(dp.class, dpVar);
    }

    private dp() {
        com.google.android.libraries.navigation.internal.adh.bj bjVar = com.google.android.libraries.navigation.internal.adh.bj.f15127a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f8724f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f8719a, "\u0001\u0002\u0000\u0001\u0005\b\u0002\u0000\u0000\u0001\u0005ဉ\f\bᐉ\u000b", new Object[]{com.umeng.analytics.pro.bc.aL, "e", "d"});
        }
        if (i8 == 3) {
            return new dp();
        }
        if (i8 == 4) {
            return new Cdo();
        }
        if (i8 == 5) {
            return f8719a;
        }
        if (i8 != 6) {
            this.f8724f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f8720b;
        if (bcVar == null) {
            synchronized (dp.class) {
                try {
                    bcVar = f8720b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f8719a);
                        f8720b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

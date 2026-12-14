package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class iv extends com.google.android.libraries.navigation.internal.adh.be implements com.google.android.libraries.navigation.internal.adh.bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final iv f9113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9114b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9115c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f9116d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f9117e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f9118f = 2;

    static {
        iv ivVar = new iv();
        f9113a = ivVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(iv.class, ivVar);
    }

    private iv() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f9118f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9113a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0001\u0001ᐉ\u0000\u0002ဉ\u0001", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new iv();
        }
        if (i8 == 4) {
            return new iu();
        }
        if (i8 == 5) {
            return f9113a;
        }
        if (i8 != 6) {
            this.f9118f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9114b;
        if (bcVar == null) {
            synchronized (iv.class) {
                try {
                    bcVar = f9114b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9113a);
                        f9114b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class nb extends com.google.android.libraries.navigation.internal.adh.be implements com.google.android.libraries.navigation.internal.adh.bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final nb f9454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9455b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9456c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f9457d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f9458e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f9459f = 2;

    static {
        nb nbVar = new nb();
        f9454a = nbVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(nb.class, nbVar);
    }

    private nb() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f9459f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9454a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0001\u0001ᐉ\u0000\u0002ဉ\u0001", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new nb();
        }
        if (i8 == 4) {
            return new na();
        }
        if (i8 == 5) {
            return f9454a;
        }
        if (i8 != 6) {
            this.f9459f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9455b;
        if (bcVar == null) {
            synchronized (nb.class) {
                try {
                    bcVar = f9455b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9454a);
                        f9455b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

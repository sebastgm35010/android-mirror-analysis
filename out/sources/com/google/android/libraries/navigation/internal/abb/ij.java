package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class ij extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ij f9080a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9081b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9082c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private nx f9083d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f9084e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f9085f = 2;

    static {
        ij ijVar = new ij();
        f9080a = ijVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ij.class, ijVar);
    }

    private ij() {
        com.google.android.libraries.navigation.internal.adh.x xVar = com.google.android.libraries.navigation.internal.adh.x.f15339b;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f9085f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9080a, "\u0001\u0002\u0000\u0001\u0003\u0005\u0002\u0000\u0000\u0001\u0003ဉ\u0005\u0005ᐉ\u0006", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new ij();
        }
        if (i8 == 4) {
            return new ii();
        }
        if (i8 == 5) {
            return f9080a;
        }
        if (i8 != 6) {
            this.f9085f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9081b;
        if (bcVar == null) {
            synchronized (ij.class) {
                try {
                    bcVar = f9081b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9080a);
                        f9081b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class gv extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final gv f8958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f8959b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8960c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f8961d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f8962e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f8963f = 2;

    static {
        gv gvVar = new gv();
        f8958a = gvVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(gv.class, gvVar);
    }

    private gv() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f8963f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f8958a, "\u0001\u0002\u0000\u0001\u0002\u0003\u0002\u0000\u0000\u0001\u0002ᐉ\u0000\u0003ဉ\u0001", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new gv();
        }
        if (i8 == 4) {
            return new gu();
        }
        if (i8 == 5) {
            return f8958a;
        }
        if (i8 != 6) {
            this.f8963f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f8959b;
        if (bcVar == null) {
            synchronized (gv.class) {
                try {
                    bcVar = f8959b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f8958a);
                        f8959b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class gd extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final gd f8909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f8910b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8911c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f8912d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f8913e = 2;

    static {
        gd gdVar = new gd();
        f8909a = gdVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(gd.class, gdVar);
    }

    private gd() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f8913e);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f8909a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001ᐉ\u0000", new Object[]{com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new gd();
        }
        if (i8 == 4) {
            return new gc();
        }
        if (i8 == 5) {
            return f8909a;
        }
        if (i8 != 6) {
            this.f8913e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f8910b;
        if (bcVar == null) {
            synchronized (gd.class) {
                try {
                    bcVar = f8910b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f8909a);
                        f8910b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

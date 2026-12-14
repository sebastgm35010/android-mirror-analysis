package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class lp extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final lp f9345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9346b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9347c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f9348d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f9349e = 2;

    static {
        lp lpVar = new lp();
        f9345a = lpVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(lp.class, lpVar);
    }

    private lp() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f9349e);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9345a, "\u0001\u0001\u0000\u0001\u0002\u0002\u0001\u0000\u0000\u0001\u0002ᐉ\u0001", new Object[]{com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new lp();
        }
        if (i8 == 4) {
            return new lo();
        }
        if (i8 == 5) {
            return f9345a;
        }
        if (i8 != 6) {
            this.f9349e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9346b;
        if (bcVar == null) {
            synchronized (lp.class) {
                try {
                    bcVar = f9346b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9345a);
                        f9346b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

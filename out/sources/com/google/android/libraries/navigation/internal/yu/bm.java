package com.google.android.libraries.navigation.internal.yu;

/* JADX INFO: loaded from: classes4.dex */
public final class bm extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bm f41078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f41079b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f41080c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.yw.d f41081d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f41082e = 2;

    static {
        bm bmVar = new bm();
        f41078a = bmVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bm.class, bmVar);
    }

    private bm() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f41082e);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f41078a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001ᐉ\u0000", new Object[]{com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new bm();
        }
        if (i8 == 4) {
            return new bl();
        }
        if (i8 == 5) {
            return f41078a;
        }
        if (i8 != 6) {
            this.f41082e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f41079b;
        if (bcVar == null) {
            synchronized (bm.class) {
                try {
                    bcVar = f41079b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f41078a);
                        f41079b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

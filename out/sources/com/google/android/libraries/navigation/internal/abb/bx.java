package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class bx extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bx f8592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f8593b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8594c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f8595d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f8596e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f8597f = 2;

    static {
        bx bxVar = new bx();
        f8592a = bxVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bx.class, bxVar);
    }

    private bx() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f8597f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f8592a, "\u0001\u0002\u0000\u0001\u0002\u0003\u0002\u0000\u0000\u0001\u0002ᐉ\u0002\u0003ဉ\u0003", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new bx();
        }
        if (i8 == 4) {
            return new bw();
        }
        if (i8 == 5) {
            return f8592a;
        }
        if (i8 != 6) {
            this.f8597f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f8593b;
        if (bcVar == null) {
            synchronized (bx.class) {
                try {
                    bcVar = f8593b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f8592a);
                        f8593b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

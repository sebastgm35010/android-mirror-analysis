package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class er extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final er f8796a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f8797b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8798c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private nx f8799d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f8800e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f8801f = 2;

    static {
        er erVar = new er();
        f8796a = erVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(er.class, erVar);
    }

    private er() {
        com.google.android.libraries.navigation.internal.adh.x xVar = com.google.android.libraries.navigation.internal.adh.x.f15339b;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f8801f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f8796a, "\u0001\u0002\u0000\u0001\u0001\u0006\u0002\u0000\u0000\u0001\u0001ဉ\u0000\u0006ᐉ\u0001", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new er();
        }
        if (i8 == 4) {
            return new eq();
        }
        if (i8 == 5) {
            return f8796a;
        }
        if (i8 != 6) {
            this.f8801f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f8797b;
        if (bcVar == null) {
            synchronized (er.class) {
                try {
                    bcVar = f8797b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f8796a);
                        f8797b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

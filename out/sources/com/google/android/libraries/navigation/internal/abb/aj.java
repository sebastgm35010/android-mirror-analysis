package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class aj extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final aj f8474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f8475b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8476c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f8477d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f8478e = 2;

    static {
        aj ajVar = new aj();
        f8474a = ajVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(aj.class, ajVar);
    }

    private aj() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f8478e);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f8474a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001ᐉ\u0000", new Object[]{com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new aj();
        }
        if (i8 == 4) {
            return new ai();
        }
        if (i8 == 5) {
            return f8474a;
        }
        if (i8 != 6) {
            this.f8478e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f8475b;
        if (bcVar == null) {
            synchronized (aj.class) {
                try {
                    bcVar = f8475b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f8474a);
                        f8475b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

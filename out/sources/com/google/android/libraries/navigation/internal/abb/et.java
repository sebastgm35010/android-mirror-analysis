package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class et extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final et f8802a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f8803b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8804c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f8805d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f8806e = 2;

    static {
        et etVar = new et();
        f8802a = etVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(et.class, etVar);
    }

    private et() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f8806e);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f8802a, "\u0001\u0001\u0000\u0001\u0005\u0005\u0001\u0000\u0000\u0001\u0005ᐉ\u0004", new Object[]{com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new et();
        }
        if (i8 == 4) {
            return new es();
        }
        if (i8 == 5) {
            return f8802a;
        }
        if (i8 != 6) {
            this.f8806e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f8803b;
        if (bcVar == null) {
            synchronized (et.class) {
                try {
                    bcVar = f8803b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f8802a);
                        f8803b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

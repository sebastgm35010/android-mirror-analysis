package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class p extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p f9600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9601b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9602c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f9603d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f9604e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f9605f = 2;

    static {
        p pVar = new p();
        f9600a = pVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(p.class, pVar);
    }

    private p() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f9605f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9600a, "\u0001\u0002\u0000\u0001\u0001\u0003\u0002\u0000\u0000\u0001\u0001ᐉ\u0000\u0003ဉ\u0002", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new p();
        }
        if (i8 == 4) {
            return new o();
        }
        if (i8 == 5) {
            return f9600a;
        }
        if (i8 != 6) {
            this.f9605f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9601b;
        if (bcVar == null) {
            synchronized (p.class) {
                try {
                    bcVar = f9601b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9600a);
                        f9601b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

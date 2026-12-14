package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class qt extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final qt f9729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9730b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9731c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f9732d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f9733e = 2;

    static {
        qt qtVar = new qt();
        f9729a = qtVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(qt.class, qtVar);
    }

    private qt() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f9733e);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9729a, "\u0001\u0001\u0000\u0001\u0004\u0004\u0001\u0000\u0000\u0001\u0004ᐉ\u0003", new Object[]{com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new qt();
        }
        if (i8 == 4) {
            return new qs();
        }
        if (i8 == 5) {
            return f9729a;
        }
        if (i8 != 6) {
            this.f9733e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9730b;
        if (bcVar == null) {
            synchronized (qt.class) {
                try {
                    bcVar = f9730b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9729a);
                        f9730b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

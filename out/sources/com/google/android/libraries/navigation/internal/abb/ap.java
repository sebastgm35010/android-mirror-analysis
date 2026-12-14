package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class ap extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ap f8491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f8492b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8493c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private nx f8494d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f8495e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f8496f = 2;

    static {
        ap apVar = new ap();
        f8491a = apVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ap.class, apVar);
    }

    private ap() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f8496f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f8491a, "\u0001\u0002\u0000\u0001\u0004\u0007\u0002\u0000\u0000\u0001\u0004ဉ\u0005\u0007ᐉ\u0006", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new ap();
        }
        if (i8 == 4) {
            return new ao();
        }
        if (i8 == 5) {
            return f8491a;
        }
        if (i8 != 6) {
            this.f8496f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f8492b;
        if (bcVar == null) {
            synchronized (ap.class) {
                try {
                    bcVar = f8492b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f8491a);
                        f8492b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class rf extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final rf f9769a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9770b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9771c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f9772d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f9773e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f9774f = 2;

    static {
        rf rfVar = new rf();
        f9769a = rfVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(rf.class, rfVar);
    }

    private rf() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f9774f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9769a, "\u0001\u0002\u0000\u0001\u0004\u0005\u0002\u0000\u0000\u0001\u0004ᐉ\u0004\u0005ဉ\u0005", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new rf();
        }
        if (i8 == 4) {
            return new re();
        }
        if (i8 == 5) {
            return f9769a;
        }
        if (i8 != 6) {
            this.f9774f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9770b;
        if (bcVar == null) {
            synchronized (rf.class) {
                try {
                    bcVar = f9770b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9769a);
                        f9770b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

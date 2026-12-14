package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class rv extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final rv f9814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9815b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9816c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private nx f9817d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f9818e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f9819f = 2;

    static {
        rv rvVar = new rv();
        f9814a = rvVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(rv.class, rvVar);
    }

    private rv() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f9819f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9814a, "\u0001\u0002\u0000\u0001\u0003\u0004\u0002\u0000\u0000\u0001\u0003ဉ\u0002\u0004ᐉ\u0003", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new rv();
        }
        if (i8 == 4) {
            return new ru();
        }
        if (i8 == 5) {
            return f9814a;
        }
        if (i8 != 6) {
            this.f9819f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9815b;
        if (bcVar == null) {
            synchronized (rv.class) {
                try {
                    bcVar = f9815b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9814a);
                        f9815b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class et extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final et f11951a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f11952d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11953b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11954c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f11955e;

    static {
        et etVar = new et();
        f11951a = etVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(et.class, etVar);
    }

    private et() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f11951a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001", new Object[]{"e", "b", com.umeng.analytics.pro.bc.aL});
        }
        if (i8 == 3) {
            return new et();
        }
        if (i8 == 4) {
            return new es();
        }
        if (i8 == 5) {
            return f11951a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f11952d;
        if (bcVar == null) {
            synchronized (et.class) {
                try {
                    bcVar = f11952d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11951a);
                        f11952d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

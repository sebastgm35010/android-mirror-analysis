package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class bo extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bo f11614a;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f11615i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11616b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11617c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11618d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11619e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11620f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f11621g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f11622h;

    static {
        bo boVar = new bo();
        f11614a = boVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bo.class, boVar);
    }

    private bo() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f11614a, "\u0001\u0006\u0000\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0006င\u0005\u0007င\u0006", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e", "f", "g", com.umeng.analytics.pro.bc.aM});
        }
        if (i8 == 3) {
            return new bo();
        }
        if (i8 == 4) {
            return new bn();
        }
        if (i8 == 5) {
            return f11614a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f11615i;
        if (bcVar == null) {
            synchronized (bo.class) {
                try {
                    bcVar = f11615i;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11614a);
                        f11615i = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

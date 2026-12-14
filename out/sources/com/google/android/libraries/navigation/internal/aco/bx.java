package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class bx extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bx f13518a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f13519d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13520b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13521c;

    static {
        bx bxVar = new bx();
        f13518a = bxVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bx.class, bxVar);
    }

    private bx() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f13518a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"b", com.umeng.analytics.pro.bc.aL, bv.f13496a});
        }
        if (i8 == 3) {
            return new bx();
        }
        if (i8 == 4) {
            return new bu();
        }
        if (i8 == 5) {
            return f13518a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f13519d;
        if (bcVar == null) {
            synchronized (bx.class) {
                try {
                    bcVar = f13519d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13518a);
                        f13519d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

package com.google.android.libraries.navigation.internal.yu;

/* JADX INFO: loaded from: classes4.dex */
public final class m extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f41402a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f41403d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f41404b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f41405c;

    static {
        m mVar = new m();
        f41402a = mVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(m.class, mVar);
    }

    private m() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f41402a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"b", com.umeng.analytics.pro.bc.aL, k.f41393a});
        }
        if (i8 == 3) {
            return new m();
        }
        if (i8 == 4) {
            return new j();
        }
        if (i8 == 5) {
            return f41402a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f41403d;
        if (bcVar == null) {
            synchronized (m.class) {
                try {
                    bcVar = f41403d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f41402a);
                        f41403d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

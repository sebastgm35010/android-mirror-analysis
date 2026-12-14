package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class fy extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final fy f13912a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f13913d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13914b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.x f13915c = com.google.android.libraries.navigation.internal.adh.x.f15339b;

    static {
        fy fyVar = new fy();
        f13912a = fyVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(fy.class, fyVar);
    }

    private fy() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f13912a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ည\u0000", new Object[]{"b", com.umeng.analytics.pro.bc.aL});
        }
        if (i8 == 3) {
            return new fy();
        }
        if (i8 == 4) {
            return new fx();
        }
        if (i8 == 5) {
            return f13912a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f13913d;
        if (bcVar == null) {
            synchronized (fy.class) {
                try {
                    bcVar = f13913d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13912a);
                        f13913d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class dv extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final dv f11823a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f11824d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11825b = 9;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11826c = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f11827e;

    static {
        dv dvVar = new dv();
        f11823a = dvVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(dv.class, dvVar);
    }

    private dv() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f11823a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"e", "b", eb.f11847a, com.umeng.analytics.pro.bc.aL, dr.f11810a});
        }
        if (i8 == 3) {
            return new dv();
        }
        if (i8 == 4) {
            return new du();
        }
        if (i8 == 5) {
            return f11823a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f11824d;
        if (bcVar == null) {
            synchronized (dv.class) {
                try {
                    bcVar = f11824d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11823a);
                        f11824d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

package com.google.android.libraries.navigation.internal.abd;

/* JADX INFO: loaded from: classes4.dex */
public final class du extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final du f10212a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f10213d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10214b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10215c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f10216e;

    static {
        du duVar = new du();
        f10212a = duVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(du.class, duVar);
    }

    private du() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f10212a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001", new Object[]{"e", "b", com.google.android.libraries.navigation.internal.aco.dl.f13650a, com.umeng.analytics.pro.bc.aL});
        }
        if (i8 == 3) {
            return new du();
        }
        if (i8 == 4) {
            return new dt();
        }
        if (i8 == 5) {
            return f10212a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f10213d;
        if (bcVar == null) {
            synchronized (du.class) {
                try {
                    bcVar = f10213d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10212a);
                        f10213d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

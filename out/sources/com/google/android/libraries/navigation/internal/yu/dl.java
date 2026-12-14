package com.google.android.libraries.navigation.internal.yu;

/* JADX INFO: loaded from: classes4.dex */
public final class dl extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final dl f41257a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f41258d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f41259b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f41260c;

    static {
        dl dlVar = new dl();
        f41257a = dlVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(dl.class, dlVar);
    }

    private dl() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f41257a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001င\u0000", new Object[]{"b", com.umeng.analytics.pro.bc.aL});
        }
        if (i8 == 3) {
            return new dl();
        }
        if (i8 == 4) {
            return new dk();
        }
        if (i8 == 5) {
            return f41257a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f41258d;
        if (bcVar == null) {
            synchronized (dl.class) {
                try {
                    bcVar = f41258d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f41257a);
                        f41258d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

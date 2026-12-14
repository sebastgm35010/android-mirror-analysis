package com.google.android.libraries.navigation.internal.yv;

/* JADX INFO: loaded from: classes4.dex */
public final class cp extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final cp f41627a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f41628d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f41629b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.yu.bc f41630c;

    static {
        cp cpVar = new cp();
        f41627a = cpVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(cp.class, cpVar);
    }

    private cp() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f41627a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"b", com.umeng.analytics.pro.bc.aL});
        }
        if (i8 == 3) {
            return new cp();
        }
        if (i8 == 4) {
            return new co();
        }
        if (i8 == 5) {
            return f41627a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f41628d;
        if (bcVar == null) {
            synchronized (cp.class) {
                try {
                    bcVar = f41628d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f41627a);
                        f41628d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

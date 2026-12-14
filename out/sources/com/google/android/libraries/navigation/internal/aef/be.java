package com.google.android.libraries.navigation.internal.aef;

/* JADX INFO: loaded from: classes4.dex */
public final class be extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final be f16462a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f16463e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f16464b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16465c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f16466d = 2;

    static {
        be beVar = new be();
        f16462a = beVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(be.class, beVar);
    }

    private be() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f16462a, "\u0001\u0002\u0000\u0001\u0002\u0003\u0002\u0000\u0000\u0000\u0002င\u0001\u0003င\u0002", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new be();
        }
        if (i8 == 4) {
            return new bd();
        }
        if (i8 == 5) {
            return f16462a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f16463e;
        if (bcVar == null) {
            synchronized (be.class) {
                try {
                    bcVar = f16463e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f16462a);
                        f16463e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

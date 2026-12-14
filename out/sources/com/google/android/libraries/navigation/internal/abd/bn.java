package com.google.android.libraries.navigation.internal.abd;

/* JADX INFO: loaded from: classes4.dex */
public final class bn extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bn f10021a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f10022d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10023b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10024c;

    static {
        bn bnVar = new bn();
        f10021a = bnVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bn.class, bnVar);
    }

    private bn() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f10021a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဆ\u0000", new Object[]{"b", com.umeng.analytics.pro.bc.aL});
        }
        if (i8 == 3) {
            return new bn();
        }
        if (i8 == 4) {
            return new bm();
        }
        if (i8 == 5) {
            return f10021a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f10022d;
        if (bcVar == null) {
            synchronized (bn.class) {
                try {
                    bcVar = f10022d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10021a);
                        f10022d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

package com.google.android.libraries.navigation.internal.abd;

/* JADX INFO: loaded from: classes4.dex */
public final class bj extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bj f10012a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f10013d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f10014b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f10015c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f10016e;

    static {
        bj bjVar = new bj();
        f10012a = bjVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bj.class, bjVar);
    }

    private bj() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f10012a, "\u0001\u0002\u0000\u0001\u0006\u0007\u0002\u0000\u0000\u0000\u0006ဇ\u0002\u0007ဇ\u0003", new Object[]{"e", "b", com.umeng.analytics.pro.bc.aL});
        }
        if (i8 == 3) {
            return new bj();
        }
        if (i8 == 4) {
            return new bi();
        }
        if (i8 == 5) {
            return f10012a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f10013d;
        if (bcVar == null) {
            synchronized (bj.class) {
                try {
                    bcVar = f10013d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10012a);
                        f10013d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

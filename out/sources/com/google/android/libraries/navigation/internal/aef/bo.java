package com.google.android.libraries.navigation.internal.aef;

/* JADX INFO: loaded from: classes4.dex */
public final class bo extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bo f16490a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f16491d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f16492b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16493c = 5;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f16494e;

    static {
        bo boVar = new bo();
        f16490a = boVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bo.class, boVar);
    }

    private bo() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f16490a, "\u0001\u0002\u0000\u0001\u0002\u0003\u0002\u0000\u0000\u0000\u0002ဇ\u0001\u0003င\u0002", new Object[]{"e", "b", com.umeng.analytics.pro.bc.aL});
        }
        if (i8 == 3) {
            return new bo();
        }
        if (i8 == 4) {
            return new bn();
        }
        if (i8 == 5) {
            return f16490a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f16491d;
        if (bcVar == null) {
            synchronized (bo.class) {
                try {
                    bcVar = f16491d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f16490a);
                        f16491d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

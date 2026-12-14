package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class bo extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bo f13476a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f13477e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13478b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13479c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f13480d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.z f13481f;

    static {
        bo boVar = new bo();
        f13476a = boVar;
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
            return new com.google.android.libraries.navigation.internal.adh.dk(f13476a, "\u0001\u0003\u0000\u0001\u0001\u0004\u0003\u0000\u0000\u0000\u0001ဉ\u0001\u0003င\u0003\u0004င\u0005", new Object[]{"b", "f", com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new bo();
        }
        if (i8 == 4) {
            return new bn();
        }
        if (i8 == 5) {
            return f13476a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f13477e;
        if (bcVar == null) {
            synchronized (bo.class) {
                try {
                    bcVar = f13477e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13476a);
                        f13477e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

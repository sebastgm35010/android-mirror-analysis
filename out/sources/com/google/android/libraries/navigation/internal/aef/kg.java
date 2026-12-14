package com.google.android.libraries.navigation.internal.aef;

/* JADX INFO: loaded from: classes4.dex */
public final class kg extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.adh.br f17385a = new ke();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final kg f17386b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f17387f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f17388c = 2592000;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bq f17389d = com.google.android.libraries.navigation.internal.adh.bj.f15127a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f17390e = com.google.android.libraries.navigation.internal.adh.dj.f15216a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f17391g;

    static {
        kg kgVar = new kg();
        f17386b = kgVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(kg.class, kgVar);
    }

    private kg() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f17386b, "\u0001\u0003\u0000\u0001\u0001\u0004\u0003\u0000\u0002\u0000\u0001င\u0000\u0003\u001b\u0004ࠞ", new Object[]{"g", com.umeng.analytics.pro.bc.aL, "e", ai.class, "d", com.google.android.libraries.navigation.internal.acg.am.f12606a});
        }
        if (i8 == 3) {
            return new kg();
        }
        if (i8 == 4) {
            return new kf();
        }
        if (i8 == 5) {
            return f17386b;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f17387f;
        if (bcVar == null) {
            synchronized (kg.class) {
                try {
                    bcVar = f17387f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17386b);
                        f17387f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

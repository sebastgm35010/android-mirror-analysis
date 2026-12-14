package com.google.android.libraries.navigation.internal.aef;

/* JADX INFO: loaded from: classes4.dex */
public final class ai extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.adh.br f16329a = new ag();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ai f16330b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f16331e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16332c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bq f16333d = com.google.android.libraries.navigation.internal.adh.bj.f15127a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f16334f;

    static {
        ai aiVar = new ai();
        f16330b = aiVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ai.class, aiVar);
    }

    private ai() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f16330b, "\u0001\u0002\u0000\u0001\u0001\u0003\u0002\u0000\u0001\u0000\u0001င\u0000\u0003ࠞ", new Object[]{"f", com.umeng.analytics.pro.bc.aL, "d", com.google.android.libraries.navigation.internal.acg.am.f12606a});
        }
        if (i8 == 3) {
            return new ai();
        }
        if (i8 == 4) {
            return new ah();
        }
        if (i8 == 5) {
            return f16330b;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f16331e;
        if (bcVar == null) {
            synchronized (ai.class) {
                try {
                    bcVar = f16331e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f16330b);
                        f16331e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

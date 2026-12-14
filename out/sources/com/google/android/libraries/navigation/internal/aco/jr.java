package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class jr extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final jr f14284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f14285b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.adh.cs f14286c = com.google.android.libraries.navigation.internal.adh.cs.f15184a;

    static {
        jr jrVar = new jr();
        f14284a = jrVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(jr.class, jrVar);
    }

    private jr() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f14284a, "\u0001\u0001\u0000\u0000\u0004\u0004\u0001\u0001\u0000\u0000\u00042", new Object[]{com.umeng.analytics.pro.bc.aL, jq.f14283a});
        }
        if (i8 == 3) {
            return new jr();
        }
        if (i8 == 4) {
            return new jn();
        }
        if (i8 == 5) {
            return f14284a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f14285b;
        if (bcVar == null) {
            synchronized (jr.class) {
                try {
                    bcVar = f14285b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f14284a);
                        f14285b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

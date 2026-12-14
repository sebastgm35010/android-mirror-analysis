package com.google.android.libraries.navigation.internal.abd;

/* JADX INFO: loaded from: classes4.dex */
public final class ax extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ax f9970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9971b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.adh.cs f9972c = com.google.android.libraries.navigation.internal.adh.cs.f15184a;

    static {
        ax axVar = new ax();
        f9970a = axVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ax.class, axVar);
    }

    private ax() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9970a, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{com.umeng.analytics.pro.bc.aL, aw.f9969a});
        }
        if (i8 == 3) {
            return new ax();
        }
        if (i8 == 4) {
            return new av();
        }
        if (i8 == 5) {
            return f9970a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9971b;
        if (bcVar == null) {
            synchronized (ax.class) {
                try {
                    bcVar = f9971b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9970a);
                        f9971b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

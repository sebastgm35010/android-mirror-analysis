package com.google.android.libraries.navigation.internal.abd;

/* JADX INFO: loaded from: classes4.dex */
public final class ek extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ek f10259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f10260b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.adh.cs f10261c = com.google.android.libraries.navigation.internal.adh.cs.f15184a;

    static {
        ek ekVar = new ek();
        f10259a = ekVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ek.class, ekVar);
    }

    private ek() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f10259a, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{com.umeng.analytics.pro.bc.aL, ej.f10258a});
        }
        if (i8 == 3) {
            return new ek();
        }
        if (i8 == 4) {
            return new ei();
        }
        if (i8 == 5) {
            return f10259a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f10260b;
        if (bcVar == null) {
            synchronized (ek.class) {
                try {
                    bcVar = f10260b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10259a);
                        f10260b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

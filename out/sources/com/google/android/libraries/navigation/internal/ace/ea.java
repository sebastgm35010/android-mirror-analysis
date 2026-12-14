package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class ea extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ea f11840a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f11841g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11842b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11843c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11844d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11845e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11846f;

    static {
        ea eaVar = new ea();
        f11840a = eaVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ea.class, eaVar);
    }

    private ea() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f11840a, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e", "f"});
        }
        if (i8 == 3) {
            return new ea();
        }
        if (i8 == 4) {
            return new dz();
        }
        if (i8 == 5) {
            return f11840a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f11841g;
        if (bcVar == null) {
            synchronized (ea.class) {
                try {
                    bcVar = f11841g;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11840a);
                        f11841g = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

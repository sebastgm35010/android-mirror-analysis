package com.google.android.libraries.navigation.internal.yv;

/* JADX INFO: loaded from: classes4.dex */
public final class bp extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bp f41555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f41556b;

    static {
        bp bpVar = new bp();
        f41555a = bpVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bp.class, bpVar);
    }

    private bp() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f41555a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new bp();
        }
        if (i8 == 4) {
            return new bo();
        }
        if (i8 == 5) {
            return f41555a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f41556b;
        if (bcVar == null) {
            synchronized (bp.class) {
                try {
                    bcVar = f41556b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f41555a);
                        f41556b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

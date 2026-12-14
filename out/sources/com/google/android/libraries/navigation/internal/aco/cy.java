package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class cy extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final cy f13597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f13598b;

    static {
        cy cyVar = new cy();
        f13597a = cyVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(cy.class, cyVar);
    }

    private cy() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f13597a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new cy();
        }
        if (i8 == 4) {
            return new cx();
        }
        if (i8 == 5) {
            return f13597a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f13598b;
        if (bcVar == null) {
            synchronized (cy.class) {
                try {
                    bcVar = f13598b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13597a);
                        f13598b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

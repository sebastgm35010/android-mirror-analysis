package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class ib extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ib f14133a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f14134b;

    static {
        ib ibVar = new ib();
        f14133a = ibVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ib.class, ibVar);
    }

    private ib() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f14133a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new ib();
        }
        if (i8 == 4) {
            return new ia();
        }
        if (i8 == 5) {
            return f14133a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f14134b;
        if (bcVar == null) {
            synchronized (ib.class) {
                try {
                    bcVar = f14134b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f14133a);
                        f14134b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

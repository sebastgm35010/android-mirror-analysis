package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class gq extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final gq f12167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f12168b;

    static {
        gq gqVar = new gq();
        f12167a = gqVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(gq.class, gqVar);
    }

    private gq() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f12167a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new gq();
        }
        if (i8 == 4) {
            return new gp();
        }
        if (i8 == 5) {
            return f12167a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f12168b;
        if (bcVar == null) {
            synchronized (gq.class) {
                try {
                    bcVar = f12168b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12167a);
                        f12168b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

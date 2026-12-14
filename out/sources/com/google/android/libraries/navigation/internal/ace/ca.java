package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class ca extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ca f11654a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f11655b;

    static {
        ca caVar = new ca();
        f11654a = caVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ca.class, caVar);
    }

    private ca() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f11654a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new ca();
        }
        if (i8 == 4) {
            return new bz();
        }
        if (i8 == 5) {
            return f11654a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f11655b;
        if (bcVar == null) {
            synchronized (ca.class) {
                try {
                    bcVar = f11655b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11654a);
                        f11655b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

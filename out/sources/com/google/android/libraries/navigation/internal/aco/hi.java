package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class hi extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final hi f14046a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f14047b;

    static {
        hi hiVar = new hi();
        f14046a = hiVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(hi.class, hiVar);
    }

    private hi() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f14046a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new hi();
        }
        if (i8 == 4) {
            return new hh();
        }
        if (i8 == 5) {
            return f14046a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f14047b;
        if (bcVar == null) {
            synchronized (hi.class) {
                try {
                    bcVar = f14047b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f14046a);
                        f14047b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

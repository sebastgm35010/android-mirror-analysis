package com.google.android.libraries.navigation.internal.yv;

/* JADX INFO: loaded from: classes4.dex */
public final class dv extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final dv f41725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f41726b;

    static {
        dv dvVar = new dv();
        f41725a = dvVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(dv.class, dvVar);
    }

    private dv() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f41725a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new dv();
        }
        if (i8 == 4) {
            return new du();
        }
        if (i8 == 5) {
            return f41725a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f41726b;
        if (bcVar == null) {
            synchronized (dv.class) {
                try {
                    bcVar = f41726b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f41725a);
                        f41726b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

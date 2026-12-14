package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class dz extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final dz f13704a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f13705b;

    static {
        dz dzVar = new dz();
        f13704a = dzVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(dz.class, dzVar);
    }

    private dz() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f13704a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new dz();
        }
        if (i8 == 4) {
            return new dy();
        }
        if (i8 == 5) {
            return f13704a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f13705b;
        if (bcVar == null) {
            synchronized (dz.class) {
                try {
                    bcVar = f13705b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13704a);
                        f13705b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

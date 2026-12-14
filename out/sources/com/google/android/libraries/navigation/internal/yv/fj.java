package com.google.android.libraries.navigation.internal.yv;

/* JADX INFO: loaded from: classes4.dex */
public final class fj extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final fj f41884a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f41885b;

    static {
        fj fjVar = new fj();
        f41884a = fjVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(fj.class, fjVar);
    }

    private fj() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f41884a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new fj();
        }
        if (i8 == 4) {
            return new fi();
        }
        if (i8 == 5) {
            return f41884a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f41885b;
        if (bcVar == null) {
            synchronized (fj.class) {
                try {
                    bcVar = f41885b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f41884a);
                        f41885b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

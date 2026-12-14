package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class fh extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final fh f13841a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f13842b;

    static {
        fh fhVar = new fh();
        f13841a = fhVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(fh.class, fhVar);
    }

    private fh() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f13841a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new fh();
        }
        if (i8 == 4) {
            return new fg();
        }
        if (i8 == 5) {
            return f13841a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f13842b;
        if (bcVar == null) {
            synchronized (fh.class) {
                try {
                    bcVar = f13842b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13841a);
                        f13842b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

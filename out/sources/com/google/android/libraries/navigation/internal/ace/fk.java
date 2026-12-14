package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class fk extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final fk f12051a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f12052b;

    static {
        fk fkVar = new fk();
        f12051a = fkVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(fk.class, fkVar);
    }

    private fk() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f12051a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new fk();
        }
        if (i8 == 4) {
            return new fj();
        }
        if (i8 == 5) {
            return f12051a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f12052b;
        if (bcVar == null) {
            synchronized (fk.class) {
                try {
                    bcVar = f12052b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12051a);
                        f12052b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

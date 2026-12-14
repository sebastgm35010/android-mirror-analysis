package com.google.android.libraries.navigation.internal.yv;

/* JADX INFO: loaded from: classes4.dex */
public final class cu extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final cu f41633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f41634b;

    static {
        cu cuVar = new cu();
        f41633a = cuVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(cu.class, cuVar);
    }

    private cu() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f41633a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new cu();
        }
        if (i8 == 4) {
            return new ct();
        }
        if (i8 == 5) {
            return f41633a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f41634b;
        if (bcVar == null) {
            synchronized (cu.class) {
                try {
                    bcVar = f41634b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f41633a);
                        f41634b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

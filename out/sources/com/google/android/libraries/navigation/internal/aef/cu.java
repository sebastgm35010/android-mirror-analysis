package com.google.android.libraries.navigation.internal.aef;

/* JADX INFO: loaded from: classes4.dex */
public final class cu extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final cu f16611a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f16612c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f16613b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f16614d;

    static {
        cu cuVar = new cu();
        f16611a = cuVar;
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
            return new com.google.android.libraries.navigation.internal.adh.dk(f16611a, "\u0001\u0001\u0000\u0001\n\n\u0001\u0000\u0000\u0000\nဇ\t", new Object[]{"d", "b"});
        }
        if (i8 == 3) {
            return new cu();
        }
        if (i8 == 4) {
            return new ct();
        }
        if (i8 == 5) {
            return f16611a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f16612c;
        if (bcVar == null) {
            synchronized (cu.class) {
                try {
                    bcVar = f16612c;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f16611a);
                        f16612c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

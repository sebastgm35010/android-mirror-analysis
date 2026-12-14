package com.google.android.libraries.navigation.internal.yv;

/* JADX INFO: loaded from: classes4.dex */
public final class cr extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final cr f41631a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f41632b;

    static {
        cr crVar = new cr();
        f41631a = crVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(cr.class, crVar);
    }

    private cr() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f41631a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new cr();
        }
        if (i8 == 4) {
            return new cq();
        }
        if (i8 == 5) {
            return f41631a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f41632b;
        if (bcVar == null) {
            synchronized (cr.class) {
                try {
                    bcVar = f41632b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f41631a);
                        f41632b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

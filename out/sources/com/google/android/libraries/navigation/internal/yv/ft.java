package com.google.android.libraries.navigation.internal.yv;

/* JADX INFO: loaded from: classes4.dex */
public final class ft extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ft f41905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f41906b;

    static {
        ft ftVar = new ft();
        f41905a = ftVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ft.class, ftVar);
    }

    private ft() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f41905a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new ft();
        }
        if (i8 == 4) {
            return new fs();
        }
        if (i8 == 5) {
            return f41905a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f41906b;
        if (bcVar == null) {
            synchronized (ft.class) {
                try {
                    bcVar = f41906b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f41905a);
                        f41906b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

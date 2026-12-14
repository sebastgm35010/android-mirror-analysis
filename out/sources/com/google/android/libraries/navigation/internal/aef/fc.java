package com.google.android.libraries.navigation.internal.aef;

/* JADX INFO: loaded from: classes4.dex */
public final class fc extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final fc f16889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f16890b;

    static {
        fc fcVar = new fc();
        f16889a = fcVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(fc.class, fcVar);
    }

    private fc() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f16889a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new fc();
        }
        if (i8 == 4) {
            return new fb();
        }
        if (i8 == 5) {
            return f16889a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f16890b;
        if (bcVar == null) {
            synchronized (fc.class) {
                try {
                    bcVar = f16890b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f16889a);
                        f16890b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

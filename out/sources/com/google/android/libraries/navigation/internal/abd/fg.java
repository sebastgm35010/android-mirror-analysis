package com.google.android.libraries.navigation.internal.abd;

/* JADX INFO: loaded from: classes4.dex */
public final class fg extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final fg f10354a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f10355b;

    static {
        fg fgVar = new fg();
        f10354a = fgVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(fg.class, fgVar);
    }

    private fg() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f10354a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new fg();
        }
        if (i8 == 4) {
            return new ff();
        }
        if (i8 == 5) {
            return f10354a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f10355b;
        if (bcVar == null) {
            synchronized (fg.class) {
                try {
                    bcVar = f10355b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10354a);
                        f10355b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

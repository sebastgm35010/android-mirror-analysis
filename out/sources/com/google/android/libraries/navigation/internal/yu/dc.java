package com.google.android.libraries.navigation.internal.yu;

/* JADX INFO: loaded from: classes4.dex */
public final class dc extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final dc f41239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f41240b;

    static {
        dc dcVar = new dc();
        f41239a = dcVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(dc.class, dcVar);
    }

    private dc() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f41239a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new dc();
        }
        if (i8 == 4) {
            return new db();
        }
        if (i8 == 5) {
            return f41239a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f41240b;
        if (bcVar == null) {
            synchronized (dc.class) {
                try {
                    bcVar = f41240b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f41239a);
                        f41240b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

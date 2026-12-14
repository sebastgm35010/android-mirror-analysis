package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class iv extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final iv f12358a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f12359b;

    static {
        iv ivVar = new iv();
        f12358a = ivVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(iv.class, ivVar);
    }

    private iv() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f12358a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new iv();
        }
        if (i8 == 4) {
            return new iu();
        }
        if (i8 == 5) {
            return f12358a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f12359b;
        if (bcVar == null) {
            synchronized (iv.class) {
                try {
                    bcVar = f12359b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12358a);
                        f12359b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

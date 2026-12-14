package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class hs extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final hs f12246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f12247b;

    static {
        hs hsVar = new hs();
        f12246a = hsVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(hs.class, hsVar);
    }

    private hs() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f12246a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new hs();
        }
        if (i8 == 4) {
            return new hr();
        }
        if (i8 == 5) {
            return f12246a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f12247b;
        if (bcVar == null) {
            synchronized (hs.class) {
                try {
                    bcVar = f12247b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12246a);
                        f12247b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

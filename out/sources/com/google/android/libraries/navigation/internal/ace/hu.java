package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class hu extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final hu f12248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f12249b;

    static {
        hu huVar = new hu();
        f12248a = huVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(hu.class, huVar);
    }

    private hu() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f12248a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new hu();
        }
        if (i8 == 4) {
            return new ht();
        }
        if (i8 == 5) {
            return f12248a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f12249b;
        if (bcVar == null) {
            synchronized (hu.class) {
                try {
                    bcVar = f12249b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12248a);
                        f12249b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class dj extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final dj f11793a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f11794b;

    static {
        dj djVar = new dj();
        f11793a = djVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(dj.class, djVar);
    }

    private dj() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f11793a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new dj();
        }
        if (i8 == 4) {
            return new di();
        }
        if (i8 == 5) {
            return f11793a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f11794b;
        if (bcVar == null) {
            synchronized (dj.class) {
                try {
                    bcVar = f11794b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11793a);
                        f11794b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

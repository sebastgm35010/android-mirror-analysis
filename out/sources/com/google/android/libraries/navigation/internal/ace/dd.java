package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class dd extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final dd f11775a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f11776c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11777b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f11778d;

    static {
        dd ddVar = new dd();
        f11775a = ddVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(dd.class, ddVar);
    }

    private dd() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f11775a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001င\u0000", new Object[]{"d", "b"});
        }
        if (i8 == 3) {
            return new dd();
        }
        if (i8 == 4) {
            return new dc();
        }
        if (i8 == 5) {
            return f11775a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f11776c;
        if (bcVar == null) {
            synchronized (dd.class) {
                try {
                    bcVar = f11776c;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11775a);
                        f11776c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

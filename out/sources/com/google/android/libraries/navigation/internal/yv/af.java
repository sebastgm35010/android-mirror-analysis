package com.google.android.libraries.navigation.internal.yv;

/* JADX INFO: loaded from: classes4.dex */
public final class af extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final af f41447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f41448b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f41449c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f41450d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f41451e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f41452f;

    static {
        af afVar = new af();
        f41447a = afVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(af.class, afVar);
    }

    private af() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f41447a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new af();
        }
        if (i8 == 4) {
            return new ae();
        }
        if (i8 == 5) {
            return f41447a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f41448b;
        if (bcVar == null) {
            synchronized (af.class) {
                try {
                    bcVar = f41448b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f41447a);
                        f41448b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

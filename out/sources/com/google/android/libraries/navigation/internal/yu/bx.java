package com.google.android.libraries.navigation.internal.yu;

/* JADX INFO: loaded from: classes4.dex */
public final class bx extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bx f41107a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f41108e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f41109b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f41110c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f41111d;

    static {
        bx bxVar = new bx();
        f41107a = bxVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bx.class, bxVar);
    }

    private bx() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f41107a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new bx();
        }
        if (i8 == 4) {
            return new bw();
        }
        if (i8 == 5) {
            return f41107a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f41108e;
        if (bcVar == null) {
            synchronized (bx.class) {
                try {
                    bcVar = f41108e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f41107a);
                        f41108e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

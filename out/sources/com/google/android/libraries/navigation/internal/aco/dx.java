package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class dx extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final dx f13702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f13703b;

    static {
        dx dxVar = new dx();
        f13702a = dxVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(dx.class, dxVar);
    }

    private dx() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f13702a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new dx();
        }
        if (i8 == 4) {
            return new dw();
        }
        if (i8 == 5) {
            return f13702a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f13703b;
        if (bcVar == null) {
            synchronized (dx.class) {
                try {
                    bcVar = f13703b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13702a);
                        f13703b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

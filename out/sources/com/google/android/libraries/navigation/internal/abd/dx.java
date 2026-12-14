package com.google.android.libraries.navigation.internal.abd;

/* JADX INFO: loaded from: classes4.dex */
public final class dx extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final dx f10220a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f10221c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f10222b = com.google.android.libraries.navigation.internal.adh.dj.f15216a;

    static {
        dx dxVar = new dx();
        f10220a = dxVar;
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
            return new com.google.android.libraries.navigation.internal.adh.dk(f10220a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new dx();
        }
        if (i8 == 4) {
            return new dw();
        }
        if (i8 == 5) {
            return f10220a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f10221c;
        if (bcVar == null) {
            synchronized (dx.class) {
                try {
                    bcVar = f10221c;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10220a);
                        f10221c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

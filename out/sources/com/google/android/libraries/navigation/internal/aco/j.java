package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class j extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f14218a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f14219c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f14220b = com.google.android.libraries.navigation.internal.adh.dj.f15216a;

    static {
        j jVar = new j();
        f14218a = jVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(j.class, jVar);
    }

    private j() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f14218a, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"b", i.class});
        }
        if (i8 == 3) {
            return new j();
        }
        if (i8 == 4) {
            return new e();
        }
        if (i8 == 5) {
            return f14218a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f14219c;
        if (bcVar == null) {
            synchronized (j.class) {
                try {
                    bcVar = f14219c;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f14218a);
                        f14219c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

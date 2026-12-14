package com.google.android.libraries.navigation.internal.yu;

/* JADX INFO: loaded from: classes4.dex */
public final class de extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final de f41241a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f41242c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f41243b = com.google.android.libraries.navigation.internal.adh.dj.f15216a;

    static {
        de deVar = new de();
        f41241a = deVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(de.class, deVar);
    }

    private de() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f41241a, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"b", bg.class});
        }
        if (i8 == 3) {
            return new de();
        }
        if (i8 == 4) {
            return new dd();
        }
        if (i8 == 5) {
            return f41241a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f41242c;
        if (bcVar == null) {
            synchronized (de.class) {
                try {
                    bcVar = f41242c;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f41241a);
                        f41242c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

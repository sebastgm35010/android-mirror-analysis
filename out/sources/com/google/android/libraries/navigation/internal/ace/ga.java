package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class ga extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ga f12107a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f12108c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f12109b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f12110d;

    static {
        ga gaVar = new ga();
        f12107a = gaVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ga.class, gaVar);
    }

    private ga() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f12107a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဇ\u0000", new Object[]{"d", "b"});
        }
        if (i8 == 3) {
            return new ga();
        }
        if (i8 == 4) {
            return new fz();
        }
        if (i8 == 5) {
            return f12107a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f12108c;
        if (bcVar == null) {
            synchronized (ga.class) {
                try {
                    bcVar = f12108c;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12107a);
                        f12108c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

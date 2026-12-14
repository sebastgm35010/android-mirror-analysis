package com.google.android.libraries.navigation.internal.abd;

/* JADX INFO: loaded from: classes4.dex */
public final class y extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y f10399a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f10400c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f10401b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f10402d;

    static {
        y yVar = new y();
        f10399a = yVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(y.class, yVar);
    }

    private y() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f10399a, "\u0001\u0001\u0000\u0001\u0006\u0006\u0001\u0000\u0000\u0000\u0006ဇ\u0004", new Object[]{"d", "b"});
        }
        if (i8 == 3) {
            return new y();
        }
        if (i8 == 4) {
            return new x();
        }
        if (i8 == 5) {
            return f10399a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f10400c;
        if (bcVar == null) {
            synchronized (y.class) {
                try {
                    bcVar = f10400c;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10399a);
                        f10400c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

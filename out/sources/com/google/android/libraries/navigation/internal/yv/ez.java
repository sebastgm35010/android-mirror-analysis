package com.google.android.libraries.navigation.internal.yv;

/* JADX INFO: loaded from: classes4.dex */
public final class ez extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ez f41842a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f41843d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f41844b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f41845c;

    static {
        ez ezVar = new ez();
        f41842a = ezVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ez.class, ezVar);
    }

    private ez() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f41842a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဇ\u0000", new Object[]{"b", com.umeng.analytics.pro.bc.aL});
        }
        if (i8 == 3) {
            return new ez();
        }
        if (i8 == 4) {
            return new ey();
        }
        if (i8 == 5) {
            return f41842a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f41843d;
        if (bcVar == null) {
            synchronized (ez.class) {
                try {
                    bcVar = f41843d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f41842a);
                        f41843d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class fn extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final fn f12053a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f12054c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f12055b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f12056d;

    static {
        fn fnVar = new fn();
        f12053a = fnVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(fn.class, fnVar);
    }

    private fn() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f12053a, "\u0001\u0001\u0000\u0001\u0002\u0002\u0001\u0000\u0000\u0000\u0002စ\u0001", new Object[]{"d", "b"});
        }
        if (i8 == 3) {
            return new fn();
        }
        if (i8 == 4) {
            return new fm();
        }
        if (i8 == 5) {
            return f12053a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f12054c;
        if (bcVar == null) {
            synchronized (fn.class) {
                try {
                    bcVar = f12054c;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12053a);
                        f12054c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

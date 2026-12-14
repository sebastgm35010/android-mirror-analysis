package com.google.android.libraries.navigation.internal.yv;

/* JADX INFO: loaded from: classes4.dex */
public final class ch extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ch f41592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f41593b;

    static {
        ch chVar = new ch();
        f41592a = chVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ch.class, chVar);
    }

    private ch() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f41592a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new ch();
        }
        if (i8 == 4) {
            return new cg();
        }
        if (i8 == 5) {
            return f41592a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f41593b;
        if (bcVar == null) {
            synchronized (ch.class) {
                try {
                    bcVar = f41593b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f41592a);
                        f41593b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

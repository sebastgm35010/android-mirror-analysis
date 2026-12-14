package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class eq extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final eq f11935a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f11936d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11937b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11938c;

    static {
        eq eqVar = new eq();
        f11935a = eqVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(eq.class, eqVar);
    }

    private eq() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f11935a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001င\u0000", new Object[]{"b", com.umeng.analytics.pro.bc.aL});
        }
        if (i8 == 3) {
            return new eq();
        }
        if (i8 == 4) {
            return new ep();
        }
        if (i8 == 5) {
            return f11935a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f11936d;
        if (bcVar == null) {
            synchronized (eq.class) {
                try {
                    bcVar = f11936d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11935a);
                        f11936d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

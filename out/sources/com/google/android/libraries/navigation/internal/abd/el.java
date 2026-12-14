package com.google.android.libraries.navigation.internal.abd;

/* JADX INFO: loaded from: classes4.dex */
public final class el extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final el f10262a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f10263b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f10264c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ek f10265d;

    static {
        el elVar = new el();
        f10262a = elVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(el.class, elVar);
    }

    private el() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f10262a, "\u0001\u0001\u0000\u0001\u0005\u0005\u0001\u0000\u0000\u0000\u0005ဉ\u0007", new Object[]{com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new el();
        }
        if (i8 == 4) {
            return new eh();
        }
        if (i8 == 5) {
            return f10262a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f10263b;
        if (bcVar == null) {
            synchronized (el.class) {
                try {
                    bcVar = f10263b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10262a);
                        f10263b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

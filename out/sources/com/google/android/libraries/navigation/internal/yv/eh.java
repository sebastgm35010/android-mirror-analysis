package com.google.android.libraries.navigation.internal.yv;

/* JADX INFO: loaded from: classes4.dex */
public final class eh extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final eh f41776a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f41777d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f41778b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f41779c;

    static {
        eh ehVar = new eh();
        f41776a = ehVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(eh.class, ehVar);
    }

    private eh() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f41776a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"b", com.umeng.analytics.pro.bc.aL, ef.f41771a});
        }
        if (i8 == 3) {
            return new eh();
        }
        if (i8 == 4) {
            return new ee();
        }
        if (i8 == 5) {
            return f41776a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f41777d;
        if (bcVar == null) {
            synchronized (eh.class) {
                try {
                    bcVar = f41777d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f41776a);
                        f41777d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

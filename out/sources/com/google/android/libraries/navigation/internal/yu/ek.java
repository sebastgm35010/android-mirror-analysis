package com.google.android.libraries.navigation.internal.yu;

/* JADX INFO: loaded from: classes4.dex */
public final class ek extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ek f41319a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f41320d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f41321b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f41322c;

    static {
        ek ekVar = new ek();
        f41319a = ekVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ek.class, ekVar);
    }

    private ek() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f41319a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"b", com.umeng.analytics.pro.bc.aL, ei.f41313a});
        }
        if (i8 == 3) {
            return new ek();
        }
        if (i8 == 4) {
            return new eh();
        }
        if (i8 == 5) {
            return f41319a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f41320d;
        if (bcVar == null) {
            synchronized (ek.class) {
                try {
                    bcVar = f41320d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f41319a);
                        f41320d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

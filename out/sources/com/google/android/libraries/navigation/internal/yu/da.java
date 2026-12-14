package com.google.android.libraries.navigation.internal.yu;

/* JADX INFO: loaded from: classes4.dex */
public final class da extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final da f41233a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f41234f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f41235b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f41236c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f41237d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public w f41238e;

    static {
        da daVar = new da();
        f41233a = daVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(da.class, daVar);
    }

    private da() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f41233a, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003ဉ\u0002", new Object[]{"b", com.umeng.analytics.pro.bc.aL, cy.f41224a, "d", cw.f41214a, "e"});
        }
        if (i8 == 3) {
            return new da();
        }
        if (i8 == 4) {
            return new cv();
        }
        if (i8 == 5) {
            return f41233a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f41234f;
        if (bcVar == null) {
            synchronized (da.class) {
                try {
                    bcVar = f41234f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f41233a);
                        f41234f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

package com.google.android.libraries.navigation.internal.abd;

/* JADX INFO: loaded from: classes4.dex */
public final class fc extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final fc f10336a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f10337e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10338b = 60000;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10339c = 60000;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10340d = 4;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f10341f;

    static {
        fc fcVar = new fc();
        f10336a = fcVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(fc.class, fcVar);
    }

    private fc() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f10336a, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002", new Object[]{"f", "b", com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new fc();
        }
        if (i8 == 4) {
            return new fb();
        }
        if (i8 == 5) {
            return f10336a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f10337e;
        if (bcVar == null) {
            synchronized (fc.class) {
                try {
                    bcVar = f10337e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10336a);
                        f10337e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

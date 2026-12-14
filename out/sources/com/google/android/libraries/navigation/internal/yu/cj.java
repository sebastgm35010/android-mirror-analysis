package com.google.android.libraries.navigation.internal.yu;

/* JADX INFO: loaded from: classes4.dex */
public final class cj extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final cj f41146a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f41147f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f41148b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f41149c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f41150d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f41151e;

    static {
        cj cjVar = new cj();
        f41146a = cjVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(cj.class, cjVar);
    }

    private cj() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f41146a, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဇ\u0002", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new cj();
        }
        if (i8 == 4) {
            return new ci();
        }
        if (i8 == 5) {
            return f41146a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f41147f;
        if (bcVar == null) {
            synchronized (cj.class) {
                try {
                    bcVar = f41147f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f41146a);
                        f41147f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

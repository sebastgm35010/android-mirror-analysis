package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class fc extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final fc f13810a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f13811f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13812b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13813c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f13814d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f13815e;

    static {
        fc fcVar = new fc();
        f13810a = fcVar;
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
            com.google.android.libraries.navigation.internal.adh.bo boVar = com.google.android.libraries.navigation.internal.ace.eu.f11956a;
            return new com.google.android.libraries.navigation.internal.adh.dk(f13810a, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003᠌\u0002", new Object[]{"b", com.umeng.analytics.pro.bc.aL, boVar, "d", boVar, "e", boVar});
        }
        if (i8 == 3) {
            return new fc();
        }
        if (i8 == 4) {
            return new fb();
        }
        if (i8 == 5) {
            return f13810a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f13811f;
        if (bcVar == null) {
            synchronized (fc.class) {
                try {
                    bcVar = f13811f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13810a);
                        f13811f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class ix extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ix f14207a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f14208g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14209b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public jd f14210c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public jd f14211d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f14212e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.acn.ab f14213f;

    static {
        ix ixVar = new ix();
        f14207a = ixVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ix.class, ixVar);
    }

    private ix() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f14207a, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဇ\u0002", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new ix();
        }
        if (i8 == 4) {
            return new iw();
        }
        if (i8 == 5) {
            return f14207a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f14208g;
        if (bcVar == null) {
            synchronized (ix.class) {
                try {
                    bcVar = f14208g;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f14207a);
                        f14208g = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

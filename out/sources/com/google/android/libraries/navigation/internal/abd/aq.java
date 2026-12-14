package com.google.android.libraries.navigation.internal.abd;

/* JADX INFO: loaded from: classes4.dex */
public final class aq extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final aq f9960a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9961b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9962c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private at f9963d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b f9964e;

    static {
        aq aqVar = new aq();
        f9960a = aqVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(aq.class, aqVar);
    }

    private aq() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9960a, "\u0001\u0002\u0000\u0001\r\u000f\u0002\u0000\u0000\u0000\rဉ\f\u000fဉ\u000e", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new aq();
        }
        if (i8 == 4) {
            return new ap();
        }
        if (i8 == 5) {
            return f9960a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9961b;
        if (bcVar == null) {
            synchronized (aq.class) {
                try {
                    bcVar = f9961b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9960a);
                        f9961b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

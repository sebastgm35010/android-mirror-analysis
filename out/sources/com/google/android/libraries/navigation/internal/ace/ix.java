package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class ix extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ix f12360a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f12361d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12362b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ct f12363c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ip f12364e;

    static {
        ix ixVar = new ix();
        f12360a = ixVar;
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
            return new com.google.android.libraries.navigation.internal.adh.dk(f12360a, "\u0001\u0002\u0000\u0001\u0001\u0003\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0003ဉ\u0001", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "e"});
        }
        if (i8 == 3) {
            return new ix();
        }
        if (i8 == 4) {
            return new iw();
        }
        if (i8 == 5) {
            return f12360a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f12361d;
        if (bcVar == null) {
            synchronized (ix.class) {
                try {
                    bcVar = f12361d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12360a);
                        f12361d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

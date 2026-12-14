package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f12191a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f12192e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12193b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f12194c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f12195d;

    static {
        h hVar = new h();
        f12191a = hVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(h.class, hVar);
    }

    private h() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f12191a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0001", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new h();
        }
        if (i8 == 4) {
            return new g();
        }
        if (i8 == 5) {
            return f12191a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f12192e;
        if (bcVar == null) {
            synchronized (h.class) {
                try {
                    bcVar = f12192e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12191a);
                        f12192e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

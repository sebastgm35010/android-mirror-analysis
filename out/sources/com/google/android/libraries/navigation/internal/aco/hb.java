package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class hb extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final hb f14021a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f14022d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14023b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14024c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f14025e;

    static {
        hb hbVar = new hb();
        f14021a = hbVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(hb.class, hbVar);
    }

    private hb() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f14021a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဆ\u0000\u0002ဆ\u0001", new Object[]{"e", "b", com.umeng.analytics.pro.bc.aL});
        }
        if (i8 == 3) {
            return new hb();
        }
        if (i8 == 4) {
            return new ha();
        }
        if (i8 == 5) {
            return f14021a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f14022d;
        if (bcVar == null) {
            synchronized (hb.class) {
                try {
                    bcVar = f14022d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f14021a);
                        f14022d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

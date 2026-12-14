package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class hc extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final hc f14026a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f14027h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14028b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f14029c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public gz f14030d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public hb f14031e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f14032f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f14033g;

    static {
        hc hcVar = new hc();
        f14026a = hcVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(hc.class, hcVar);
    }

    private hc() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f14026a, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004င\u0003\u0005င\u0004", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e", "f", "g"});
        }
        if (i8 == 3) {
            return new hc();
        }
        if (i8 == 4) {
            return new gx();
        }
        if (i8 == 5) {
            return f14026a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f14027h;
        if (bcVar == null) {
            synchronized (hc.class) {
                try {
                    bcVar = f14027h;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f14026a);
                        f14027h = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

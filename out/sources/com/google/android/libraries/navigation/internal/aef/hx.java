package com.google.android.libraries.navigation.internal.aef;

/* JADX INFO: loaded from: classes4.dex */
public final class hx extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final hx f17170a;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f17171j;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17172b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.abb.lj f17173c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f17174d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f17175e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f17176f = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f17177g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f17178h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f17179i;

    static {
        hx hxVar = new hx();
        f17170a = hxVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(hx.class, hxVar);
    }

    private hx() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f17170a, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဉ\u0000\u0002စ\u0001\u0003င\u0005\u0004င\u0006\u0005င\u0007\u0006စ\u0002\u0007ဈ\u0003", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "g", com.umeng.analytics.pro.bc.aM, com.umeng.analytics.pro.bc.aI, "e", "f"});
        }
        if (i8 == 3) {
            return new hx();
        }
        if (i8 == 4) {
            return new hw();
        }
        if (i8 == 5) {
            return f17170a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f17171j;
        if (bcVar == null) {
            synchronized (hx.class) {
                try {
                    bcVar = f17171j;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17170a);
                        f17171j = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class dj extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final dj f13631a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f13632h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13633b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13634c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f13635d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public dh f13636e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f13637f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f13638g;

    static {
        dj djVar = new dj();
        f13631a = djVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(dj.class, djVar);
    }

    private dj() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f13631a, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001င\u0001\u0002ဉ\u0002\u0003ဇ\u0003\u0004င\u0000\u0005ဇ\u0004", new Object[]{"b", "d", "e", "f", com.umeng.analytics.pro.bc.aL, "g"});
        }
        if (i8 == 3) {
            return new dj();
        }
        if (i8 == 4) {
            return new di();
        }
        if (i8 == 5) {
            return f13631a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f13632h;
        if (bcVar == null) {
            synchronized (dj.class) {
                try {
                    bcVar = f13632h;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13631a);
                        f13632h = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

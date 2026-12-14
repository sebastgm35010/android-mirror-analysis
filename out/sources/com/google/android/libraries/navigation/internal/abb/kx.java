package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class kx extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final kx f9275a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9276e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9277b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f9278c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f9279d = "";

    static {
        kx kxVar = new kx();
        f9275a = kxVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(kx.class, kxVar);
    }

    private kx() {
        com.google.android.libraries.navigation.internal.adh.x xVar = com.google.android.libraries.navigation.internal.adh.x.f15339b;
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9275a, "\u0001\u0002\u0000\u0001\u0001\u0005\u0002\u0000\u0000\u0000\u0001ဈ\u0001\u0005ဈ\u0004", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new kx();
        }
        if (i8 == 4) {
            return new kw();
        }
        if (i8 == 5) {
            return f9275a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9276e;
        if (bcVar == null) {
            synchronized (kx.class) {
                try {
                    bcVar = f9276e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9275a);
                        f9276e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

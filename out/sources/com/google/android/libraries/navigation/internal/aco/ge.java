package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class ge extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ge f13929a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f13930e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13931b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.x f13932c = com.google.android.libraries.navigation.internal.adh.x.f15339b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f13933d;

    static {
        ge geVar = new ge();
        f13929a = geVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ge.class, geVar);
    }

    private ge() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f13929a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ည\u0000\u0002င\u0001", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new ge();
        }
        if (i8 == 4) {
            return new gd();
        }
        if (i8 == 5) {
            return f13929a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f13930e;
        if (bcVar == null) {
            synchronized (ge.class) {
                try {
                    bcVar = f13930e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13929a);
                        f13930e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

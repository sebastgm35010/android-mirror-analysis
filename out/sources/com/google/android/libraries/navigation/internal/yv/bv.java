package com.google.android.libraries.navigation.internal.yv;

/* JADX INFO: loaded from: classes4.dex */
public final class bv extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bv f41563a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f41564e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f41565b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f41566c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f41567d;

    static {
        bv bvVar = new bv();
        f41563a = bvVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bv.class, bvVar);
    }

    private bv() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f41563a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new bv();
        }
        if (i8 == 4) {
            return new bu();
        }
        if (i8 == 5) {
            return f41563a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f41564e;
        if (bcVar == null) {
            synchronized (bv.class) {
                try {
                    bcVar = f41564e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f41563a);
                        f41564e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

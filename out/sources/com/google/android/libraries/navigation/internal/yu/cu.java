package com.google.android.libraries.navigation.internal.yu;

/* JADX INFO: loaded from: classes4.dex */
public final class cu extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final cu f41208a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f41209e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f41210b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f41212d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f41213f = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f41211c = com.google.android.libraries.navigation.internal.adh.dj.f15216a;

    static {
        cu cuVar = new cu();
        f41208a = cuVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(cu.class, cuVar);
    }

    private cu() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f41213f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f41208a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0001\u0001Л\u0002င\u0000", new Object[]{"b", com.umeng.analytics.pro.bc.aL, com.google.android.libraries.navigation.internal.ys.cb.class, "d"});
        }
        if (i8 == 3) {
            return new cu();
        }
        if (i8 == 4) {
            return new ct();
        }
        if (i8 == 5) {
            return f41208a;
        }
        if (i8 != 6) {
            this.f41213f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f41209e;
        if (bcVar == null) {
            synchronized (cu.class) {
                try {
                    bcVar = f41209e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f41208a);
                        f41209e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

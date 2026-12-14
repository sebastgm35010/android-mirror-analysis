package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class cv extends com.google.android.libraries.navigation.internal.adh.be implements com.google.android.libraries.navigation.internal.adh.bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final cv f11728a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f11729b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f11730c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private fq f11731d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f11732e = 2;

    static {
        cv cvVar = new cv();
        f11728a = cvVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(cv.class, cvVar);
    }

    private cv() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f11732e);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f11728a, "\u0001\u0001\u0000\u0001\b\b\u0001\u0000\u0000\u0001\bᐉ\u0005", new Object[]{com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new cv();
        }
        if (i8 == 4) {
            return new cu();
        }
        if (i8 == 5) {
            return f11728a;
        }
        if (i8 != 6) {
            this.f11732e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f11729b;
        if (bcVar == null) {
            synchronized (cv.class) {
                try {
                    bcVar = f11729b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11728a);
                        f11729b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

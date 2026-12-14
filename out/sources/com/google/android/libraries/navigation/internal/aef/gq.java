package com.google.android.libraries.navigation.internal.aef;

/* JADX INFO: loaded from: classes4.dex */
public final class gq extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final gq f17004a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f17005h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f17006b = 33554432;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public double f17007c = 0.25d;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public double f17008d = 0.8d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public double f17009e = 0.9d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f17010f = 604800000;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f17011g = 3145728;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f17012i;

    static {
        gq gqVar = new gq();
        f17004a = gqVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(gq.class, gqVar);
    }

    private gq() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f17004a, "\u0001\u0006\u0000\u0001\u0002\b\u0006\u0000\u0000\u0000\u0002ဂ\u0001\u0003က\u0002\u0004က\u0003\u0005က\u0004\u0007င\u0006\bဂ\u0007", new Object[]{com.umeng.analytics.pro.bc.aI, "b", com.umeng.analytics.pro.bc.aL, "d", "e", "f", "g"});
        }
        if (i8 == 3) {
            return new gq();
        }
        if (i8 == 4) {
            return new gp();
        }
        if (i8 == 5) {
            return f17004a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f17005h;
        if (bcVar == null) {
            synchronized (gq.class) {
                try {
                    bcVar = f17005h;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17004a);
                        f17005h = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

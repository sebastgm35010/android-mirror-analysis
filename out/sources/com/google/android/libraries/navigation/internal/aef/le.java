package com.google.android.libraries.navigation.internal.aef;

import com.google.android.libraries.navigation.internal.abb.nx;

/* JADX INFO: loaded from: classes4.dex */
public final class le extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final le f17506a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f17507f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17508b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f17510d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f17511e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private nx f17512g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private byte f17513h = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f17509c = com.google.android.libraries.navigation.internal.adh.dj.f15216a;

    static {
        le leVar = new le();
        f17506a = leVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(le.class, leVar);
    }

    private le() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f17513h);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f17506a, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0001\u0001Л\u0002ဂ\u0000\u0003ဉ\u0002\u0004ဇ\u0001", new Object[]{"b", com.umeng.analytics.pro.bc.aL, lc.class, "d", "g", "e"});
        }
        if (i8 == 3) {
            return new le();
        }
        if (i8 == 4) {
            return new ld();
        }
        if (i8 == 5) {
            return f17506a;
        }
        if (i8 != 6) {
            this.f17513h = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f17507f;
        if (bcVar == null) {
            synchronized (le.class) {
                try {
                    bcVar = f17507f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17506a);
                        f17507f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

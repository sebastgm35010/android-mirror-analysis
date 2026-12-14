package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class dq extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final dq f13683a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f13684e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13685b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13686c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f13687d = com.google.android.libraries.navigation.internal.adh.dj.f15216a;

    static {
        dq dqVar = new dq();
        f13683a = dqVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(dq.class, dqVar);
    }

    private dq() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f13683a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001᠌\u0000\u0002\u001b", new Object[]{"b", com.umeng.analytics.pro.bc.aL, Cdo.f13677a, "d", du.class});
        }
        if (i8 == 3) {
            return new dq();
        }
        if (i8 == 4) {
            return new dn();
        }
        if (i8 == 5) {
            return f13683a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f13684e;
        if (bcVar == null) {
            synchronized (dq.class) {
                try {
                    bcVar = f13684e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13683a);
                        f13684e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

package com.google.android.libraries.navigation.internal.yv;

/* JADX INFO: loaded from: classes4.dex */
public final class er extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final er f41795a;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f41796i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f41797b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f41798c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f41799d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f41800e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f41801f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f41802g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f41803h;

    static {
        er erVar = new er();
        f41795a = erVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(er.class, erVar);
    }

    private er() {
        com.google.android.libraries.navigation.internal.adh.bj bjVar = com.google.android.libraries.navigation.internal.adh.bj.f15127a;
        this.f41801f = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f41795a, "\u0001\u0006\u0000\u0001\u0001\u0018\u0006\u0000\u0001\u0000\u0001စ\u0000\bဈ\t\u0010ဈ\u0001\u0011\u001a\u0016ဇ\f\u0018᠌\r", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "e", "d", "f", "g", com.umeng.analytics.pro.bc.aM, ep.f41788a});
        }
        if (i8 == 3) {
            return new er();
        }
        if (i8 == 4) {
            return new eo();
        }
        if (i8 == 5) {
            return f41795a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f41796i;
        if (bcVar == null) {
            synchronized (er.class) {
                try {
                    bcVar = f41796i;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f41795a);
                        f41796i = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class dp extends com.google.android.libraries.navigation.internal.adh.be implements com.google.android.libraries.navigation.internal.adh.bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final dp f11800a;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f11801i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11802b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11806f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f11807g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f11808h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private byte f11809j = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f11803c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11804d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f11805e = -1;

    static {
        dp dpVar = new dp();
        f11800a = dpVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(dp.class, dpVar);
    }

    private dp() {
        com.google.android.libraries.navigation.internal.adh.bj bjVar = com.google.android.libraries.navigation.internal.adh.bj.f15127a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f11809j);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f11800a, "\u0001\u0006\u0000\u0001\u0001ߐ\u0006\u0000\u0000\u0000\u0001ဈ\u0000\u0002င\u0001\u0003ဇ\u0005\u0004ဂ\u0002\u0005င\u0004ߐင\u0003", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", com.umeng.analytics.pro.bc.aM, "e", "g", "f"});
        }
        if (i8 == 3) {
            return new dp();
        }
        if (i8 == 4) {
            return new Cdo();
        }
        if (i8 == 5) {
            return f11800a;
        }
        if (i8 != 6) {
            this.f11809j = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f11801i;
        if (bcVar == null) {
            synchronized (dp.class) {
                try {
                    bcVar = f11801i;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11800a);
                        f11801i = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

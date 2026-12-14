package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class cg extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final cg f13545a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f13546f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13547b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f13549d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ah f13550e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte f13551g = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f13548c = "";

    static {
        cg cgVar = new cg();
        f13545a = cgVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(cg.class, cgVar);
    }

    private cg() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f13551g);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f13545a, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0001\u0001ဈ\u0000\u0002᠌\u0001\u0003ᐉ\u0002", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", ce.f13539a, "e"});
        }
        if (i8 == 3) {
            return new cg();
        }
        if (i8 == 4) {
            return new cd();
        }
        if (i8 == 5) {
            return f13545a;
        }
        if (i8 != 6) {
            this.f13551g = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f13546f;
        if (bcVar == null) {
            synchronized (cg.class) {
                try {
                    bcVar = f13546f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13545a);
                        f13546f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

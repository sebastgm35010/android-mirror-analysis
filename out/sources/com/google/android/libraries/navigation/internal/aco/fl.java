package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class fl extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final fl f13847a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f13848h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13849b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public double f13852e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.zp.r f13853f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public fk f13854g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private byte f13855i = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f13850c = com.google.android.libraries.navigation.internal.adh.dj.f15216a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f13851d = "";

    static {
        fl flVar = new fl();
        f13847a = flVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(fl.class, flVar);
    }

    private fl() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f13855i);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f13847a, "\u0001\u0005\u0000\u0001\u0001\u0006\u0005\u0000\u0001\u0001\u0001Л\u0002ဈ\u0000\u0004က\u0002\u0005ဉ\u0003\u0006ဉ\u0004", new Object[]{"b", com.umeng.analytics.pro.bc.aL, gl.class, "d", "e", "f", "g"});
        }
        if (i8 == 3) {
            return new fl();
        }
        if (i8 == 4) {
            return new fi();
        }
        if (i8 == 5) {
            return f13847a;
        }
        if (i8 != 6) {
            this.f13855i = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f13848h;
        if (bcVar == null) {
            synchronized (fl.class) {
                try {
                    bcVar = f13848h;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13847a);
                        f13848h = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

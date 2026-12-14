package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class bs extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bs f13489a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f13490e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13491b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public r f13492c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ft f13493d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acv.z f13494f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte f13495g = 2;

    static {
        bs bsVar = new bs();
        f13489a = bsVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bs.class, bsVar);
    }

    private bs() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f13495g);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f13489a, "\u0001\u0003\u0000\u0001\u0001\u0005\u0003\u0000\u0000\u0002\u0001ဉ\u0000\u0002ᐉ\u0001\u0005ᐉ\u0003", new Object[]{"b", "f", com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new bs();
        }
        if (i8 == 4) {
            return new br();
        }
        if (i8 == 5) {
            return f13489a;
        }
        if (i8 != 6) {
            this.f13495g = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f13490e;
        if (bcVar == null) {
            synchronized (bs.class) {
                try {
                    bcVar = f13490e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13489a);
                        f13490e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

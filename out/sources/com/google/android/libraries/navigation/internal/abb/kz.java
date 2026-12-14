package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class kz extends com.google.android.libraries.navigation.internal.adh.be implements com.google.android.libraries.navigation.internal.adh.bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final kz f9280a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9281d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9282b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public kx f9283c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.ace.be f9285f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acg.aj f9286g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private byte f9287h = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f9284e = "";

    static {
        kz kzVar = new kz();
        f9280a = kzVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(kz.class, kzVar);
    }

    private kz() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f9287h);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9280a, "\u0001\u0003\u0000\u0001\u00014\u0003\u0000\u0000\u0001\u0001ဈ\u0000\u0002ဉ\u00024ᐉ\u0003", new Object[]{"b", "e", com.umeng.analytics.pro.bc.aL, "f"});
        }
        if (i8 == 3) {
            return new kz();
        }
        if (i8 == 4) {
            return new ky();
        }
        if (i8 == 5) {
            return f9280a;
        }
        if (i8 != 6) {
            this.f9287h = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9281d;
        if (bcVar == null) {
            synchronized (kz.class) {
                try {
                    bcVar = f9281d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9280a);
                        f9281d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

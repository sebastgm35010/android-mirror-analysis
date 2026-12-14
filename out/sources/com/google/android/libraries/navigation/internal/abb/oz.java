package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class oz extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final oz f9591a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9592f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9593b;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f9597g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private nx f9598h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private byte f9599i = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.x f9594c = com.google.android.libraries.navigation.internal.adh.x.f15339b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f9595d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f9596e = "";

    static {
        oz ozVar = new oz();
        f9591a = ozVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(oz.class, ozVar);
    }

    private oz() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f9599i);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9591a, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0001\u0001ည\u0000\u0002ᐉ\u0003\u0003ဉ\u0004\u0004ဈ\u0001\u0005ဈ\u0002", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "g", com.umeng.analytics.pro.bc.aM, "d", "e"});
        }
        if (i8 == 3) {
            return new oz();
        }
        if (i8 == 4) {
            return new oy();
        }
        if (i8 == 5) {
            return f9591a;
        }
        if (i8 != 6) {
            this.f9599i = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9592f;
        if (bcVar == null) {
            synchronized (oz.class) {
                try {
                    bcVar = f9592f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9591a);
                        f9592f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

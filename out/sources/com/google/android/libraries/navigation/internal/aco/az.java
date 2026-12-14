package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class az extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final az f13404a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f13405f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13406b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ah f13407c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f13409e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte f13410g = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f13408d = "";

    static {
        az azVar = new az();
        f13404a = azVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(az.class, azVar);
    }

    private az() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f13410g);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f13404a, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0001\u0001ဈ\u0001\u0002᠌\u0002\u0003ᐉ\u0000", new Object[]{"b", "d", "e", ax.f13399a, com.umeng.analytics.pro.bc.aL});
        }
        if (i8 == 3) {
            return new az();
        }
        if (i8 == 4) {
            return new aw();
        }
        if (i8 == 5) {
            return f13404a;
        }
        if (i8 != 6) {
            this.f13410g = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f13405f;
        if (bcVar == null) {
            synchronized (az.class) {
                try {
                    bcVar = f13405f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13404a);
                        f13405f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

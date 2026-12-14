package com.google.android.libraries.navigation.internal.yu;

/* JADX INFO: loaded from: classes4.dex */
public final class as extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final as f41004a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f41005f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f41006b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.yw.d f41007c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.yw.d f41008d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.yw.b f41009e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte f41010g = 2;

    static {
        as asVar = new as();
        f41004a = asVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(as.class, asVar);
    }

    private as() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f41010g);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f41004a, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0003\u0001ᐉ\u0000\u0002ᐉ\u0001\u0003ᐉ\u0002", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new as();
        }
        if (i8 == 4) {
            return new ar();
        }
        if (i8 == 5) {
            return f41004a;
        }
        if (i8 != 6) {
            this.f41010g = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f41005f;
        if (bcVar == null) {
            synchronized (as.class) {
                try {
                    bcVar = f41005f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f41004a);
                        f41005f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

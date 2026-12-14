package com.google.android.libraries.navigation.internal.aef;

/* JADX INFO: loaded from: classes4.dex */
public final class mk extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final mk f17607a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f17608e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17609b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.yw.d f17610c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.ys.cd f17611d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f17612f = 2;

    static {
        mk mkVar = new mk();
        f17607a = mkVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(mk.class, mkVar);
    }

    private mk() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f17612f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f17607a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0001\u0001ᐉ\u0000\u0002ဉ\u0001", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new mk();
        }
        if (i8 == 4) {
            return new mj();
        }
        if (i8 == 5) {
            return f17607a;
        }
        if (i8 != 6) {
            this.f17612f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f17608e;
        if (bcVar == null) {
            synchronized (mk.class) {
                try {
                    bcVar = f17608e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17607a);
                        f17608e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

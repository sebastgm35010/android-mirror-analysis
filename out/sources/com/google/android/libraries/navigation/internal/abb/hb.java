package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class hb extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final hb f8982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f8983b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8984c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f8985d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f8986e = 2;

    static {
        hb hbVar = new hb();
        f8982a = hbVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(hb.class, hbVar);
    }

    private hb() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f8986e);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f8982a, "\u0001\u0001\u0000\u0001\u0002\u0002\u0001\u0000\u0000\u0001\u0002ᐉ\u0001", new Object[]{com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new hb();
        }
        if (i8 == 4) {
            return new ha();
        }
        if (i8 == 5) {
            return f8982a;
        }
        if (i8 != 6) {
            this.f8986e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f8983b;
        if (bcVar == null) {
            synchronized (hb.class) {
                try {
                    bcVar = f8983b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f8982a);
                        f8983b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class cf extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final cf f8613a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f8614b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8615c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private nx f8616d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f8617e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f8618f = 2;

    static {
        cf cfVar = new cf();
        f8613a = cfVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(cf.class, cfVar);
    }

    private cf() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f8618f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f8613a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0001\u0001ဉ\u0000\u0002ᐉ\u0004", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new cf();
        }
        if (i8 == 4) {
            return new ce();
        }
        if (i8 == 5) {
            return f8613a;
        }
        if (i8 != 6) {
            this.f8618f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f8614b;
        if (bcVar == null) {
            synchronized (cf.class) {
                try {
                    bcVar = f8614b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f8613a);
                        f8614b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

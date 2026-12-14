package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class dv extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final dv f8735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f8736b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8737c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f8738d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f8739e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f8740f = 2;

    static {
        dv dvVar = new dv();
        f8735a = dvVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(dv.class, dvVar);
    }

    private dv() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f8740f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f8735a, "\u0001\u0002\u0000\u0001\u0002\u0003\u0002\u0000\u0000\u0001\u0002ᐉ\u0001\u0003ဉ\u0002", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new dv();
        }
        if (i8 == 4) {
            return new du();
        }
        if (i8 == 5) {
            return f8735a;
        }
        if (i8 != 6) {
            this.f8740f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f8736b;
        if (bcVar == null) {
            synchronized (dv.class) {
                try {
                    bcVar = f8736b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f8735a);
                        f8736b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

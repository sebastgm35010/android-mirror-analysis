package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class cj extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final cj f8624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f8625b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8626c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f8627d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f8628e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f8629f = 2;

    static {
        cj cjVar = new cj();
        f8624a = cjVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(cj.class, cjVar);
    }

    private cj() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f8629f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f8624a, "\u0001\u0002\u0000\u0001\u0003\u0004\u0002\u0000\u0000\u0001\u0003ဉ\u0002\u0004ᐉ\u0000", new Object[]{com.umeng.analytics.pro.bc.aL, "e", "d"});
        }
        if (i8 == 3) {
            return new cj();
        }
        if (i8 == 4) {
            return new ci();
        }
        if (i8 == 5) {
            return f8624a;
        }
        if (i8 != 6) {
            this.f8629f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f8625b;
        if (bcVar == null) {
            synchronized (cj.class) {
                try {
                    bcVar = f8625b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f8624a);
                        f8625b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

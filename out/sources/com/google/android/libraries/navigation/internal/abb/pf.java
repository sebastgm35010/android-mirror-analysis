package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class pf extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final pf f9617a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9618b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9619c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f9620d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f9621e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f9622f = 2;

    static {
        pf pfVar = new pf();
        f9617a = pfVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(pf.class, pfVar);
    }

    private pf() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f9622f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9617a, "\u0001\u0002\u0000\u0001\u0003\u0004\u0002\u0000\u0000\u0001\u0003ဉ\u0003\u0004ᐉ\u0002", new Object[]{com.umeng.analytics.pro.bc.aL, "e", "d"});
        }
        if (i8 == 3) {
            return new pf();
        }
        if (i8 == 4) {
            return new pe();
        }
        if (i8 == 5) {
            return f9617a;
        }
        if (i8 != 6) {
            this.f9622f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9618b;
        if (bcVar == null) {
            synchronized (pf.class) {
                try {
                    bcVar = f9618b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9617a);
                        f9618b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

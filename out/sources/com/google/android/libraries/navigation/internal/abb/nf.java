package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class nf extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final nf f9466a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9467b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9468c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f9469d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f9470e = 2;

    static {
        nf nfVar = new nf();
        f9466a = nfVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(nf.class, nfVar);
    }

    private nf() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f9470e);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9466a, "\u0001\u0001\u0000\u0001\u0003\u0003\u0001\u0000\u0000\u0001\u0003ᐉ\u0002", new Object[]{com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new nf();
        }
        if (i8 == 4) {
            return new ne();
        }
        if (i8 == 5) {
            return f9466a;
        }
        if (i8 != 6) {
            this.f9470e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9467b;
        if (bcVar == null) {
            synchronized (nf.class) {
                try {
                    bcVar = f9467b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9466a);
                        f9467b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

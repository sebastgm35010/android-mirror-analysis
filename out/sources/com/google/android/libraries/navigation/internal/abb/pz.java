package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class pz extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final pz f9673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9674b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9675c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f9676d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f9677e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f9678f = 2;

    static {
        pz pzVar = new pz();
        f9673a = pzVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(pz.class, pzVar);
    }

    private pz() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f9678f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9673a, "\u0001\u0002\u0000\u0001\u0004\u0006\u0002\u0000\u0000\u0001\u0004ᐉ\u0004\u0006ဉ\u0005", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new pz();
        }
        if (i8 == 4) {
            return new py();
        }
        if (i8 == 5) {
            return f9673a;
        }
        if (i8 != 6) {
            this.f9678f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9674b;
        if (bcVar == null) {
            synchronized (pz.class) {
                try {
                    bcVar = f9674b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9673a);
                        f9674b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

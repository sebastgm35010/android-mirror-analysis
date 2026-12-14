package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class nh extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final nh f9471a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9472b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9473c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f9474d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f9475e = 2;

    static {
        nh nhVar = new nh();
        f9471a = nhVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(nh.class, nhVar);
    }

    private nh() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f9475e);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9471a, "\u0001\u0001\u0000\u0001\u0003\u0003\u0001\u0000\u0000\u0001\u0003ᐉ\u0002", new Object[]{com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new nh();
        }
        if (i8 == 4) {
            return new ng();
        }
        if (i8 == 5) {
            return f9471a;
        }
        if (i8 != 6) {
            this.f9475e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9472b;
        if (bcVar == null) {
            synchronized (nh.class) {
                try {
                    bcVar = f9472b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9471a);
                        f9472b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

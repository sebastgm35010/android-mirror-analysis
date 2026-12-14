package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class rt extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final rt f9809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9810b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9811c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f9812d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f9813e = 2;

    static {
        rt rtVar = new rt();
        f9809a = rtVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(rt.class, rtVar);
    }

    private rt() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f9813e);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9809a, "\u0001\u0001\u0000\u0001\u0004\u0004\u0001\u0000\u0000\u0001\u0004ᐉ\u0003", new Object[]{com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new rt();
        }
        if (i8 == 4) {
            return new rs();
        }
        if (i8 == 5) {
            return f9809a;
        }
        if (i8 != 6) {
            this.f9813e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9810b;
        if (bcVar == null) {
            synchronized (rt.class) {
                try {
                    bcVar = f9810b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9809a);
                        f9810b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

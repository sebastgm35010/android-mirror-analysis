package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class ol extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ol f9551a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9552b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9553c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private nx f9554d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f9555e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f9556f = 2;

    static {
        ol olVar = new ol();
        f9551a = olVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ol.class, olVar);
    }

    private ol() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f9556f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9551a, "\u0001\u0002\u0000\u0001\u0003\u0004\u0002\u0000\u0000\u0001\u0003ဉ\u0001\u0004ᐉ\u0002", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new ol();
        }
        if (i8 == 4) {
            return new ok();
        }
        if (i8 == 5) {
            return f9551a;
        }
        if (i8 != 6) {
            this.f9556f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9552b;
        if (bcVar == null) {
            synchronized (ol.class) {
                try {
                    bcVar = f9552b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9551a);
                        f9552b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

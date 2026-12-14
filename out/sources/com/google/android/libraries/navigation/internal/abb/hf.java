package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class hf extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final hf f8993a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f8994b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8995c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f8996d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f8997e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f8998f = 2;

    static {
        hf hfVar = new hf();
        f8993a = hfVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(hf.class, hfVar);
    }

    private hf() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f8998f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f8993a, "\u0001\u0002\u0000\u0001\u0002\u0003\u0002\u0000\u0000\u0001\u0002ᐉ\u0002\u0003ဉ\u0003", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new hf();
        }
        if (i8 == 4) {
            return new he();
        }
        if (i8 == 5) {
            return f8993a;
        }
        if (i8 != 6) {
            this.f8998f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f8994b;
        if (bcVar == null) {
            synchronized (hf.class) {
                try {
                    bcVar = f8994b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f8993a);
                        f8994b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

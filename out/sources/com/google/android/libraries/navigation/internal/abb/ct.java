package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class ct extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ct f8652a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f8653b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8654c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f8655d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f8656e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f8657f = 2;

    static {
        ct ctVar = new ct();
        f8652a = ctVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ct.class, ctVar);
    }

    private ct() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f8657f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f8652a, "\u0001\u0002\u0000\u0001\u0001\u0003\u0002\u0000\u0000\u0001\u0001ᐉ\u0000\u0003ဉ\u0001", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new ct();
        }
        if (i8 == 4) {
            return new cs();
        }
        if (i8 == 5) {
            return f8652a;
        }
        if (i8 != 6) {
            this.f8657f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f8653b;
        if (bcVar == null) {
            synchronized (ct.class) {
                try {
                    bcVar = f8653b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f8652a);
                        f8653b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

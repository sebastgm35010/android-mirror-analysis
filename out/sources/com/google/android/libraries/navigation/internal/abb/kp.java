package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class kp extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final kp f9248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9249b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9250c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private nx f9251d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f9252e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f9253f = 2;

    static {
        kp kpVar = new kp();
        f9248a = kpVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(kp.class, kpVar);
    }

    private kp() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f9253f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9248a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0001\u0001ဉ\u0000\u0002ᐉ\u0001", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new kp();
        }
        if (i8 == 4) {
            return new ko();
        }
        if (i8 == 5) {
            return f9248a;
        }
        if (i8 != 6) {
            this.f9253f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9249b;
        if (bcVar == null) {
            synchronized (kp.class) {
                try {
                    bcVar = f9249b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9248a);
                        f9249b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

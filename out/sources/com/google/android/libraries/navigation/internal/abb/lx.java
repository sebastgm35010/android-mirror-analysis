package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class lx extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final lx f9367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9368b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9369c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f9370d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f9371e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f9372f = 2;

    static {
        lx lxVar = new lx();
        f9367a = lxVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(lx.class, lxVar);
    }

    private lx() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f9372f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9367a, "\u0001\u0002\u0000\u0001\u0006\b\u0002\u0000\u0000\u0001\u0006ᐉ\u0005\bဉ\u0006", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new lx();
        }
        if (i8 == 4) {
            return new lw();
        }
        if (i8 == 5) {
            return f9367a;
        }
        if (i8 != 6) {
            this.f9372f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9368b;
        if (bcVar == null) {
            synchronized (lx.class) {
                try {
                    bcVar = f9368b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9367a);
                        f9368b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

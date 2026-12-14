package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class ks extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ks f14393a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f14394f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14395b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ko f14397d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f14398e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte f14399g = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14396c = 2;

    static {
        ks ksVar = new ks();
        f14393a = ksVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ks.class, ksVar);
    }

    private ks() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f14399g);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f14393a, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0001\u0001᠌\u0000\u0002ᐉ\u0001\u0003ဇ\u0002", new Object[]{"b", com.umeng.analytics.pro.bc.aL, kq.f14388a, "d", "e"});
        }
        if (i8 == 3) {
            return new ks();
        }
        if (i8 == 4) {
            return new kp();
        }
        if (i8 == 5) {
            return f14393a;
        }
        if (i8 != 6) {
            this.f14399g = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f14394f;
        if (bcVar == null) {
            synchronized (ks.class) {
                try {
                    bcVar = f14394f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f14393a);
                        f14394f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

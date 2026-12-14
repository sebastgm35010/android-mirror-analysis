package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class je extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final je f14241a;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f14242m;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14243b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f14246e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f14249h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ej f14250i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ix f14251j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public iz f14252k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f14253l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private byte f14254n = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f14244c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f14245d = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f14247f = com.google.android.libraries.navigation.internal.adh.dj.f15216a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.x f14248g = com.google.android.libraries.navigation.internal.adh.x.f15339b;

    static {
        je jeVar = new je();
        f14241a = jeVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(je.class, jeVar);
    }

    private je() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f14254n);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f14241a, "\u0001\n\u0000\u0001\u0002\r\n\u0000\u0001\u0001\u0002ည\u0003\u0003ᐉ\u0005\u0006ဈ\u0000\u0007ဈ\u0001\bဉ\u0006\t\u001b\nဉ\u0007\u000b᠌\u0002\fဇ\u0004\r᠌\b", new Object[]{"b", "g", com.umeng.analytics.pro.bc.aI, com.umeng.analytics.pro.bc.aL, "d", "j", "f", n.class, "k", "e", ja.f14221a, com.umeng.analytics.pro.bc.aM, "l", it.f14202a});
        }
        if (i8 == 3) {
            return new je();
        }
        if (i8 == 4) {
            return new iv();
        }
        if (i8 == 5) {
            return f14241a;
        }
        if (i8 != 6) {
            this.f14254n = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f14242m;
        if (bcVar == null) {
            synchronized (je.class) {
                try {
                    bcVar = f14242m;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f14241a);
                        f14242m = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

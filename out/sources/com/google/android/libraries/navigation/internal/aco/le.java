package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class le extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final le f14419a;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f14420l;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14421b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public lq f14422c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b f14423d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public lc f14424e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f14426g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.acv.ab f14427h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f14429j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.acn.t f14430k;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f14425f = com.google.android.libraries.navigation.internal.adh.dj.f15216a;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f14428i = "";

    static {
        le leVar = new le();
        f14419a = leVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(le.class, leVar);
    }

    private le() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f14419a, "\u0001\t\u0000\u0001\u0001\u0016\t\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u000bဉ\b\u000e᠌\u000b\u0010ဈ\u000f\u0012ဇ\u0010\u0013ဉ\u0011\u0015\u001b\u0016ဉ\r", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e", "g", com.google.android.libraries.navigation.internal.acn.aq.f13197a, com.umeng.analytics.pro.bc.aI, "j", "k", "f", lc.class, com.umeng.analytics.pro.bc.aM});
        }
        if (i8 == 3) {
            return new le();
        }
        if (i8 == 4) {
            return new ld();
        }
        if (i8 == 5) {
            return f14419a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f14420l;
        if (bcVar == null) {
            synchronized (le.class) {
                try {
                    bcVar = f14420l;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f14419a);
                        f14420l = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

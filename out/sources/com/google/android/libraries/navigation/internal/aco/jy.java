package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class jy extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final jy f14297a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f14298h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14299b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14300c = 6;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f14301d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f14302e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f14303f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f14304g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private jr f14305i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private jx f14306j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f14307k;

    static {
        jy jyVar = new jy();
        f14297a = jyVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(jy.class, jyVar);
    }

    private jy() {
    }

    public static /* synthetic */ void c(jy jyVar) {
        jyVar.f14299b |= 16;
        jyVar.f14307k = false;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f14297a, "\u0001\b\u0000\u0001\u0001\r\b\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003ဇ\u0005\u0006ဇ\u000b\u0007ဇ\u0004\bဇ\b\fဉ\u0002\rဉ\u0003", new Object[]{"b", com.umeng.analytics.pro.bc.aL, com.google.android.libraries.navigation.internal.acv.ak.f14764a, "d", jt.f14287a, "e", "g", "k", "f", com.umeng.analytics.pro.bc.aI, "j"});
        }
        if (i8 == 3) {
            return new jy();
        }
        if (i8 == 4) {
            return new js();
        }
        if (i8 == 5) {
            return f14297a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f14298h;
        if (bcVar == null) {
            synchronized (jy.class) {
                try {
                    bcVar = f14298h;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f14297a);
                        f14298h = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

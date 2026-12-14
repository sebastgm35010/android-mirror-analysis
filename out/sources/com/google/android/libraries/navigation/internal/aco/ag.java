package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class ag extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ag f13342a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f13343f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13344b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f13345c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f13346d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f13347e;

    static {
        ag agVar = new ag();
        f13342a = agVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ag.class, agVar);
    }

    private ag() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f13342a, "\u0001\u0003\u0000\u0001\u0001\u0005\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002᠌\u0001\u0005᠌\u0004", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", com.google.android.libraries.navigation.internal.acv.r.f14851a, "e", com.google.android.libraries.navigation.internal.acv.t.f14857a});
        }
        if (i8 == 3) {
            return new ag();
        }
        if (i8 == 4) {
            return new af();
        }
        if (i8 == 5) {
            return f13342a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f13343f;
        if (bcVar == null) {
            synchronized (ag.class) {
                try {
                    bcVar = f13343f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13342a);
                        f13343f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

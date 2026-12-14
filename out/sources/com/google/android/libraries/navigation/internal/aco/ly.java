package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class ly extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ly f14499a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f14500h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14501b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public le f14502c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f14503d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f14504e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public lx f14505f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f14506g;

    static {
        ly lyVar = new ly();
        f14499a = lyVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ly.class, lyVar);
    }

    private ly() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
        this.f14504e = "";
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f14499a, "\u0001\u0005\u0000\u0001\u0001\t\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0003᠌\u0001\u0005ဈ\u0003\bဉ\u0006\t᠌\u0007", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", lu.f14488a, "e", "f", "g", ls.f14483a});
        }
        if (i8 == 3) {
            return new ly();
        }
        if (i8 == 4) {
            return new lr();
        }
        if (i8 == 5) {
            return f14499a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f14500h;
        if (bcVar == null) {
            synchronized (ly.class) {
                try {
                    bcVar = f14500h;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f14499a);
                        f14500h = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

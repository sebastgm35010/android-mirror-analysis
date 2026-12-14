package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class ar extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ar f13380a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f13381g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13382b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f13383c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f13384d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public z f13385e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.zp.n f13386f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private byte f13387h = 2;

    static {
        ar arVar = new ar();
        f13380a = arVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ar.class, arVar);
    }

    private ar() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
        this.f13383c = "";
        this.f13384d = "";
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f13387h);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f13380a, "\u0001\u0004\u0000\u0001\u0005\b\u0004\u0000\u0000\u0000\u0005ဈ\u0003\u0006ဈ\u0004\u0007ဉ\u0005\bဉ\u0006", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e", "f"});
        }
        if (i8 == 3) {
            return new ar();
        }
        if (i8 == 4) {
            return new aq();
        }
        if (i8 == 5) {
            return f13380a;
        }
        if (i8 != 6) {
            this.f13387h = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f13381g;
        if (bcVar == null) {
            synchronized (ar.class) {
                try {
                    bcVar = f13381g;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13380a);
                        f13381g = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

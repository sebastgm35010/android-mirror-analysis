package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class ah extends com.google.android.libraries.navigation.internal.adh.be implements com.google.android.libraries.navigation.internal.adh.bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ah f13348a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f13349g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13350b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13351c;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private byte f13355h = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f13352d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f13353e = com.google.android.libraries.navigation.internal.adh.dj.f15216a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f13354f = "";

    static {
        ah ahVar = new ah();
        f13348a = ahVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ah.class, ahVar);
    }

    private ah() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f13355h);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f13348a, "\u0001\u0004\u0000\u0001\u0001\u0005\u0004\u0000\u0001\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0004ဈ\u0002\u0005\u001b", new Object[]{"b", com.umeng.analytics.pro.bc.aL, ad.f13335a, "d", "f", "e", ag.class});
        }
        if (i8 == 3) {
            return new ah();
        }
        if (i8 == 4) {
            return new ac();
        }
        if (i8 == 5) {
            return f13348a;
        }
        if (i8 != 6) {
            this.f13355h = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f13349g;
        if (bcVar == null) {
            synchronized (ah.class) {
                try {
                    bcVar = f13349g;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13348a);
                        f13349g = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

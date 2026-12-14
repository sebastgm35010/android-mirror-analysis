package com.google.android.libraries.navigation.internal.aef;

/* JADX INFO: loaded from: classes4.dex */
public final class af extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final af f16317a;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f16318k;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f16319b;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f16325h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.yu.de f16326i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.abs.b f16327j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private byte f16328l = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f16320c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f16321d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f16322e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f16323f = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f16324g = com.google.android.libraries.navigation.internal.adh.dj.f15216a;

    static {
        af afVar = new af();
        f16317a = afVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(af.class, afVar);
    }

    private af() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f16328l);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f16317a, "\u0001\b\u0000\u0001\u0001\t\b\u0000\u0001\u0001\u0001ဈ\u0000\u0003ဈ\u0001\u0004ဈ\u0003\u0005Л\u0006ဂ\u0006\u0007ဈ\u0005\bဉ\u0007\tဉ\b", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e", "g", com.google.android.libraries.navigation.internal.adf.b.class, com.umeng.analytics.pro.bc.aM, "f", com.umeng.analytics.pro.bc.aI, "j"});
        }
        if (i8 == 3) {
            return new af();
        }
        if (i8 == 4) {
            return new ae();
        }
        if (i8 == 5) {
            return f16317a;
        }
        if (i8 != 6) {
            this.f16328l = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f16318k;
        if (bcVar == null) {
            synchronized (af.class) {
                try {
                    bcVar = f16318k;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f16317a);
                        f16318k = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class id extends com.google.android.libraries.navigation.internal.adh.bi<id, ic> implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final id f14135a;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f14136n;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14137b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14138c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public bm f14140e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.zp.d f14141f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public jk f14142g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f14143h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public cm f14144i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ap f14145j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public p f14146k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.acv.x f14147l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f14148m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private byte f14149o = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f14139d = "";

    static {
        id idVar = new id();
        f14135a = idVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(id.class, idVar);
    }

    private id() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
        this.f14143h = djVar;
        this.f14148m = djVar;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f14149o);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f14135a, "\u0001\u000b\u0000\u0001\u0001\u0012\u000b\u0000\u0002\u0005\u0001᠌\u0000\u0002ဈ\u0001\u0003ဉ\u0002\u0004ဉ\u0003\u0007ᐉ\u0005\nЛ\u000bᐉ\b\fဉ\r\u000fЛ\u0011ဉ\n\u0012ᐉ\u000b", new Object[]{"b", com.umeng.analytics.pro.bc.aL, com.google.android.libraries.navigation.internal.acv.ak.f14764a, "d", "e", "f", "g", com.umeng.analytics.pro.bc.aM, ej.class, com.umeng.analytics.pro.bc.aI, "l", "m", gl.class, "j", "k"});
        }
        if (i8 == 3) {
            return new id();
        }
        if (i8 == 4) {
            return new ic();
        }
        if (i8 == 5) {
            return f14135a;
        }
        if (i8 != 6) {
            this.f14149o = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f14136n;
        if (bcVar == null) {
            synchronized (id.class) {
                try {
                    bcVar = f14136n;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f14135a);
                        f14136n = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

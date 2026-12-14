package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class gi extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final gi f12135a;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f12136o;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12137b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.x f12138c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bq f12139d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bp f12140e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f12141f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bq f12142g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f12143h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bq f12144i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f12145j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.x f12146k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bq f12147l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.x f12148m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bq f12149n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private byte f12150p = 2;

    static {
        gi giVar = new gi();
        f12135a = giVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(gi.class, giVar);
    }

    private gi() {
        com.google.android.libraries.navigation.internal.adh.x xVar = com.google.android.libraries.navigation.internal.adh.x.f15339b;
        this.f12138c = xVar;
        com.google.android.libraries.navigation.internal.adh.bj bjVar = com.google.android.libraries.navigation.internal.adh.bj.f15127a;
        this.f12139d = bjVar;
        this.f12140e = com.google.android.libraries.navigation.internal.adh.ay.f15111a;
        this.f12142g = bjVar;
        this.f12143h = -1;
        this.f12144i = bjVar;
        this.f12145j = -1;
        this.f12146k = xVar;
        this.f12147l = bjVar;
        this.f12148m = xVar;
        this.f12149n = bjVar;
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
    }

    public static /* synthetic */ void d(gi giVar) {
        giVar.f12137b |= 4;
        giVar.f12143h = 0;
    }

    public static /* synthetic */ void e(gi giVar) {
        giVar.f12137b |= 8;
        giVar.f12145j = 0;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f12150p);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f12135a, "\u0001\f\u0000\u0001\u0001\f\f\u0000\u0006\u0000\u0001ည\u0000\u0002'\u0003'\u0004'\u0005င\u0001\u0006င\u0002\u0007င\u0003\bည\u0004\t'\nည\u0005\u000b'\f$", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "g", com.umeng.analytics.pro.bc.aI, "d", "f", com.umeng.analytics.pro.bc.aM, "j", "k", "l", "m", "n", "e"});
        }
        if (i8 == 3) {
            return new gi();
        }
        if (i8 == 4) {
            return new gh();
        }
        if (i8 == 5) {
            return f12135a;
        }
        if (i8 != 6) {
            this.f12150p = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f12136o;
        if (bcVar == null) {
            synchronized (gi.class) {
                try {
                    bcVar = f12136o;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12135a);
                        f12136o = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }

    public final void c() {
        com.google.android.libraries.navigation.internal.adh.bp bpVar = this.f12140e;
        if (bpVar.c()) {
            return;
        }
        int size = bpVar.size();
        this.f12140e = bpVar.e(size == 0 ? 10 : size + size);
    }
}

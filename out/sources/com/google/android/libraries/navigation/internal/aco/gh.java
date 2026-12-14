package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class gh extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final gh f13938a;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f13939k;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13940b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public id f13941c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.zq.b f13942d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f13943e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ar f13944f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public gp f13945g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public da f13946h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public j f13947i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f13948j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private byte f13949l = 2;

    static {
        gh ghVar = new gh();
        f13938a = ghVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(gh.class, ghVar);
    }

    private gh() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
        this.f13943e = djVar;
        com.google.android.libraries.navigation.internal.adh.x xVar = com.google.android.libraries.navigation.internal.adh.x.f15339b;
        this.f13948j = djVar;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f13949l);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f13938a, "\u0001\b\u0000\u0001\u0001\u000e\b\u0000\u0002\u0003\u0001ᐉ\u0000\u0002Л\u0005ᐉ\u0003\u0007ဉ\u0004\nဉ\u0005\u000bဉ\u0007\f\u001b\u000eဉ\u0001", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "e", hz.class, "f", "g", com.umeng.analytics.pro.bc.aM, com.umeng.analytics.pro.bc.aI, "j", gn.class, "d"});
        }
        if (i8 == 3) {
            return new gh();
        }
        if (i8 == 4) {
            return new gg();
        }
        if (i8 == 5) {
            return f13938a;
        }
        if (i8 != 6) {
            this.f13949l = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f13939k;
        if (bcVar == null) {
            synchronized (gh.class) {
                try {
                    bcVar = f13939k;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13938a);
                        f13939k = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }

    public final void c() {
        com.google.android.libraries.navigation.internal.adh.bz bzVar = this.f13943e;
        if (bzVar.c()) {
            return;
        }
        this.f13943e = com.google.android.libraries.navigation.internal.adh.bi.y(bzVar);
    }
}

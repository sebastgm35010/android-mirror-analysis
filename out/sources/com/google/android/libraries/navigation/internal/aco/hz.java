package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class hz extends com.google.android.libraries.navigation.internal.adh.be implements com.google.android.libraries.navigation.internal.adh.bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final hz f14118a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f14119h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14120b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public id f14121c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public jm f14123e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public hy f14124f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public hw f14125g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private byte f14126i = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f14122d = com.google.android.libraries.navigation.internal.adh.dj.f15216a;

    static {
        hz hzVar = new hz();
        f14118a = hzVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(hz.class, hzVar);
    }

    private hz() {
        com.google.android.libraries.navigation.internal.adh.x xVar = com.google.android.libraries.navigation.internal.adh.x.f15339b;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f14126i);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f14118a, "\u0001\u0005\u0000\u0001\u0001\t\u0005\u0000\u0001\u0005\u0001ᐉ\u0001\u0002Л\u0006ᐉ\u0003\u0007ᐉ\u0005\tᐉ\u0006", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", ht.class, "e", "f", "g"});
        }
        if (i8 == 3) {
            return new hz();
        }
        if (i8 == 4) {
            return new hu();
        }
        if (i8 == 5) {
            return f14118a;
        }
        if (i8 != 6) {
            this.f14126i = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f14119h;
        if (bcVar == null) {
            synchronized (hz.class) {
                try {
                    bcVar = f14119h;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f14118a);
                        f14119h = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }

    public final void c() {
        com.google.android.libraries.navigation.internal.adh.bz bzVar = this.f14122d;
        if (bzVar.c()) {
            return;
        }
        this.f14122d = com.google.android.libraries.navigation.internal.adh.bi.y(bzVar);
    }
}

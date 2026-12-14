package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class il extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.adh.br f12318a = new ih();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final il f12319b;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f12320v;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12321c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f12322d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12323e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f12324f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f12325g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f12326h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f12327i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bq f12328j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f12329k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f12330l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f12331m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f12332n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f12333o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f12334p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f12335q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f12336r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bq f12337s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f12338t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f12339u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private byte f12340w = 2;

    static {
        il ilVar = new il();
        f12319b = ilVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(il.class, ilVar);
    }

    private il() {
        com.google.android.libraries.navigation.internal.adh.bj bjVar = com.google.android.libraries.navigation.internal.adh.bj.f15127a;
        this.f12328j = bjVar;
        this.f12334p = 1;
        this.f12336r = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
        this.f12337s = bjVar;
    }

    public static /* synthetic */ void d(il ilVar) {
        ilVar.f12321c |= 128;
        ilVar.f12330l = 1;
    }

    public static /* synthetic */ void e(il ilVar) {
        ilVar.f12321c |= 256;
        ilVar.f12331m = 1493172224;
    }

    public static /* synthetic */ void f(il ilVar) {
        ilVar.f12321c |= 512;
        ilVar.f12332n = 16;
    }

    public static /* synthetic */ void g(il ilVar) {
        ilVar.f12321c |= 1024;
        ilVar.f12333o = 16;
    }

    public static /* synthetic */ void h(il ilVar) {
        ilVar.f12321c |= 4096;
        ilVar.f12335q = true;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f12340w);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f12319b, "\u0001\u0012\u0000\u0001\u0001\u0012\u0012\u0000\u0003\u0001\u0001ဆ\u0000\u0002င\u0001\u0003ဆ\u0002\u0004င\u0003\u0005င\u0006\u0006Л\u0007ခ\r\bခ\u000e\t'\nင\u0004\u000bင\u0005\fࠞ\rင\t\u000eင\n\u000f᠌\u000b\u0010င\u0007\u0011ဆ\b\u0012ဇ\f", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e", "f", "g", "k", "r", cr.class, com.umeng.analytics.pro.bc.aO, com.umeng.analytics.pro.bc.aN, com.umeng.analytics.pro.bc.aH, com.umeng.analytics.pro.bc.aM, com.umeng.analytics.pro.bc.aI, "j", a.f11455a, "n", "o", "p", ij.f12313a, "l", "m", "q"});
        }
        if (i8 == 3) {
            return new il();
        }
        if (i8 == 4) {
            return new ii();
        }
        if (i8 == 5) {
            return f12319b;
        }
        if (i8 != 6) {
            this.f12340w = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f12320v;
        if (bcVar == null) {
            synchronized (il.class) {
                try {
                    bcVar = f12320v;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12319b);
                        f12320v = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }

    public final void c() {
        com.google.android.libraries.navigation.internal.adh.bq bqVar = this.f12328j;
        if (bqVar.c()) {
            return;
        }
        this.f12328j = com.google.android.libraries.navigation.internal.adh.bi.w(bqVar);
    }
}

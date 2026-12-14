package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class ig extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ig f14151a;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f14152k;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14153b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f14154c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f14155d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f14156e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f14157f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f14158g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f14159h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public im f14160i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f14161j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private byte f14162l = 2;

    public enum a implements com.google.android.libraries.navigation.internal.adh.bm {
        DELAY_NODATA(0),
        DELAY_HEAVY(1),
        DELAY_MEDIUM(2),
        DELAY_LIGHT(3);


        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f14168e;

        a(int i7) {
            this.f14168e = i7;
        }

        public static a b(int i7) {
            if (i7 == 0) {
                return DELAY_NODATA;
            }
            if (i7 == 1) {
                return DELAY_HEAVY;
            }
            if (i7 == 2) {
                return DELAY_MEDIUM;
            }
            if (i7 != 3) {
                return null;
            }
            return DELAY_LIGHT;
        }

        @Override // com.google.android.libraries.navigation.internal.adh.bm
        public final int a() {
            return this.f14168e;
        }

        @Override // java.lang.Enum
        public final String toString() {
            return Integer.toString(this.f14168e);
        }
    }

    static {
        ig igVar = new ig();
        f14151a = igVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ig.class, igVar);
    }

    private ig() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
        this.f14154c = djVar;
        this.f14156e = djVar;
        this.f14157f = djVar;
        this.f14158g = djVar;
        this.f14159h = djVar;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f14162l);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f14151a, "\u0001\u0007\u0000\u0001\u0001\f\u0007\u0000\u0005\u0004\u0001\u001b\u0002Л\u0003᠌\u0005\u0004Л\u0006ဉ\u0004\bЛ\fЛ", new Object[]{"b", com.umeng.analytics.pro.bc.aL, gt.class, "e", ej.class, "j", Cif.f14150a, "f", ej.class, com.umeng.analytics.pro.bc.aI, "g", ej.class, com.umeng.analytics.pro.bc.aM, ej.class});
        }
        if (i8 == 3) {
            return new ig();
        }
        if (i8 == 4) {
            return new ie();
        }
        if (i8 == 5) {
            return f14151a;
        }
        if (i8 != 6) {
            this.f14162l = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f14152k;
        if (bcVar == null) {
            synchronized (ig.class) {
                try {
                    bcVar = f14152k;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f14151a);
                        f14152k = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }

    public final void c() {
        com.google.android.libraries.navigation.internal.adh.bz bzVar = this.f14154c;
        if (bzVar.c()) {
            return;
        }
        this.f14154c = com.google.android.libraries.navigation.internal.adh.bi.y(bzVar);
    }
}

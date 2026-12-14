package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class ej extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ej f13728a;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f13729z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13730b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f13732d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f13735g;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.acn.aj f13739k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.zp.r f13740l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.zp.r f13741m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f13742n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f13743o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f13744p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f13745q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.acn.z f13746r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.acn.z f13747s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f13748t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f13749u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ah f13750v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public ah f13751w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f13752x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public fr f13753y;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13731c = 0;
    private byte A = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f13733e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f13734f = 2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f13736h = "";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f13737i = "";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f13738j = "";

    public enum a implements com.google.android.libraries.navigation.internal.adh.bm {
        ALERT(0),
        WARNING(1),
        INFORMATION(2),
        CRITICAL(3);


        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f13759e;

        a(int i7) {
            this.f13759e = i7;
        }

        public static a b(int i7) {
            if (i7 == 0) {
                return ALERT;
            }
            if (i7 == 1) {
                return WARNING;
            }
            if (i7 == 2) {
                return INFORMATION;
            }
            if (i7 != 3) {
                return null;
            }
            return CRITICAL;
        }

        @Override // com.google.android.libraries.navigation.internal.adh.bm
        public final int a() {
            return this.f13759e;
        }

        @Override // java.lang.Enum
        public final String toString() {
            return Integer.toString(this.f13759e);
        }
    }

    static {
        ej ejVar = new ej();
        f13728a = ejVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ej.class, ejVar);
    }

    private ej() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
        this.f13742n = djVar;
        this.f13743o = djVar;
        this.f13744p = djVar;
        this.f13745q = djVar;
        this.f13748t = "";
        this.f13749u = 127;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.A);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f13728a, "\u0001\u001e\u0001\u0001\u0001 \u001e\u0000\u0004\n\u0001᠌\u0002\u0002ဈ\u0004\u0003ဈ\u0005\u0004ဈ\u0006\u0005ဉ\u0007\u0007ဉ\t\bဉ\n\t᠌\u0003\nဉ\f\u000bဉ\r\fဈ\u000e\r᠌\u000f\u000eᐉ\u0010\u000fᐉ\u0011\u0010᠌\u0012\u0011ᐉ\u0013\u0012<\u0000\u0014Л\u0015Л\u0016м\u0000\u0017<\u0000\u0018Л\u0019м\u0000\u001aЛ\u001b<\u0000\u001c<\u0000\u001d<\u0000\u001eм\u0000\u001f<\u0000 ဈ\u0001", new Object[]{"d", com.umeng.analytics.pro.bc.aL, "b", "f", ei.f13727a, com.umeng.analytics.pro.bc.aM, com.umeng.analytics.pro.bc.aI, "j", "k", "l", "m", "g", fm.f13856a, "r", com.umeng.analytics.pro.bc.aH, com.umeng.analytics.pro.bc.aO, com.umeng.analytics.pro.bc.aN, dl.f13650a, com.umeng.analytics.pro.bc.aK, "w", "x", ek.f13760a, "y", eo.class, "n", gl.class, "p", gl.class, ff.class, eq.class, "o", gl.class, fl.class, "q", gl.class, dz.class, fh.class, dx.class, ed.class, eh.class, "e"});
        }
        if (i8 == 3) {
            return new ej();
        }
        if (i8 == 4) {
            return new dv();
        }
        if (i8 == 5) {
            return f13728a;
        }
        if (i8 != 6) {
            this.A = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f13729z;
        if (bcVar == null) {
            synchronized (ej.class) {
                try {
                    bcVar = f13729z;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13728a);
                        f13729z = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class hc extends com.google.android.libraries.navigation.internal.adh.be implements com.google.android.libraries.navigation.internal.adh.bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final hc f12202a;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f12203n;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12204b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public hk f12205c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public df f12206d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public hg f12207e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f12208f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f12209g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.acn.d f12210h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.acn.d f12211i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.acn.d f12212j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f12213k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f12214l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f12215m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private byte f12216o = 2;

    static {
        hc hcVar = new hc();
        f12202a = hcVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(hc.class, hcVar);
    }

    private hc() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f12216o);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f12202a, "\u0001\u000b\u0000\u0001\u0001\f\u000b\u0000\u0000\u0001\u0001ဉ\u0000\u0002ᐉ\u0001\u0003ဉ\u0002\u0004စ\u0003\u0005ဉ\u0005\u0007ဉ\u0006\bင\b\tင\t\nဇ\n\u000bဉ\u0007\fင\u0004", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e", "f", com.umeng.analytics.pro.bc.aM, com.umeng.analytics.pro.bc.aI, "k", "l", "m", "j", "g"});
        }
        if (i8 == 3) {
            return new hc();
        }
        if (i8 == 4) {
            return new hb();
        }
        if (i8 == 5) {
            return f12202a;
        }
        if (i8 != 6) {
            this.f12216o = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f12203n;
        if (bcVar == null) {
            synchronized (hc.class) {
                try {
                    bcVar = f12203n;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12202a);
                        f12203n = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

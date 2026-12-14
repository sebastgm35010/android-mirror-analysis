package com.google.android.libraries.navigation.internal.aef;

/* JADX INFO: loaded from: classes4.dex */
public final class t extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t f17652a;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f17653p;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17654b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f17655c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f17656d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f17657e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f17658f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f17659g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.acg.ab f17660h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f17662j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.abd.bw f17663k;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f17661i = "";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f17664l = "";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f17665m = "";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f17666n = "";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f17667o = "";

    static {
        t tVar = new t();
        f17652a = tVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(t.class, tVar);
    }

    private t() {
    }

    public static /* synthetic */ void e(t tVar) {
        tVar.f17654b |= 1;
        tVar.f17655c = true;
    }

    public static /* synthetic */ void g(t tVar) {
        tVar.f17654b |= 8;
        tVar.f17658f = true;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f17652a, "\u0001\r\u0000\u0001\u0001\r\r\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဇ\u0003\u0004ဉ\u0005\u0005ဈ\u0006\u0006ဇ\u0004\u0007ဇ\u0007\bဉ\b\tဇ\u0002\nဈ\t\u000bဈ\n\fဈ\u000b\rဈ\f", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "f", com.umeng.analytics.pro.bc.aM, com.umeng.analytics.pro.bc.aI, "g", "j", "k", "e", "l", "m", "n", "o"});
        }
        if (i8 == 3) {
            return new t();
        }
        if (i8 == 4) {
            return new s();
        }
        if (i8 == 5) {
            return f17652a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f17653p;
        if (bcVar == null) {
            synchronized (t.class) {
                try {
                    bcVar = f17653p;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17652a);
                        f17653p = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

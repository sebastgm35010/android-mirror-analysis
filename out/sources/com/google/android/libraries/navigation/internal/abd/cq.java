package com.google.android.libraries.navigation.internal.abd;

/* JADX INFO: loaded from: classes4.dex */
public final class cq extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final cq f10106a;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f10107m;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f10108b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f10109c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f10110d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public cp f10111e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f10112f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f10113g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f10114h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f10115i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f10116j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f10117k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f10118l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f10119n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f10120o;

    static {
        cq cqVar = new cq();
        f10106a = cqVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(cq.class, cqVar);
    }

    private cq() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f10106a, "\u0001\n\u0000\u0002\u0007`\n\u0000\u0000\u0000\u0007ဇ\u0007\bဇ\b\fဇ\u000b\u000fဇ\u000e\u001fဇ!!ဇ##ဇ%(ဇ),ဇ+`ဇ.", new Object[]{"n", "o", "b", com.umeng.analytics.pro.bc.aL, "d", "f", "g", com.umeng.analytics.pro.bc.aM, com.umeng.analytics.pro.bc.aI, "j", "k", "l"});
        }
        if (i8 == 3) {
            return new cq();
        }
        if (i8 == 4) {
            return new ch();
        }
        if (i8 == 5) {
            return f10106a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f10107m;
        if (bcVar == null) {
            synchronized (cq.class) {
                try {
                    bcVar = f10107m;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10106a);
                        f10107m = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

package com.google.android.libraries.navigation.internal.yu;

/* JADX INFO: loaded from: classes4.dex */
public final class cb extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final cb f41117a;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f41118n;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f41119b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f41120c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f41121d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f41122e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f41123f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ag f41124g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ag f41125h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f41126i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f41127j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ag f41128k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f41129l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f41130m;

    static {
        cb cbVar = new cb();
        f41117a = cbVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(cb.class, cbVar);
    }

    private cb() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f41117a, "\u0001\u000b\u0000\u0001\u0001\u000b\u000b\u0000\u0000\u0000\u0001ဂ\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005ဉ\u0004\u0006ဉ\u0005\u0007င\u0006\bင\u0007\tဉ\b\nင\t\u000bင\n", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e", "f", "g", com.umeng.analytics.pro.bc.aM, com.umeng.analytics.pro.bc.aI, "j", "k", "l", "m"});
        }
        if (i8 == 3) {
            return new cb();
        }
        if (i8 == 4) {
            return new ca();
        }
        if (i8 == 5) {
            return f41117a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f41118n;
        if (bcVar == null) {
            synchronized (cb.class) {
                try {
                    bcVar = f41118n;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f41117a);
                        f41118n = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

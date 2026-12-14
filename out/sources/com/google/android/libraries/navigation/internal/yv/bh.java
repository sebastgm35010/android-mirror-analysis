package com.google.android.libraries.navigation.internal.yv;

/* JADX INFO: loaded from: classes4.dex */
public final class bh extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bh f41525a;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f41526u;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f41527b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f41528c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f41529d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f41530e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f41531f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f41532g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f41533h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f41534i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f41535j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f41536k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f41537l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f41538m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f41539n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f41540o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f41541p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f41542q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f41543r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public fd f41544s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f41545t;

    static {
        bh bhVar = new bh();
        f41525a = bhVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bh.class, bhVar);
    }

    private bh() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f41525a, "\u0001\u0012\u0000\u0001\u0001\u001d\u0012\u0000\u0000\u0000\u0001᠌\u0000\u0002ဇ\u0001\u0003ဂ\u0002\u0005ဏ\u0003\u0006ဏ\u0004\u0007ဏ\u0006\bဏ\u0007\t᠌\b\nဇ\t\u000bဏ\n\fဏ\u000b\r᠌\f\u000eဏ\r\u000fဏ\u000e\u0010ဉ\u0010\u0011င\u0011\u001cဂ\u0005\u001dဏ\u000f", new Object[]{"b", com.umeng.analytics.pro.bc.aL, cm.f41619a, "d", "e", "f", "g", com.umeng.analytics.pro.bc.aI, "j", "k", com.google.android.libraries.navigation.internal.acv.ak.f14764a, "l", "m", "n", "o", be.f41520a, "p", "q", com.umeng.analytics.pro.bc.aH, com.umeng.analytics.pro.bc.aO, com.umeng.analytics.pro.bc.aM, "r"});
        }
        if (i8 == 3) {
            return new bh();
        }
        if (i8 == 4) {
            return new bg();
        }
        if (i8 == 5) {
            return f41525a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f41526u;
        if (bcVar == null) {
            synchronized (bh.class) {
                try {
                    bcVar = f41526u;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f41525a);
                        f41526u = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

package com.google.android.libraries.navigation.internal.abd;

/* JADX INFO: loaded from: classes4.dex */
public final class bh extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bh f9993a;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9994q;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f9995b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f9996c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f9997d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f9998e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f9999f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f10000g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f10001h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f10002i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f10003j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f10004k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f10005l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f10006m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f10007n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f10008o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f10009p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f10010r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f10011s;

    static {
        bh bhVar = new bh();
        f9993a = bhVar;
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
            return new com.google.android.libraries.navigation.internal.adh.dk(f9993a, "\u0001\u000f\u0000\u0002\u0001.\u000f\u0000\u0000\u0000\u0001ဇ\u0000\u0003ဇ\u0001\u0004ဇ\u0002\u0005ဇ\u0005\u0007ဇ\u0007\tဇ\t\n᠌\n\u0011ဇ\u0013\u0015ဇ\u0003\u001fဇ\u001f\"ဇ\"'ဇ&(ဇ')ဇ(.ဇ-", new Object[]{"r", com.umeng.analytics.pro.bc.aH, "b", com.umeng.analytics.pro.bc.aL, "d", "f", "g", com.umeng.analytics.pro.bc.aM, com.umeng.analytics.pro.bc.aI, be.f9987a, "j", "e", "k", "l", "m", "n", "o", "p"});
        }
        if (i8 == 3) {
            return new bh();
        }
        if (i8 == 4) {
            return new bg();
        }
        if (i8 == 5) {
            return f9993a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9994q;
        if (bcVar == null) {
            synchronized (bh.class) {
                try {
                    bcVar = f9994q;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9993a);
                        f9994q = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

package com.google.android.libraries.navigation.internal.aef;

/* JADX INFO: loaded from: classes4.dex */
public final class lc extends com.google.android.libraries.navigation.internal.adh.be implements com.google.android.libraries.navigation.internal.adh.bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final lc f17489a;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f17490n;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17491b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f17492c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f17493d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f17494e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.acn.al f17495f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f17496g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f17497h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f17498i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.yu.ai f17499j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.yu.au f17500k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public fa f17501l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public eb f17502m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private mi f17503o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.afg.o f17504p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private byte f17505q = 2;

    static {
        lc lcVar = new lc();
        f17489a = lcVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(lc.class, lcVar);
    }

    private lc() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
        this.f17492c = djVar;
        this.f17494e = "";
        this.f17496g = djVar;
        this.f17498i = djVar;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f17505q);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f17489a, "\u0001\r\u0000\u0001\u0001!\r\u0000\u0003\u0007\u0001\u001b\u0002ဂ\u0000\u0003ᐉ\u0002\u0004ᐉ\u0007\u0005ဈ\u0001\u0011ဉ\b\u0014ᐉ\u000b\u0016ᐉ\r\u0019ᐉ\u0010\u001dЛ\u001eဇ\u0005 Л!ဉ\u0006", new Object[]{"b", com.umeng.analytics.pro.bc.aL, com.google.android.libraries.navigation.internal.ado.h.class, "d", "f", "k", "e", "l", "o", "m", "p", "g", mm.class, com.umeng.analytics.pro.bc.aM, com.umeng.analytics.pro.bc.aI, bg.class, "j"});
        }
        if (i8 == 3) {
            return new lc();
        }
        if (i8 == 4) {
            return new lb();
        }
        if (i8 == 5) {
            return f17489a;
        }
        if (i8 != 6) {
            this.f17505q = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f17490n;
        if (bcVar == null) {
            synchronized (lc.class) {
                try {
                    bcVar = f17490n;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17489a);
                        f17490n = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class fe extends com.google.android.libraries.navigation.internal.adh.be implements com.google.android.libraries.navigation.internal.adh.bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final fe f12014a;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f12015r;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12016b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f12018d;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f12023i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f12024j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f12025k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f12026l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f12027m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f12028n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f12029o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f12030p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public fq f12031q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private byte f12032s = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.x f12017c = com.google.android.libraries.navigation.internal.adh.x.f15339b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bq f12019e = com.google.android.libraries.navigation.internal.adh.bj.f15127a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bt f12020f = com.google.android.libraries.navigation.internal.adh.cm.f15173a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f12021g = 1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f12022h = 1;

    static {
        fe feVar = new fe();
        f12014a = feVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(fe.class, feVar);
    }

    private fe() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
        this.f12027m = -1;
        this.f12028n = -1L;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f12032s);
        }
        if (i8 == 2) {
            com.google.android.libraries.navigation.internal.adh.bo boVar = fc.f12007a;
            return new com.google.android.libraries.navigation.internal.adh.dk(f12014a, "\u0001\u000f\u0000\u0001\u0001\u0011\u000f\u0000\u0002\u0001\u0001ည\u0000\u0002'\u0003င\b\u0004င\n\u0005ဆ\u000b\u0006᠌\u0002\u0007င\u0001\b᠌\u0003\nင\u0005\u000bဂ\t\f%\rင\u0006\u000eင\u0007\u000f᠌\u0004\u0011ᐉ\r", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "e", "m", "o", "p", "g", boVar, "d", com.umeng.analytics.pro.bc.aM, boVar, "j", "n", "f", "k", "l", com.umeng.analytics.pro.bc.aI, cy.f11751a, "q"});
        }
        if (i8 == 3) {
            return new fe();
        }
        if (i8 == 4) {
            return new fb();
        }
        if (i8 == 5) {
            return f12014a;
        }
        if (i8 != 6) {
            this.f12032s = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f12015r;
        if (bcVar == null) {
            synchronized (fe.class) {
                try {
                    bcVar = f12015r;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12014a);
                        f12015r = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

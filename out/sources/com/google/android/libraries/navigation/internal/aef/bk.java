package com.google.android.libraries.navigation.internal.aef;

/* JADX INFO: loaded from: classes4.dex */
public final class bk extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bk f16477a;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f16478j;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f16479b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f16480c;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f16485h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f16487k;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f16481d = 10.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f16482e = 10.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f16483f = 3000;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f16484g = 3000;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f16486i = 25000;

    static {
        bk bkVar = new bk();
        f16477a = bkVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bk.class, bkVar);
    }

    private bk() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f16477a, "\u0001\b\u0000\u0001\u0001\u000b\b\u0000\u0000\u0000\u0001ခ\u0000\u0002ခ\u0001\u0006ခ\u0004\u0007ခ\u0005\bင\u0006\tင\u0007\nဇ\b\u000bင\t", new Object[]{"k", "b", com.umeng.analytics.pro.bc.aL, "d", "e", "f", "g", com.umeng.analytics.pro.bc.aM, com.umeng.analytics.pro.bc.aI});
        }
        if (i8 == 3) {
            return new bk();
        }
        if (i8 == 4) {
            return new bj();
        }
        if (i8 == 5) {
            return f16477a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f16478j;
        if (bcVar == null) {
            synchronized (bk.class) {
                try {
                    bcVar = f16478j;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f16477a);
                        f16478j = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

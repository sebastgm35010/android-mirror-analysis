package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class lg extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final lg f9302a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9303h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9304b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f9305c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f9306d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9307e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9308f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public lf f9309g;

    static {
        lg lgVar = new lg();
        f9302a = lgVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(lg.class, lgVar);
    }

    private lg() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9302a, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003င\u0002\u0004င\u0003\u0005ဉ\u0004", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e", "f", "g"});
        }
        if (i8 == 3) {
            return new lg();
        }
        if (i8 == 4) {
            return new ld();
        }
        if (i8 == 5) {
            return f9302a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9303h;
        if (bcVar == null) {
            synchronized (lg.class) {
                try {
                    bcVar = f9303h;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9302a);
                        f9303h = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

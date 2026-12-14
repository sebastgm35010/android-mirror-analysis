package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class gg extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final gg f12127a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f12128h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12129b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12130c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f12131d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12132e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f12133f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f12134g;

    static {
        gg ggVar = new gg();
        f12127a = ggVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(gg.class, ggVar);
    }

    private gg() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f12127a, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဆ\u0000\u0002င\u0001\u0003ဆ\u0002\u0004င\u0003\u0005င\u0004", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e", "f", "g"});
        }
        if (i8 == 3) {
            return new gg();
        }
        if (i8 == 4) {
            return new gf();
        }
        if (i8 == 5) {
            return f12127a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f12128h;
        if (bcVar == null) {
            synchronized (gg.class) {
                try {
                    bcVar = f12128h;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12127a);
                        f12128h = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

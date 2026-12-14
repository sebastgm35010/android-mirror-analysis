package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class ch extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ch f11671a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f11672h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11673b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11674c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11675d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11676e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11677f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f11678g;

    static {
        ch chVar = new ch();
        f11671a = chVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ch.class, chVar);
    }

    private ch() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f11671a, "\u0001\u0005\u0000\u0001\u0001\u0006\u0005\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0006င\u0005", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e", "f", "g"});
        }
        if (i8 == 3) {
            return new ch();
        }
        if (i8 == 4) {
            return new cf();
        }
        if (i8 == 5) {
            return f11671a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f11672h;
        if (bcVar == null) {
            synchronized (ch.class) {
                try {
                    bcVar = f11672h;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11671a);
                        f11672h = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

package com.google.android.libraries.navigation.internal.yu;

/* JADX INFO: loaded from: classes4.dex */
public final class ae extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ae f40955a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f40956g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f40957b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f40958c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f40959d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f40960e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f40961f;

    static {
        ae aeVar = new ae();
        f40955a = aeVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ae.class, aeVar);
    }

    private ae() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f40955a, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001င\u0000\u0002ခ\u0001\u0003ခ\u0002\u0004ခ\u0003", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e", "f"});
        }
        if (i8 == 3) {
            return new ae();
        }
        if (i8 == 4) {
            return new ad();
        }
        if (i8 == 5) {
            return f40955a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f40956g;
        if (bcVar == null) {
            synchronized (ae.class) {
                try {
                    bcVar = f40956g;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f40955a);
                        f40956g = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

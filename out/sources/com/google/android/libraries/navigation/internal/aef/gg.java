package com.google.android.libraries.navigation.internal.aef;

/* JADX INFO: loaded from: classes4.dex */
public final class gg extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final gg f16977a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f16978d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f16979b = 1.5f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f16980c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f16981e;

    static {
        gg ggVar = new gg();
        f16977a = ggVar;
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
            return new com.google.android.libraries.navigation.internal.adh.dk(f16977a, "\u0001\u0002\u0000\u0001\u0001\u0005\u0002\u0000\u0000\u0000\u0001ခ\u0000\u0005ခ\u0004", new Object[]{"e", "b", com.umeng.analytics.pro.bc.aL});
        }
        if (i8 == 3) {
            return new gg();
        }
        if (i8 == 4) {
            return new gf();
        }
        if (i8 == 5) {
            return f16977a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f16978d;
        if (bcVar == null) {
            synchronized (gg.class) {
                try {
                    bcVar = f16978d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f16977a);
                        f16978d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

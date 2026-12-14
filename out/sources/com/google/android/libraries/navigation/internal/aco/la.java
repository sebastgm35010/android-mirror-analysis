package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class la extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final la f14413a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f14414d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14415b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f14416c;

    static {
        la laVar = new la();
        f14413a = laVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(la.class, laVar);
    }

    private la() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f14413a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဇ\u0000", new Object[]{"b", com.umeng.analytics.pro.bc.aL});
        }
        if (i8 == 3) {
            return new la();
        }
        if (i8 == 4) {
            return new kz();
        }
        if (i8 == 5) {
            return f14413a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f14414d;
        if (bcVar == null) {
            synchronized (la.class) {
                try {
                    bcVar = f14414d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f14413a);
                        f14414d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class gf extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final gf f13934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f13935b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f13936c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private jy f13937d;

    static {
        gf gfVar = new gf();
        f13934a = gfVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(gf.class, gfVar);
    }

    private gf() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
        com.google.android.libraries.navigation.internal.adh.bj bjVar = com.google.android.libraries.navigation.internal.adh.bj.f15127a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f13934a, "\u0001\u0001\u0000\u0001\u0014\u0014\u0001\u0000\u0000\u0000\u0014ဉ\u0000", new Object[]{com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new gf();
        }
        if (i8 == 4) {
            return new fu();
        }
        if (i8 == 5) {
            return f13934a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f13935b;
        if (bcVar == null) {
            synchronized (gf.class) {
                try {
                    bcVar = f13935b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13934a);
                        f13935b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

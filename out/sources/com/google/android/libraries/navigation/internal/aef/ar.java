package com.google.android.libraries.navigation.internal.aef;

/* JADX INFO: loaded from: classes4.dex */
public final class ar extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ar f16386a;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f16387i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f16388b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f16389c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f16390d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f16391e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f16392f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f16393g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public aq f16394h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f16395j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f16396k;

    static {
        ar arVar = new ar();
        f16386a = arVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ar.class, arVar);
    }

    private ar() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f16386a, "\u0001\u0007\u0000\u0002\\}\u0007\u0000\u0000\u0000\\ဇ\u0002`ဇ\u0005kဇ\u0019qဇ\u001atဇ\u0011|ဉ+}ဇ\u0013", new Object[]{"j", "k", "b", com.umeng.analytics.pro.bc.aL, "f", "g", "d", com.umeng.analytics.pro.bc.aM, "e"});
        }
        if (i8 == 3) {
            return new ar();
        }
        if (i8 == 4) {
            return new am();
        }
        if (i8 == 5) {
            return f16386a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f16387i;
        if (bcVar == null) {
            synchronized (ar.class) {
                try {
                    bcVar = f16387i;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f16386a);
                        f16387i = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

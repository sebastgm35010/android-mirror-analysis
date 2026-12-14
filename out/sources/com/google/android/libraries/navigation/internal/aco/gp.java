package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class gp extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final gp f13987a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f13988e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13989b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13990c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f13991d;

    static {
        gp gpVar = new gp();
        f13987a = gpVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(gp.class, gpVar);
    }

    private gp() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f13987a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new gp();
        }
        if (i8 == 4) {
            return new go();
        }
        if (i8 == 5) {
            return f13987a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f13988e;
        if (bcVar == null) {
            synchronized (gp.class) {
                try {
                    bcVar = f13988e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13987a);
                        f13988e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

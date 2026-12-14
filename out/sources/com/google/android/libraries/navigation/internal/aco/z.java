package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class z extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z f14544a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f14545d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14546b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14547c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f14548e;

    static {
        z zVar = new z();
        f14544a = zVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(z.class, zVar);
    }

    private z() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f14544a, "\u0001\u0002\u0000\u0001\u0002\u0006\u0002\u0000\u0000\u0000\u0002င\u0001\u0006᠌\u0005", new Object[]{"e", "b", com.umeng.analytics.pro.bc.aL, x.f14538a});
        }
        if (i8 == 3) {
            return new z();
        }
        if (i8 == 4) {
            return new w();
        }
        if (i8 == 5) {
            return f14544a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f14545d;
        if (bcVar == null) {
            synchronized (z.class) {
                try {
                    bcVar = f14545d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f14544a);
                        f14545d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

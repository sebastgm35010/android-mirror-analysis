package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class pb extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final pb f9606a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9607d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9608b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.x f9609c = com.google.android.libraries.navigation.internal.adh.x.f15339b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nz f9610e;

    static {
        pb pbVar = new pb();
        f9606a = pbVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(pb.class, pbVar);
    }

    private pb() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9606a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ည\u0000\u0002ဉ\u0001", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "e"});
        }
        if (i8 == 3) {
            return new pb();
        }
        if (i8 == 4) {
            return new pa();
        }
        if (i8 == 5) {
            return f9606a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9607d;
        if (bcVar == null) {
            synchronized (pb.class) {
                try {
                    bcVar = f9607d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9606a);
                        f9607d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

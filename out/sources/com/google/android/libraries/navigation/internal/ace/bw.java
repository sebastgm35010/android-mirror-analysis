package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class bw extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bw f11642a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f11643e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11644b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f11645c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11646d;

    static {
        bw bwVar = new bw();
        f11642a = bwVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bw.class, bwVar);
    }

    private bw() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f11642a, "\u0001\u0002\u0000\u0001\u0001\u0003\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0003င\u0001", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new bw();
        }
        if (i8 == 4) {
            return new bv();
        }
        if (i8 == 5) {
            return f11642a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f11643e;
        if (bcVar == null) {
            synchronized (bw.class) {
                try {
                    bcVar = f11643e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11642a);
                        f11643e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

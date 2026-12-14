package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class hf extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final hf f12217a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f12218d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12219b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12220c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f12221e;

    static {
        hf hfVar = new hf();
        f12217a = hfVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(hf.class, hfVar);
    }

    private hf() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f12217a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001", new Object[]{"e", "b", com.umeng.analytics.pro.bc.aL});
        }
        if (i8 == 3) {
            return new hf();
        }
        if (i8 == 4) {
            return new he();
        }
        if (i8 == 5) {
            return f12217a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f12218d;
        if (bcVar == null) {
            synchronized (hf.class) {
                try {
                    bcVar = f12218d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12217a);
                        f12218d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

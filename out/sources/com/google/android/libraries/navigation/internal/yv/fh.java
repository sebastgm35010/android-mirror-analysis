package com.google.android.libraries.navigation.internal.yv;

/* JADX INFO: loaded from: classes4.dex */
public final class fh extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final fh f41877a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f41878g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f41879b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f41880c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f41881d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f41882e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f41883f;

    static {
        fh fhVar = new fh();
        f41877a = fhVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(fh.class, fhVar);
    }

    private fh() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f41877a, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e", "f"});
        }
        if (i8 == 3) {
            return new fh();
        }
        if (i8 == 4) {
            return new fg();
        }
        if (i8 == 5) {
            return f41877a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f41878g;
        if (bcVar == null) {
            synchronized (fh.class) {
                try {
                    bcVar = f41878g;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f41877a);
                        f41878g = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

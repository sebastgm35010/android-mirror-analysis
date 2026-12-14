package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class iz extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final iz f12365a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f12366e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12367b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12368c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f12369d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f12370f;

    static {
        iz izVar = new iz();
        f12365a = izVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(iz.class, izVar);
    }

    private iz() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f12365a, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002", new Object[]{"f", "b", com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new iz();
        }
        if (i8 == 4) {
            return new iy();
        }
        if (i8 == 5) {
            return f12365a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f12366e;
        if (bcVar == null) {
            synchronized (iz.class) {
                try {
                    bcVar = f12366e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12365a);
                        f12366e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

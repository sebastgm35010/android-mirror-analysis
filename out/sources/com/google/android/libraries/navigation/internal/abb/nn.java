package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class nn extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final nn f9489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9490b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9491c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private nz f9492d;

    static {
        nn nnVar = new nn();
        f9489a = nnVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(nn.class, nnVar);
    }

    private nn() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9489a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new nn();
        }
        if (i8 == 4) {
            return new nm();
        }
        if (i8 == 5) {
            return f9489a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9490b;
        if (bcVar == null) {
            synchronized (nn.class) {
                try {
                    bcVar = f9490b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9489a);
                        f9490b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

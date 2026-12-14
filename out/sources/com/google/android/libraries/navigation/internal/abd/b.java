package com.google.android.libraries.navigation.internal.abd;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f9977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9978b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9979c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private at f9980d;

    static {
        b bVar = new b();
        f9977a = bVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(b.class, bVar);
    }

    private b() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9977a, "\u0001\u0001\u0000\u0001\u0003\u0003\u0001\u0000\u0000\u0000\u0003ဉ\u0002", new Object[]{com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new b();
        }
        if (i8 == 4) {
            return new a();
        }
        if (i8 == 5) {
            return f9977a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9978b;
        if (bcVar == null) {
            synchronized (b.class) {
                try {
                    bcVar = f9978b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9977a);
                        f9978b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

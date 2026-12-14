package com.google.android.libraries.navigation.internal.yu;

/* JADX INFO: loaded from: classes4.dex */
public final class aa extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final aa f40942a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f40943f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f40944b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f40945c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f40946d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f40947e = 1;

    static {
        aa aaVar = new aa();
        f40942a = aaVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(aa.class, aaVar);
    }

    private aa() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f40942a, "\u0001\u0003\u0000\u0001\u0002\u0004\u0003\u0000\u0000\u0000\u0002င\u0001\u0003င\u0002\u0004᠌\u0003", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e", com.google.android.libraries.navigation.internal.acv.ac.f14745a});
        }
        if (i8 == 3) {
            return new aa();
        }
        if (i8 == 4) {
            return new z();
        }
        if (i8 == 5) {
            return f40942a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f40943f;
        if (bcVar == null) {
            synchronized (aa.class) {
                try {
                    bcVar = f40943f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f40942a);
                        f40943f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class du extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final du f13697a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f13698e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13699b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13700c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f13701d;

    static {
        du duVar = new du();
        f13697a = duVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(du.class, duVar);
    }

    private du() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f13697a, "\u0001\u0002\u0000\u0001\u0002\u0003\u0002\u0000\u0000\u0000\u0002᠌\u0000\u0003ဇ\u0001", new Object[]{"b", com.umeng.analytics.pro.bc.aL, ds.f13688a, "d"});
        }
        if (i8 == 3) {
            return new du();
        }
        if (i8 == 4) {
            return new dr();
        }
        if (i8 == 5) {
            return f13697a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f13698e;
        if (bcVar == null) {
            synchronized (du.class) {
                try {
                    bcVar = f13698e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13697a);
                        f13698e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

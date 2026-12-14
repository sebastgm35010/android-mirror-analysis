package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class eo extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final eo f13777a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f13778e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13779b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13780c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f13781d;

    static {
        eo eoVar = new eo();
        f13777a = eoVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(eo.class, eoVar);
    }

    private eo() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f13777a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new eo();
        }
        if (i8 == 4) {
            return new en();
        }
        if (i8 == 5) {
            return f13777a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f13778e;
        if (bcVar == null) {
            synchronized (eo.class) {
                try {
                    bcVar = f13778e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13777a);
                        f13778e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

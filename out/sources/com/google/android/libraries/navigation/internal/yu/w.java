package com.google.android.libraries.navigation.internal.yu;

/* JADX INFO: loaded from: classes4.dex */
public final class w extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final w f41429a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f41430e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f41431b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f41432c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f41433d;

    static {
        w wVar = new w();
        f41429a = wVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(w.class, wVar);
    }

    private w() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f41429a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002᠌\u0001", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", u.f41420a});
        }
        if (i8 == 3) {
            return new w();
        }
        if (i8 == 4) {
            return new t();
        }
        if (i8 == 5) {
            return f41429a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f41430e;
        if (bcVar == null) {
            synchronized (w.class) {
                try {
                    bcVar = f41430e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f41429a);
                        f41430e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

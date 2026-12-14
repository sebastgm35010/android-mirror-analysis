package com.google.android.libraries.navigation.internal.yv;

/* JADX INFO: loaded from: classes4.dex */
public final class cd extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final cd f41585a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f41586e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f41587b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f41588c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f41589d;

    static {
        cd cdVar = new cd();
        f41585a = cdVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(cd.class, cdVar);
    }

    private cd() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f41585a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"b", com.umeng.analytics.pro.bc.aL, com.google.android.libraries.navigation.internal.acr.x.f14703a, "d", com.google.android.libraries.navigation.internal.acr.v.f14695a});
        }
        if (i8 == 3) {
            return new cd();
        }
        if (i8 == 4) {
            return new cc();
        }
        if (i8 == 5) {
            return f41585a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f41586e;
        if (bcVar == null) {
            synchronized (cd.class) {
                try {
                    bcVar = f41586e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f41585a);
                        f41586e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

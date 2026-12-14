package com.google.android.libraries.navigation.internal.yu;

/* JADX INFO: loaded from: classes4.dex */
public final class o extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f41406a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f41407f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f41408b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f41409c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f41410d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f41411e;

    static {
        o oVar = new o();
        f41406a = oVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(o.class, oVar);
    }

    private o() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f41406a, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003င\u0002", new Object[]{"b", com.umeng.analytics.pro.bc.aL, com.google.android.libraries.navigation.internal.aef.i.f17186a, "d", com.google.android.libraries.navigation.internal.aef.bb.f16455a, "e"});
        }
        if (i8 == 3) {
            return new o();
        }
        if (i8 == 4) {
            return new n();
        }
        if (i8 == 5) {
            return f41406a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f41407f;
        if (bcVar == null) {
            synchronized (o.class) {
                try {
                    bcVar = f41407f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f41406a);
                        f41407f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

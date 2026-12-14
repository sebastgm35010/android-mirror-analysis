package com.google.android.libraries.navigation.internal.yu;

/* JADX INFO: loaded from: classes4.dex */
public final class y extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y f41434a;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f41435i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f41436b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f41437c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public o f41438d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public cs f41439e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public aq f41440f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public be f41441g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.ys.d f41442h;

    static {
        y yVar = new y();
        f41434a = yVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(y.class, yVar);
    }

    private y() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f41434a, "\u0001\u0006\u0000\u0001\u0001\f\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0007ဉ\u0006\bဉ\u0007\fဉ\u000b", new Object[]{"b", com.umeng.analytics.pro.bc.aL, com.google.android.libraries.navigation.internal.aef.e.f16744a, "d", "e", "f", "g", com.umeng.analytics.pro.bc.aM});
        }
        if (i8 == 3) {
            return new y();
        }
        if (i8 == 4) {
            return new x();
        }
        if (i8 == 5) {
            return f41434a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f41435i;
        if (bcVar == null) {
            synchronized (y.class) {
                try {
                    bcVar = f41435i;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f41434a);
                        f41435i = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

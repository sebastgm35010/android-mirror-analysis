package com.google.android.libraries.navigation.internal.abd;

/* JADX INFO: loaded from: classes4.dex */
public final class eg extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final eg f10250a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f10251g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f10252b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f10253c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public dv f10254d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public dv f10255e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public dx f10256f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f10257h;

    static {
        eg egVar = new eg();
        f10250a = egVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(eg.class, egVar);
    }

    private eg() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f10250a, "\u0001\u0004\u0000\u0001\u0001\u0006\u0004\u0000\u0000\u0000\u0001ဇ\u0000\u0004ဇ\u0003\u0005ဉ\u0005\u0006ဉ\u0006", new Object[]{com.umeng.analytics.pro.bc.aM, "b", com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new eg();
        }
        if (i8 == 4) {
            return new dr();
        }
        if (i8 == 5) {
            return f10250a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f10251g;
        if (bcVar == null) {
            synchronized (eg.class) {
                try {
                    bcVar = f10251g;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10250a);
                        f10251g = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

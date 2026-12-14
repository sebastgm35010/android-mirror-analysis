package com.google.android.libraries.navigation.internal.adh;

/* JADX INFO: loaded from: classes4.dex */
public final class am extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final am f15061a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile dg f15062d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f15063b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f15064c;

    static {
        am amVar = new am();
        f15061a = amVar;
        bi.E(am.class, amVar);
    }

    private am() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f15061a, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0002\u0002\u0004", new Object[]{"b", com.umeng.analytics.pro.bc.aL});
        }
        if (i8 == 3) {
            return new am();
        }
        if (i8 == 4) {
            return new al();
        }
        if (i8 == 5) {
            return f15061a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f15062d;
        if (bcVar == null) {
            synchronized (am.class) {
                try {
                    bcVar = f15062d;
                    if (bcVar == null) {
                        bcVar = new bc(f15061a);
                        f15062d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

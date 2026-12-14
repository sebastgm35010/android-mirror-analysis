package com.google.android.libraries.navigation.internal.adh;

/* JADX INFO: loaded from: classes4.dex */
public final class ed extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ed f15260a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile dg f15261d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f15262b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f15263c;

    static {
        ed edVar = new ed();
        f15260a = edVar;
        bi.E(ed.class, edVar);
    }

    private ed() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f15260a, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0002\u0002\u0004", new Object[]{"b", com.umeng.analytics.pro.bc.aL});
        }
        if (i8 == 3) {
            return new ed();
        }
        if (i8 == 4) {
            return new ec();
        }
        if (i8 == 5) {
            return f15260a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f15261d;
        if (bcVar == null) {
            synchronized (ed.class) {
                try {
                    bcVar = f15261d;
                    if (bcVar == null) {
                        bcVar = new bc(f15260a);
                        f15261d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

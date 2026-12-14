package com.google.android.libraries.navigation.internal.yu;

/* JADX INFO: loaded from: classes4.dex */
public final class ay extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ay f41040a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f41041d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f41042b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f41043c;

    static {
        ay ayVar = new ay();
        f41040a = ayVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ay.class, ayVar);
    }

    private ay() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f41040a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"b", com.umeng.analytics.pro.bc.aL, aw.f41035a});
        }
        if (i8 == 3) {
            return new ay();
        }
        if (i8 == 4) {
            return new av();
        }
        if (i8 == 5) {
            return f41040a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f41041d;
        if (bcVar == null) {
            synchronized (ay.class) {
                try {
                    bcVar = f41041d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f41040a);
                        f41041d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

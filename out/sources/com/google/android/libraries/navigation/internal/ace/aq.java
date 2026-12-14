package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class aq extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final aq f11499a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f11500c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte f11502d = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f11501b = com.google.android.libraries.navigation.internal.adh.dj.f15216a;

    static {
        aq aqVar = new aq();
        f11499a = aqVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(aq.class, aqVar);
    }

    private aq() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f11502d);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f11499a, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001Л", new Object[]{"b", ao.class});
        }
        if (i8 == 3) {
            return new aq();
        }
        if (i8 == 4) {
            return new ap();
        }
        if (i8 == 5) {
            return f11499a;
        }
        if (i8 != 6) {
            this.f11502d = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f11500c;
        if (bcVar == null) {
            synchronized (aq.class) {
                try {
                    bcVar = f11500c;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11499a);
                        f11500c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class ho extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ho f14060a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f14061e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14062b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f14063c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f14064d = "";

    static {
        ho hoVar = new ho();
        f14060a = hoVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ho.class, hoVar);
    }

    private ho() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f14060a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဈ\u0001", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new ho();
        }
        if (i8 == 4) {
            return new hn();
        }
        if (i8 == 5) {
            return f14060a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f14061e;
        if (bcVar == null) {
            synchronized (ho.class) {
                try {
                    bcVar = f14061e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f14060a);
                        f14061e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

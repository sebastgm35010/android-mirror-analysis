package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class ll extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ll f14445a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f14446g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14447b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f14448c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f14449d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f14450e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f14451f;

    static {
        ll llVar = new ll();
        f14445a = llVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ll.class, llVar);
    }

    private ll() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f14445a, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004ဇ\u0003", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e", "f"});
        }
        if (i8 == 3) {
            return new ll();
        }
        if (i8 == 4) {
            return new lk();
        }
        if (i8 == 5) {
            return f14445a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f14446g;
        if (bcVar == null) {
            synchronized (ll.class) {
                try {
                    bcVar = f14446g;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f14445a);
                        f14446g = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

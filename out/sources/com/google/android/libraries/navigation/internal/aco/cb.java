package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class cb extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final cb f13533a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f13534e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13535b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13536c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f13537d = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f13538f;

    static {
        cb cbVar = new cb();
        f13533a = cbVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(cb.class, cbVar);
    }

    private cb() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f13533a, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003ဈ\u0002", new Object[]{"f", "b", com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new cb();
        }
        if (i8 == 4) {
            return new ca();
        }
        if (i8 == 5) {
            return f13533a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f13534e;
        if (bcVar == null) {
            synchronized (cb.class) {
                try {
                    bcVar = f13534e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13533a);
                        f13534e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

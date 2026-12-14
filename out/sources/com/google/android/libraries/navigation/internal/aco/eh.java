package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class eh extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final eh f13722a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f13723e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13724b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public bm f13725c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public eg f13726d;

    static {
        eh ehVar = new eh();
        f13722a = ehVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(eh.class, ehVar);
    }

    private eh() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f13722a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new eh();
        }
        if (i8 == 4) {
            return new ee();
        }
        if (i8 == 5) {
            return f13722a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f13723e;
        if (bcVar == null) {
            synchronized (eh.class) {
                try {
                    bcVar = f13723e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13722a);
                        f13723e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

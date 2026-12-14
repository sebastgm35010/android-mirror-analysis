package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class is extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final is f14196a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f14197f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14198b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.x f14199c = com.google.android.libraries.navigation.internal.adh.x.f15339b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f14200d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f14201e;

    static {
        is isVar = new is();
        f14196a = isVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(is.class, isVar);
    }

    private is() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f14196a, "\u0001\u0003\u0000\u0001\u0001\n\u0003\u0000\u0000\u0000\u0001ည\u0000\u0006᠌\u0006\n᠌\b", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", iq.f14190a, "e", io.f14184a});
        }
        if (i8 == 3) {
            return new is();
        }
        if (i8 == 4) {
            return new in();
        }
        if (i8 == 5) {
            return f14196a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f14197f;
        if (bcVar == null) {
            synchronized (is.class) {
                try {
                    bcVar = f14197f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f14196a);
                        f14197f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

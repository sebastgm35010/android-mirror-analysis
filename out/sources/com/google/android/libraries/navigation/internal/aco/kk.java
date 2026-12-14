package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class kk extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final kk f14370a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f14371c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14372b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f14373d;

    static {
        kk kkVar = new kk();
        f14370a = kkVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(kk.class, kkVar);
    }

    private kk() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f14370a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"d", "b", kh.f14366a});
        }
        if (i8 == 3) {
            return new kk();
        }
        if (i8 == 4) {
            return new kj();
        }
        if (i8 == 5) {
            return f14370a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f14371c;
        if (bcVar == null) {
            synchronized (kk.class) {
                try {
                    bcVar = f14371c;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f14370a);
                        f14371c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

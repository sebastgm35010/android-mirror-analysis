package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class by extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final by f11647a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f11648g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11649b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11650c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11652e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.x f11651d = com.google.android.libraries.navigation.internal.adh.x.f15339b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f11653f = "";

    static {
        by byVar = new by();
        f11647a = byVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(by.class, byVar);
    }

    private by() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f11647a, "\u0001\u0004\u0000\u0001\u0001\u000b\u0004\u0000\u0000\u0000\u0001ဋ\u0000\u0003ည\u0002\u0004ဆ\u0003\u000bဈ\n", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e", "f"});
        }
        if (i8 == 3) {
            return new by();
        }
        if (i8 == 4) {
            return new bx();
        }
        if (i8 == 5) {
            return f11647a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f11648g;
        if (bcVar == null) {
            synchronized (by.class) {
                try {
                    bcVar = f11648g;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11647a);
                        f11648g = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

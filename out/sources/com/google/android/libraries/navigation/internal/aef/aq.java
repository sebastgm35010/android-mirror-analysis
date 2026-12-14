package com.google.android.libraries.navigation.internal.aef;

/* JADX INFO: loaded from: classes4.dex */
public final class aq extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final aq f16382a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f16383c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f16384b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f16385d;

    static {
        aq aqVar = new aq();
        f16382a = aqVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(aq.class, aqVar);
    }

    private aq() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f16382a, "\u0001\u0001\u0000\u0001\u0003\u0003\u0001\u0000\u0000\u0000\u0003᠌\u0002", new Object[]{"d", "b", ao.f16376a});
        }
        if (i8 == 3) {
            return new aq();
        }
        if (i8 == 4) {
            return new an();
        }
        if (i8 == 5) {
            return f16382a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f16383c;
        if (bcVar == null) {
            synchronized (aq.class) {
                try {
                    bcVar = f16383c;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f16382a);
                        f16383c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

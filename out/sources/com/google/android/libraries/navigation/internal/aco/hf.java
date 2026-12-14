package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class hf extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final hf f14034a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f14035c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f14036b = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f14037d;

    static {
        hf hfVar = new hf();
        f14034a = hfVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(hf.class, hfVar);
    }

    private hf() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f14034a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new hf();
        }
        if (i8 == 4) {
            return new he();
        }
        if (i8 == 5) {
            return f14034a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f14035c;
        if (bcVar == null) {
            synchronized (hf.class) {
                try {
                    bcVar = f14035c;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f14034a);
                        f14035c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

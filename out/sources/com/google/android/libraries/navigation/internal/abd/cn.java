package com.google.android.libraries.navigation.internal.abd;

/* JADX INFO: loaded from: classes4.dex */
public final class cn extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final cn f10093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f10094b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f10095c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f10096d;

    static {
        cn cnVar = new cn();
        f10093a = cnVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(cn.class, cnVar);
    }

    private cn() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f10093a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new cn();
        }
        if (i8 == 4) {
            return new ck();
        }
        if (i8 == 5) {
            return f10093a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f10094b;
        if (bcVar == null) {
            synchronized (cn.class) {
                try {
                    bcVar = f10094b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10093a);
                        f10094b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

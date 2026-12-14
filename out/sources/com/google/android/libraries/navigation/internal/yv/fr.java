package com.google.android.libraries.navigation.internal.yv;

/* JADX INFO: loaded from: classes4.dex */
public final class fr extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final fr f41900a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f41901e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f41902b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f41903c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f41904d;

    static {
        fr frVar = new fr();
        f41900a = frVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(fr.class, frVar);
    }

    private fr() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f41900a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new fr();
        }
        if (i8 == 4) {
            return new fq();
        }
        if (i8 == 5) {
            return f41900a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f41901e;
        if (bcVar == null) {
            synchronized (fr.class) {
                try {
                    bcVar = f41901e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f41900a);
                        f41901e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

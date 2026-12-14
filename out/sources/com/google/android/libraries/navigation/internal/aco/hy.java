package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class hy extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final hy f14114a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f14115c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte f14117d = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f14116b = com.google.android.libraries.navigation.internal.adh.dj.f15216a;

    static {
        hy hyVar = new hy();
        f14114a = hyVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(hy.class, hyVar);
    }

    private hy() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f14117d);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f14114a, "\u0001\u0001\u0000\u0000\t\t\u0001\u0000\u0001\u0001\tЛ", new Object[]{"b", gl.class});
        }
        if (i8 == 3) {
            return new hy();
        }
        if (i8 == 4) {
            return new hx();
        }
        if (i8 == 5) {
            return f14114a;
        }
        if (i8 != 6) {
            this.f14117d = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f14115c;
        if (bcVar == null) {
            synchronized (hy.class) {
                try {
                    bcVar = f14115c;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f14114a);
                        f14115c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

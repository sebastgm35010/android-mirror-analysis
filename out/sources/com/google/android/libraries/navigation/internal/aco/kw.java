package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class kw extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final kw f14404a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f14405b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte f14406c = 2;

    static {
        kw kwVar = new kw();
        f14404a = kwVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(kw.class, kwVar);
    }

    private kw() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f14406c);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f14404a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new kw();
        }
        if (i8 == 4) {
            return new kv();
        }
        if (i8 == 5) {
            return f14404a;
        }
        if (i8 != 6) {
            this.f14406c = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f14405b;
        if (bcVar == null) {
            synchronized (kw.class) {
                try {
                    bcVar = f14405b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f14404a);
                        f14405b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

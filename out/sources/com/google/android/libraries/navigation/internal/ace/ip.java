package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class ip extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ip f12346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f12347b;

    static {
        ip ipVar = new ip();
        f12346a = ipVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ip.class, ipVar);
    }

    private ip() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f12346a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new ip();
        }
        if (i8 == 4) {
            return new io();
        }
        if (i8 == 5) {
            return f12346a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f12347b;
        if (bcVar == null) {
            synchronized (ip.class) {
                try {
                    bcVar = f12347b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12346a);
                        f12347b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

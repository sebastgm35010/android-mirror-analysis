package com.google.android.libraries.navigation.internal.abd;

/* JADX INFO: loaded from: classes4.dex */
public final class by extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final by f10066a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f10067c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte f10069d = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f10068b = com.google.android.libraries.navigation.internal.adh.dj.f15216a;

    static {
        by byVar = new by();
        f10066a = byVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(by.class, byVar);
    }

    private by() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f10069d);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f10066a, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001Л", new Object[]{"b", ca.class});
        }
        if (i8 == 3) {
            return new by();
        }
        if (i8 == 4) {
            return new bx();
        }
        if (i8 == 5) {
            return f10066a;
        }
        if (i8 != 6) {
            this.f10069d = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f10067c;
        if (bcVar == null) {
            synchronized (by.class) {
                try {
                    bcVar = f10067c;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10066a);
                        f10067c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

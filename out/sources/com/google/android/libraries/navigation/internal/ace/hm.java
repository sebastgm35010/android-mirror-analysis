package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class hm extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final hm f12237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f12238b;

    static {
        hm hmVar = new hm();
        f12237a = hmVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(hm.class, hmVar);
    }

    private hm() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f12237a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new hm();
        }
        if (i8 == 4) {
            return new hl();
        }
        if (i8 == 5) {
            return f12237a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f12238b;
        if (bcVar == null) {
            synchronized (hm.class) {
                try {
                    bcVar = f12238b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12237a);
                        f12238b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

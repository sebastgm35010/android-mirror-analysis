package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class dh extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final dh f11789a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f11790c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte f11792d = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f11791b = com.google.android.libraries.navigation.internal.adh.dj.f15216a;

    static {
        dh dhVar = new dh();
        f11789a = dhVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(dh.class, dhVar);
    }

    private dh() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f11792d);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f11789a, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001Л", new Object[]{"b", dp.class});
        }
        if (i8 == 3) {
            return new dh();
        }
        if (i8 == 4) {
            return new dg();
        }
        if (i8 == 5) {
            return f11789a;
        }
        if (i8 != 6) {
            this.f11792d = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f11790c;
        if (bcVar == null) {
            synchronized (dh.class) {
                try {
                    bcVar = f11790c;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11789a);
                        f11790c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

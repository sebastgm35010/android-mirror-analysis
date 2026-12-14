package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class ef extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ef f11890a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f11891c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte f11893d = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f11892b = com.google.android.libraries.navigation.internal.adh.dj.f15216a;

    static {
        ef efVar = new ef();
        f11890a = efVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ef.class, efVar);
    }

    private ef() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f11893d);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f11890a, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001Л", new Object[]{"b", ed.class});
        }
        if (i8 == 3) {
            return new ef();
        }
        if (i8 == 4) {
            return new ee();
        }
        if (i8 == 5) {
            return f11890a;
        }
        if (i8 != 6) {
            this.f11893d = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f11891c;
        if (bcVar == null) {
            synchronized (ef.class) {
                try {
                    bcVar = f11891c;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11890a);
                        f11891c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }

    public final void c() {
        com.google.android.libraries.navigation.internal.adh.bz bzVar = this.f11892b;
        if (bzVar.c()) {
            return;
        }
        this.f11892b = com.google.android.libraries.navigation.internal.adh.bi.y(bzVar);
    }
}

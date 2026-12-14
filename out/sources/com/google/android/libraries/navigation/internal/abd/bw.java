package com.google.android.libraries.navigation.internal.abd;

/* JADX INFO: loaded from: classes4.dex */
public final class bw extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bw f10063a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f10064c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f10065b = com.google.android.libraries.navigation.internal.adh.dj.f15216a;

    static {
        bw bwVar = new bw();
        f10063a = bwVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bw.class, bwVar);
    }

    private bw() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f10063a, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"b"});
        }
        if (i8 == 3) {
            return new bw();
        }
        if (i8 == 4) {
            return new bv();
        }
        if (i8 == 5) {
            return f10063a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f10064c;
        if (bcVar == null) {
            synchronized (bw.class) {
                try {
                    bcVar = f10064c;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10063a);
                        f10064c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }

    public final void c() {
        com.google.android.libraries.navigation.internal.adh.bz bzVar = this.f10065b;
        if (bzVar.c()) {
            return;
        }
        this.f10065b = com.google.android.libraries.navigation.internal.adh.bi.y(bzVar);
    }
}

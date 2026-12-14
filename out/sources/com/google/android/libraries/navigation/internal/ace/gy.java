package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class gy extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final gy f12187a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f12188c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte f12190d = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f12189b = com.google.android.libraries.navigation.internal.adh.dj.f15216a;

    static {
        gy gyVar = new gy();
        f12187a = gyVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(gy.class, gyVar);
    }

    private gy() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f12190d);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f12187a, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001Л", new Object[]{"b", gw.class});
        }
        if (i8 == 3) {
            return new gy();
        }
        if (i8 == 4) {
            return new gx();
        }
        if (i8 == 5) {
            return f12187a;
        }
        if (i8 != 6) {
            this.f12190d = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f12188c;
        if (bcVar == null) {
            synchronized (gy.class) {
                try {
                    bcVar = f12188c;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12187a);
                        f12188c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

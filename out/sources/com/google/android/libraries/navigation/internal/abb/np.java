package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class np extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final np f9493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9494b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9495c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f9496d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f9497e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f9498f = 2;

    static {
        np npVar = new np();
        f9493a = npVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(np.class, npVar);
    }

    private np() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f9498f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9493a, "\u0001\u0002\u0000\u0001\u0005\b\u0002\u0000\u0000\u0001\u0005ဉ\u0006\bᐉ\u0005", new Object[]{com.umeng.analytics.pro.bc.aL, "e", "d"});
        }
        if (i8 == 3) {
            return new np();
        }
        if (i8 == 4) {
            return new no();
        }
        if (i8 == 5) {
            return f9493a;
        }
        if (i8 != 6) {
            this.f9498f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9494b;
        if (bcVar == null) {
            synchronized (np.class) {
                try {
                    bcVar = f9494b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9493a);
                        f9494b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

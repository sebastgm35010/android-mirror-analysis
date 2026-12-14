package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class ah extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ah f8468a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f8469b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8470c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private nx f8471d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f8472e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f8473f = 2;

    static {
        ah ahVar = new ah();
        f8468a = ahVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ah.class, ahVar);
    }

    private ah() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f8473f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f8468a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0001\u0001ဉ\u0000\u0002ᐉ\u0001", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new ah();
        }
        if (i8 == 4) {
            return new ag();
        }
        if (i8 == 5) {
            return f8468a;
        }
        if (i8 != 6) {
            this.f8473f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f8469b;
        if (bcVar == null) {
            synchronized (ah.class) {
                try {
                    bcVar = f8469b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f8468a);
                        f8469b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

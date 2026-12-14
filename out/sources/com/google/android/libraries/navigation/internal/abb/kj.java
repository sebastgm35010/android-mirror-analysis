package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class kj extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final kj f9230a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9231b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9232c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private nx f9233d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f9234e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f9235f = 2;

    static {
        kj kjVar = new kj();
        f9230a = kjVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(kj.class, kjVar);
    }

    private kj() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f9235f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9230a, "\u0001\u0002\u0000\u0001\u0005\u0006\u0002\u0000\u0000\u0001\u0005ဉ\u0001\u0006ᐉ\u0002", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new kj();
        }
        if (i8 == 4) {
            return new ki();
        }
        if (i8 == 5) {
            return f9230a;
        }
        if (i8 != 6) {
            this.f9235f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9231b;
        if (bcVar == null) {
            synchronized (kj.class) {
                try {
                    bcVar = f9231b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9230a);
                        f9231b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

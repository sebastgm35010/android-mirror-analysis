package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class bf extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bf f8543a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f8544b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8545c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f8546d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f8547e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f8548f = 2;

    static {
        bf bfVar = new bf();
        f8543a = bfVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bf.class, bfVar);
    }

    private bf() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f8548f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f8543a, "\u0001\u0002\u0000\u0001\u0003\u0004\u0002\u0000\u0000\u0001\u0003ᐉ\u0001\u0004ဉ\u0002", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new bf();
        }
        if (i8 == 4) {
            return new be();
        }
        if (i8 == 5) {
            return f8543a;
        }
        if (i8 != 6) {
            this.f8548f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f8544b;
        if (bcVar == null) {
            synchronized (bf.class) {
                try {
                    bcVar = f8544b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f8543a);
                        f8544b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

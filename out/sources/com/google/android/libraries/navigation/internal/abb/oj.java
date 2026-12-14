package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class oj extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final oj f9545a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9546b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9547c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f9548d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f9549e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f9550f = 2;

    static {
        oj ojVar = new oj();
        f9545a = ojVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(oj.class, ojVar);
    }

    private oj() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f9550f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9545a, "\u0001\u0002\u0000\u0001\u0005\u0006\u0002\u0000\u0000\u0001\u0005ᐉ\u0002\u0006ဉ\u0003", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new oj();
        }
        if (i8 == 4) {
            return new oi();
        }
        if (i8 == 5) {
            return f9545a;
        }
        if (i8 != 6) {
            this.f9550f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9546b;
        if (bcVar == null) {
            synchronized (oj.class) {
                try {
                    bcVar = f9546b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9545a);
                        f9546b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

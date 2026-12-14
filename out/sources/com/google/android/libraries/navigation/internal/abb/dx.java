package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class dx extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final dx f8741a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f8742b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8743c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f8744d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f8745e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f8746f = 2;

    static {
        dx dxVar = new dx();
        f8741a = dxVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(dx.class, dxVar);
    }

    private dx() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f8746f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f8741a, "\u0001\u0002\u0000\u0001\u0005\u0006\u0002\u0000\u0000\u0001\u0005ᐉ\u0003\u0006ဉ\u0004", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new dx();
        }
        if (i8 == 4) {
            return new dw();
        }
        if (i8 == 5) {
            return f8741a;
        }
        if (i8 != 6) {
            this.f8746f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f8742b;
        if (bcVar == null) {
            synchronized (dx.class) {
                try {
                    bcVar = f8742b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f8741a);
                        f8742b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

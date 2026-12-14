package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class ph extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ph f9623a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9624b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9625c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f9626d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f9627e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f9628f = 2;

    static {
        ph phVar = new ph();
        f9623a = phVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ph.class, phVar);
    }

    private ph() {
        com.google.android.libraries.navigation.internal.adh.bj bjVar = com.google.android.libraries.navigation.internal.adh.bj.f15127a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f9628f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9623a, "\u0001\u0002\u0000\u0001\b\u0011\u0002\u0000\u0000\u0001\bᐉ\u000b\u0011ဉ\u0011", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new ph();
        }
        if (i8 == 4) {
            return new pg();
        }
        if (i8 == 5) {
            return f9623a;
        }
        if (i8 != 6) {
            this.f9628f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9624b;
        if (bcVar == null) {
            synchronized (ph.class) {
                try {
                    bcVar = f9624b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9623a);
                        f9624b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

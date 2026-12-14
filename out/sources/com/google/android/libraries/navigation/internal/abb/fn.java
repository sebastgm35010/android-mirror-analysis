package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class fn extends com.google.android.libraries.navigation.internal.adh.be implements com.google.android.libraries.navigation.internal.adh.bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final fn f8861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f8862b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8863c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f8864d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f8865e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f8866f = 2;

    static {
        fn fnVar = new fn();
        f8861a = fnVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(fn.class, fnVar);
    }

    private fn() {
        com.google.android.libraries.navigation.internal.adh.x xVar = com.google.android.libraries.navigation.internal.adh.x.f15339b;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f8866f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f8861a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0001\u0001ᐉ\u0000\u0002ဉ\u0001", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new fn();
        }
        if (i8 == 4) {
            return new fm();
        }
        if (i8 == 5) {
            return f8861a;
        }
        if (i8 != 6) {
            this.f8866f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f8862b;
        if (bcVar == null) {
            synchronized (fn.class) {
                try {
                    bcVar = f8862b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f8861a);
                        f8862b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

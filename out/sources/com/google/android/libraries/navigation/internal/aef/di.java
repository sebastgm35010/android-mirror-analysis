package com.google.android.libraries.navigation.internal.aef;

/* JADX INFO: loaded from: classes4.dex */
public final class di extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final di f16654a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f16655d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f16656b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f16657c = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f16658e;

    static {
        di diVar = new di();
        f16654a = diVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(di.class, diVar);
    }

    private di() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f16654a, "\u0001\u0002\u0000\u0001\u0001\t\u0002\u0000\u0000\u0000\u0001င\u0000\tဈ\u0011", new Object[]{"e", "b", com.umeng.analytics.pro.bc.aL});
        }
        if (i8 == 3) {
            return new di();
        }
        if (i8 == 4) {
            return new dh();
        }
        if (i8 == 5) {
            return f16654a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f16655d;
        if (bcVar == null) {
            synchronized (di.class) {
                try {
                    bcVar = f16655d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f16654a);
                        f16655d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

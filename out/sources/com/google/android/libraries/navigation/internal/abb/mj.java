package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class mj extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final mj f9403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9404b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9405c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private nx f9406d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f9407e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f9408f = 2;

    static {
        mj mjVar = new mj();
        f9403a = mjVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(mj.class, mjVar);
    }

    private mj() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f9408f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9403a, "\u0001\u0002\u0000\u0001\u0006\t\u0002\u0000\u0000\u0001\u0006ဉ\b\tᐉ\t", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new mj();
        }
        if (i8 == 4) {
            return new mi();
        }
        if (i8 == 5) {
            return f9403a;
        }
        if (i8 != 6) {
            this.f9408f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9404b;
        if (bcVar == null) {
            synchronized (mj.class) {
                try {
                    bcVar = f9404b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9403a);
                        f9404b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

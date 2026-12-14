package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class pd extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final pd f9611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9612b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9613c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private nx f9614d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f9615e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f9616f = 2;

    static {
        pd pdVar = new pd();
        f9611a = pdVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(pd.class, pdVar);
    }

    private pd() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f9616f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9611a, "\u0001\u0002\u0000\u0001\u0004\u0006\u0002\u0000\u0000\u0001\u0004ဉ\u0003\u0006ᐉ\u0005", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new pd();
        }
        if (i8 == 4) {
            return new pc();
        }
        if (i8 == 5) {
            return f9611a;
        }
        if (i8 != 6) {
            this.f9616f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9612b;
        if (bcVar == null) {
            synchronized (pd.class) {
                try {
                    bcVar = f9612b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9611a);
                        f9612b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

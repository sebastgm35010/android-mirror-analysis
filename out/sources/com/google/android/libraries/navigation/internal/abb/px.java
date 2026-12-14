package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class px extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final px f9667a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9668b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9669c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f9670d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f9671e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f9672f = 2;

    static {
        px pxVar = new px();
        f9667a = pxVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(px.class, pxVar);
    }

    private px() {
        com.google.android.libraries.navigation.internal.adh.x xVar = com.google.android.libraries.navigation.internal.adh.x.f15339b;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f9672f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9667a, "\u0001\u0002\u0000\u0001\u0005\u0006\u0002\u0000\u0000\u0001\u0005ᐉ\u0004\u0006ဉ\u0005", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new px();
        }
        if (i8 == 4) {
            return new pw();
        }
        if (i8 == 5) {
            return f9667a;
        }
        if (i8 != 6) {
            this.f9672f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9668b;
        if (bcVar == null) {
            synchronized (px.class) {
                try {
                    bcVar = f9668b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9667a);
                        f9668b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

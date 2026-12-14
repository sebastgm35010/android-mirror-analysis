package com.google.android.libraries.navigation.internal.yv;

/* JADX INFO: loaded from: classes4.dex */
public final class da extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final da f41676a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f41677d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f41679c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f41678b = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f41680e = 2;

    static {
        da daVar = new da();
        f41676a = daVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(da.class, daVar);
    }

    private da() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f41680e);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f41676a, "\u0001\u0004\u0001\u0000\u0001\u0004\u0004\u0000\u0000\u0001\u0001<\u0000\u0002<\u0000\u0003м\u0000\u0004<\u0000", new Object[]{com.umeng.analytics.pro.bc.aL, "b", dc.class, cx.class, dg.class, de.class});
        }
        if (i8 == 3) {
            return new da();
        }
        if (i8 == 4) {
            return new cy();
        }
        if (i8 == 5) {
            return f41676a;
        }
        if (i8 != 6) {
            this.f41680e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f41677d;
        if (bcVar == null) {
            synchronized (da.class) {
                try {
                    bcVar = f41677d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f41676a);
                        f41677d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

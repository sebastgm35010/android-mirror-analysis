package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class gz extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final gz f8970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f8971b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8972c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f8973d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f8974e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f8975f = 2;

    static {
        gz gzVar = new gz();
        f8970a = gzVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(gz.class, gzVar);
    }

    private gz() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f8975f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f8970a, "\u0001\u0002\u0000\u0001\u0002\u0003\u0002\u0000\u0000\u0001\u0002ᐉ\u0001\u0003ဉ\u0002", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new gz();
        }
        if (i8 == 4) {
            return new gy();
        }
        if (i8 == 5) {
            return f8970a;
        }
        if (i8 != 6) {
            this.f8975f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f8971b;
        if (bcVar == null) {
            synchronized (gz.class) {
                try {
                    bcVar = f8971b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f8970a);
                        f8971b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

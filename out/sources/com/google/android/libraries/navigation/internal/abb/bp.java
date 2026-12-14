package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class bp extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bp f8572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f8573b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8574c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f8575d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f8576e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f8577f = 2;

    static {
        bp bpVar = new bp();
        f8572a = bpVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bp.class, bpVar);
    }

    private bp() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f8577f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f8572a, "\u0001\u0002\u0000\u0001\u0002\u0003\u0002\u0000\u0000\u0001\u0002ᐉ\u0001\u0003ဉ\u0002", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new bp();
        }
        if (i8 == 4) {
            return new bo();
        }
        if (i8 == 5) {
            return f8572a;
        }
        if (i8 != 6) {
            this.f8577f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f8573b;
        if (bcVar == null) {
            synchronized (bp.class) {
                try {
                    bcVar = f8573b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f8572a);
                        f8573b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

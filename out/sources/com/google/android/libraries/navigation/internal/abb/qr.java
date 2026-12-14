package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class qr extends com.google.android.libraries.navigation.internal.adh.be implements com.google.android.libraries.navigation.internal.adh.bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final qr f9723a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9724b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9725c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f9726d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f9727e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f9728f = 2;

    static {
        qr qrVar = new qr();
        f9723a = qrVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(qr.class, qrVar);
    }

    private qr() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f9728f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9723a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0001\u0001ᐉ\u0000\u0002ဉ\u0001", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new qr();
        }
        if (i8 == 4) {
            return new qq();
        }
        if (i8 == 5) {
            return f9723a;
        }
        if (i8 != 6) {
            this.f9728f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9724b;
        if (bcVar == null) {
            synchronized (qr.class) {
                try {
                    bcVar = f9724b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9723a);
                        f9724b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

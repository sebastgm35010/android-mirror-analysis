package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class rx extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final rx f9820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9821b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9822c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private nx f9823d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f9824e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f9825f = 2;

    static {
        rx rxVar = new rx();
        f9820a = rxVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(rx.class, rxVar);
    }

    private rx() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f9825f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9820a, "\u0001\u0002\u0000\u0001\u0003\u0007\u0002\u0000\u0000\u0001\u0003ဉ\u0004\u0007ᐉ\u0006", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new rx();
        }
        if (i8 == 4) {
            return new rw();
        }
        if (i8 == 5) {
            return f9820a;
        }
        if (i8 != 6) {
            this.f9825f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9821b;
        if (bcVar == null) {
            synchronized (rx.class) {
                try {
                    bcVar = f9821b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9820a);
                        f9821b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

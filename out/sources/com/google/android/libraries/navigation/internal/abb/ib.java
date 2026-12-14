package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class ib extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ib f9056a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9057b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9058c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f9059d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f9060e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f9061f = 2;

    static {
        ib ibVar = new ib();
        f9056a = ibVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ib.class, ibVar);
    }

    private ib() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f9061f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9056a, "\u0001\u0002\u0000\u0001\u0005\u0006\u0002\u0000\u0000\u0001\u0005ᐉ\u0005\u0006ဉ\u0006", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new ib();
        }
        if (i8 == 4) {
            return new ia();
        }
        if (i8 == 5) {
            return f9056a;
        }
        if (i8 != 6) {
            this.f9061f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9057b;
        if (bcVar == null) {
            synchronized (ib.class) {
                try {
                    bcVar = f9057b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9056a);
                        f9057b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

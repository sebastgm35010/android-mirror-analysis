package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class rh extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final rh f9775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9776b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9777c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f9778d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f9779e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f9780f = 2;

    static {
        rh rhVar = new rh();
        f9775a = rhVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(rh.class, rhVar);
    }

    private rh() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f9780f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9775a, "\u0001\u0002\u0000\u0001\u0003\u0004\u0002\u0000\u0000\u0001\u0003ᐉ\u0002\u0004ဉ\u0003", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new rh();
        }
        if (i8 == 4) {
            return new rg();
        }
        if (i8 == 5) {
            return f9775a;
        }
        if (i8 != 6) {
            this.f9780f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9776b;
        if (bcVar == null) {
            synchronized (rh.class) {
                try {
                    bcVar = f9776b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9775a);
                        f9776b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

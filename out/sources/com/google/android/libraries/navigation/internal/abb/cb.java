package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class cb extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final cb f8603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f8604b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8605c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f8606d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f8607e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f8608f = 2;

    static {
        cb cbVar = new cb();
        f8603a = cbVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(cb.class, cbVar);
    }

    private cb() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f8608f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f8603a, "\u0001\u0002\u0000\u0001\u0001\u0003\u0002\u0000\u0000\u0001\u0001ᐉ\u0000\u0003ဉ\u0002", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new cb();
        }
        if (i8 == 4) {
            return new ca();
        }
        if (i8 == 5) {
            return f8603a;
        }
        if (i8 != 6) {
            this.f8608f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f8604b;
        if (bcVar == null) {
            synchronized (cb.class) {
                try {
                    bcVar = f8604b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f8603a);
                        f8604b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

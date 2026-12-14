package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class dl extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final dl f8709a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f8710b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8711c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f8712d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f8713e = 2;

    static {
        dl dlVar = new dl();
        f8709a = dlVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(dl.class, dlVar);
    }

    private dl() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f8713e);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f8709a, "\u0001\u0001\u0000\u0001\u0002\u0002\u0001\u0000\u0000\u0001\u0002ᐉ\u0001", new Object[]{com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new dl();
        }
        if (i8 == 4) {
            return new dk();
        }
        if (i8 == 5) {
            return f8709a;
        }
        if (i8 != 6) {
            this.f8713e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f8710b;
        if (bcVar == null) {
            synchronized (dl.class) {
                try {
                    bcVar = f8710b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f8709a);
                        f8710b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

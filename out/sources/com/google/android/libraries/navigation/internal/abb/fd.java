package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class fd extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final fd f8833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f8834b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8835c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private nx f8836d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f8837e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f8838f = 2;

    static {
        fd fdVar = new fd();
        f8833a = fdVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(fd.class, fdVar);
    }

    private fd() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f8838f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f8833a, "\u0001\u0002\u0000\u0001\u0002\u0003\u0002\u0000\u0000\u0001\u0002ဉ\u0001\u0003ᐉ\u0002", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new fd();
        }
        if (i8 == 4) {
            return new fc();
        }
        if (i8 == 5) {
            return f8833a;
        }
        if (i8 != 6) {
            this.f8838f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f8834b;
        if (bcVar == null) {
            synchronized (fd.class) {
                try {
                    bcVar = f8834b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f8833a);
                        f8834b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

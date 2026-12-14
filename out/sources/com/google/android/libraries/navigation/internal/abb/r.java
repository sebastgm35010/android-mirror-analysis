package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class r extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r f9751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9752b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9753c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private nx f9754d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f9755e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f9756f = 2;

    static {
        r rVar = new r();
        f9751a = rVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(r.class, rVar);
    }

    private r() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f9756f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9751a, "\u0001\u0002\u0000\u0001\u0002\u0004\u0002\u0000\u0000\u0001\u0002ဉ\u0001\u0004ᐉ\u0003", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new r();
        }
        if (i8 == 4) {
            return new q();
        }
        if (i8 == 5) {
            return f9751a;
        }
        if (i8 != 6) {
            this.f9756f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9752b;
        if (bcVar == null) {
            synchronized (r.class) {
                try {
                    bcVar = f9752b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9751a);
                        f9752b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

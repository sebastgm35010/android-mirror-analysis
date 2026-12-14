package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class kr extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final kr f9254a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9255d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9256b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.aeg.z f9257c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f9258e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f9259f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte f9260g = 2;

    static {
        kr krVar = new kr();
        f9254a = krVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(kr.class, krVar);
    }

    private kr() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f9260g);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9254a, "\u0001\u0003\u0000\u0001\u0002\u0004\u0003\u0000\u0000\u0002\u0002ᐉ\u0000\u0003ဉ\u0001\u0004ᐉ\u0002", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "e", "f"});
        }
        if (i8 == 3) {
            return new kr();
        }
        if (i8 == 4) {
            return new kq();
        }
        if (i8 == 5) {
            return f9254a;
        }
        if (i8 != 6) {
            this.f9260g = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9255d;
        if (bcVar == null) {
            synchronized (kr.class) {
                try {
                    bcVar = f9255d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9254a);
                        f9255d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

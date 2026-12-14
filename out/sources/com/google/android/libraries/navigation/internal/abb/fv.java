package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class fv extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final fv f8885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f8886b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8887c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f8888d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f8889e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f8890f = 2;

    static {
        fv fvVar = new fv();
        f8885a = fvVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(fv.class, fvVar);
    }

    private fv() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f8890f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f8885a, "\u0001\u0002\u0000\u0001\u0003\u0004\u0002\u0000\u0000\u0001\u0003ᐉ\u0003\u0004ဉ\u0004", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new fv();
        }
        if (i8 == 4) {
            return new fu();
        }
        if (i8 == 5) {
            return f8885a;
        }
        if (i8 != 6) {
            this.f8890f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f8886b;
        if (bcVar == null) {
            synchronized (fv.class) {
                try {
                    bcVar = f8886b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f8885a);
                        f8886b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

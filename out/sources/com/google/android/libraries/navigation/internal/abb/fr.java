package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class fr extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final fr f8873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f8874b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8875c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f8876d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f8877e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f8878f = 2;

    static {
        fr frVar = new fr();
        f8873a = frVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(fr.class, frVar);
    }

    private fr() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f8878f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f8873a, "\u0001\u0002\u0000\u0001\u0001\u0003\u0002\u0000\u0000\u0001\u0001ᐉ\u0000\u0003ဉ\u0002", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new fr();
        }
        if (i8 == 4) {
            return new fq();
        }
        if (i8 == 5) {
            return f8873a;
        }
        if (i8 != 6) {
            this.f8878f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f8874b;
        if (bcVar == null) {
            synchronized (fr.class) {
                try {
                    bcVar = f8874b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f8873a);
                        f8874b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

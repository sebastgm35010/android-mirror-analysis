package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class ff extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ff f8839a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f8840b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8841c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f8842d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f8843e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f8844f = 2;

    static {
        ff ffVar = new ff();
        f8839a = ffVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ff.class, ffVar);
    }

    private ff() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f8844f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f8839a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0001\u0001ᐉ\u0000\u0002ဉ\u0001", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new ff();
        }
        if (i8 == 4) {
            return new fe();
        }
        if (i8 == 5) {
            return f8839a;
        }
        if (i8 != 6) {
            this.f8844f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f8840b;
        if (bcVar == null) {
            synchronized (ff.class) {
                try {
                    bcVar = f8840b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f8839a);
                        f8840b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class gh extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final gh f8920a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f8921b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8922c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f8923d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f8924e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f8925f = 2;

    static {
        gh ghVar = new gh();
        f8920a = ghVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(gh.class, ghVar);
    }

    private gh() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f8925f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f8920a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0001\u0001ᐉ\u0000\u0002ဉ\u0001", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new gh();
        }
        if (i8 == 4) {
            return new gg();
        }
        if (i8 == 5) {
            return f8920a;
        }
        if (i8 != 6) {
            this.f8925f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f8921b;
        if (bcVar == null) {
            synchronized (gh.class) {
                try {
                    bcVar = f8921b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f8920a);
                        f8921b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

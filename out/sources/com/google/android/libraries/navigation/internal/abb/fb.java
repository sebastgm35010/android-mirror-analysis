package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class fb extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final fb f8828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f8829b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8830c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f8831d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f8832e = 2;

    static {
        fb fbVar = new fb();
        f8828a = fbVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(fb.class, fbVar);
    }

    private fb() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f8832e);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f8828a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001ᐉ\u0000", new Object[]{com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new fb();
        }
        if (i8 == 4) {
            return new fa();
        }
        if (i8 == 5) {
            return f8828a;
        }
        if (i8 != 6) {
            this.f8832e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f8829b;
        if (bcVar == null) {
            synchronized (fb.class) {
                try {
                    bcVar = f8829b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f8828a);
                        f8829b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class nd extends com.google.android.libraries.navigation.internal.adh.be implements com.google.android.libraries.navigation.internal.adh.bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final nd f9460a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9461b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9462c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f9463d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f9464e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f9465f = 2;

    static {
        nd ndVar = new nd();
        f9460a = ndVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(nd.class, ndVar);
    }

    private nd() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f9465f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9460a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0001\u0001ᐉ\u0000\u0002ဉ\u0001", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new nd();
        }
        if (i8 == 4) {
            return new nc();
        }
        if (i8 == 5) {
            return f9460a;
        }
        if (i8 != 6) {
            this.f9465f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9461b;
        if (bcVar == null) {
            synchronized (nd.class) {
                try {
                    bcVar = f9461b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9460a);
                        f9461b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

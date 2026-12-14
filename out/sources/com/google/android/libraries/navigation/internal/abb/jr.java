package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class jr extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final jr f9177a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9178b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9179c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f9180d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f9181e = 2;

    static {
        jr jrVar = new jr();
        f9177a = jrVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(jr.class, jrVar);
    }

    private jr() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f9181e);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9177a, "\u0001\u0001\u0000\u0001\u0004\u0004\u0001\u0000\u0000\u0001\u0004ᐉ\u0003", new Object[]{com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new jr();
        }
        if (i8 == 4) {
            return new jq();
        }
        if (i8 == 5) {
            return f9177a;
        }
        if (i8 != 6) {
            this.f9181e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9178b;
        if (bcVar == null) {
            synchronized (jr.class) {
                try {
                    bcVar = f9178b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9177a);
                        f9178b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class ix extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ix f9119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9120b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9121c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f9122d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f9123e = 2;

    static {
        ix ixVar = new ix();
        f9119a = ixVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ix.class, ixVar);
    }

    private ix() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f9123e);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9119a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001ᐉ\u0000", new Object[]{com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new ix();
        }
        if (i8 == 4) {
            return new iw();
        }
        if (i8 == 5) {
            return f9119a;
        }
        if (i8 != 6) {
            this.f9123e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9120b;
        if (bcVar == null) {
            synchronized (ix.class) {
                try {
                    bcVar = f9120b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9119a);
                        f9120b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

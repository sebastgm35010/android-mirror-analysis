package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class sl extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final sl f9866a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9867b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9868c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f9869d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f9870e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f9871f = 2;

    static {
        sl slVar = new sl();
        f9866a = slVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(sl.class, slVar);
    }

    private sl() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f9871f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9866a, "\u0001\u0002\u0000\u0001\u0002\u0003\u0002\u0000\u0000\u0001\u0002ဉ\u0001\u0003ᐉ\u0000", new Object[]{com.umeng.analytics.pro.bc.aL, "e", "d"});
        }
        if (i8 == 3) {
            return new sl();
        }
        if (i8 == 4) {
            return new sk();
        }
        if (i8 == 5) {
            return f9866a;
        }
        if (i8 != 6) {
            this.f9871f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9867b;
        if (bcVar == null) {
            synchronized (sl.class) {
                try {
                    bcVar = f9867b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9866a);
                        f9867b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

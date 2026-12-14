package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class or extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final or f9567a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9568b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9569c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f9570d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f9571e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f9572f = 2;

    static {
        or orVar = new or();
        f9567a = orVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(or.class, orVar);
    }

    private or() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f9572f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9567a, "\u0001\u0002\u0000\u0001\u0002\u0004\u0002\u0000\u0000\u0001\u0002ᐉ\u0000\u0004ဉ\u0002", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new or();
        }
        if (i8 == 4) {
            return new oq();
        }
        if (i8 == 5) {
            return f9567a;
        }
        if (i8 != 6) {
            this.f9572f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9568b;
        if (bcVar == null) {
            synchronized (or.class) {
                try {
                    bcVar = f9568b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9567a);
                        f9568b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

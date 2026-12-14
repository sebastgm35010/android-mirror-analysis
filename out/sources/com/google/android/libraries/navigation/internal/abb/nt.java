package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class nt extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final nt f9504a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9505b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9506c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private nx f9507d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f9508e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f9509f = 2;

    static {
        nt ntVar = new nt();
        f9504a = ntVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(nt.class, ntVar);
    }

    private nt() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f9509f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9504a, "\u0001\u0002\u0000\u0001\u0002\u0003\u0002\u0000\u0000\u0001\u0002ဉ\u0001\u0003ᐉ\u0002", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new nt();
        }
        if (i8 == 4) {
            return new ns();
        }
        if (i8 == 5) {
            return f9504a;
        }
        if (i8 != 6) {
            this.f9509f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9505b;
        if (bcVar == null) {
            synchronized (nt.class) {
                try {
                    bcVar = f9505b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9504a);
                        f9505b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

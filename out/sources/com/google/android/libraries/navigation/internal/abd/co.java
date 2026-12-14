package com.google.android.libraries.navigation.internal.abd;

/* JADX INFO: loaded from: classes4.dex */
public final class co extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final co f10097a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f10098c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f10100d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f10101e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10099b = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.adh.bz f10102f = com.google.android.libraries.navigation.internal.adh.dj.f15216a;

    static {
        co coVar = new co();
        f10097a = coVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(co.class, coVar);
    }

    private co() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f10097a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new co();
        }
        if (i8 == 4) {
            return new cj();
        }
        if (i8 == 5) {
            return f10097a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f10098c;
        if (bcVar == null) {
            synchronized (co.class) {
                try {
                    bcVar = f10098c;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10097a);
                        f10098c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

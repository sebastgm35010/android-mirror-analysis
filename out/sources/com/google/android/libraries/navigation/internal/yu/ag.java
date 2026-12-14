package com.google.android.libraries.navigation.internal.yu;

/* JADX INFO: loaded from: classes4.dex */
public final class ag extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ag f40962a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f40963f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f40964b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f40965c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f40966d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f40967e;

    static {
        ag agVar = new ag();
        f40962a = agVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ag.class, agVar);
    }

    private ag() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f40962a, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002ခ\u0001\u0003ခ\u0002", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new ag();
        }
        if (i8 == 4) {
            return new af();
        }
        if (i8 == 5) {
            return f40962a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f40963f;
        if (bcVar == null) {
            synchronized (ag.class) {
                try {
                    bcVar = f40963f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f40962a);
                        f40963f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

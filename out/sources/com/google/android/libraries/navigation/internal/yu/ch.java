package com.google.android.libraries.navigation.internal.yu;

/* JADX INFO: loaded from: classes4.dex */
public final class ch extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ch f41142a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f41143d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f41144b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f41145c;

    static {
        ch chVar = new ch();
        f41142a = chVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ch.class, chVar);
    }

    private ch() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f41142a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"b", com.umeng.analytics.pro.bc.aL, cf.f41136a});
        }
        if (i8 == 3) {
            return new ch();
        }
        if (i8 == 4) {
            return new ce();
        }
        if (i8 == 5) {
            return f41142a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f41143d;
        if (bcVar == null) {
            synchronized (ch.class) {
                try {
                    bcVar = f41143d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f41142a);
                        f41143d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

package com.google.android.libraries.navigation.internal.abd;

/* JADX INFO: loaded from: classes4.dex */
public final class am extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final am f9950a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9951b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9952c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f9953d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private at f9954e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f9955f;

    static {
        am amVar = new am();
        f9950a = amVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(am.class, amVar);
    }

    private am() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9950a, "\u0001\u0002\u0000\u0002\u001b9\u0002\u0000\u0000\u0000\u001bဉ\u001d9ဉ6", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e", "f"});
        }
        if (i8 == 3) {
            return new am();
        }
        if (i8 == 4) {
            return new al();
        }
        if (i8 == 5) {
            return f9950a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9951b;
        if (bcVar == null) {
            synchronized (am.class) {
                try {
                    bcVar = f9951b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9950a);
                        f9951b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

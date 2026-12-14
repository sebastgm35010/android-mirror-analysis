package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class eg extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final eg f13718a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f13719c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13720b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f13721d;

    static {
        eg egVar = new eg();
        f13718a = egVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(eg.class, egVar);
    }

    private eg() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f13718a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"d", "b", com.google.android.libraries.navigation.internal.ace.eu.f11956a});
        }
        if (i8 == 3) {
            return new eg();
        }
        if (i8 == 4) {
            return new ef();
        }
        if (i8 == 5) {
            return f13718a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f13719c;
        if (bcVar == null) {
            synchronized (eg.class) {
                try {
                    bcVar = f13719c;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13718a);
                        f13719c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

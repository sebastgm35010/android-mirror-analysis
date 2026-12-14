package com.google.android.libraries.navigation.internal.abd;

/* JADX INFO: loaded from: classes4.dex */
public final class cs extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final cs f10121a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f10122c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f10123b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f10124d;

    static {
        cs csVar = new cs();
        f10121a = csVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(cs.class, csVar);
    }

    private cs() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
        com.google.android.libraries.navigation.internal.adh.bj bjVar = com.google.android.libraries.navigation.internal.adh.bj.f15127a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f10121a, "\u0001\u0001\u0000\u0001@@\u0001\u0000\u0000\u0000@ဇ\u001e", new Object[]{"d", "b"});
        }
        if (i8 == 3) {
            return new cs();
        }
        if (i8 == 4) {
            return new cr();
        }
        if (i8 == 5) {
            return f10121a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f10122c;
        if (bcVar == null) {
            synchronized (cs.class) {
                try {
                    bcVar = f10122c;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10121a);
                        f10122c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

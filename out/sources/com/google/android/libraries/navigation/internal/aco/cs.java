package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class cs extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final cs f13591a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f13592b;

    static {
        cs csVar = new cs();
        f13591a = csVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(cs.class, csVar);
    }

    private cs() {
        com.google.android.libraries.navigation.internal.adh.bj bjVar = com.google.android.libraries.navigation.internal.adh.bj.f15127a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f13591a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new cs();
        }
        if (i8 == 4) {
            return new cr();
        }
        if (i8 == 5) {
            return f13591a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f13592b;
        if (bcVar == null) {
            synchronized (cs.class) {
                try {
                    bcVar = f13592b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13591a);
                        f13592b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

package com.google.android.libraries.navigation.internal.abd;

/* JADX INFO: loaded from: classes4.dex */
public final class ec extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ec f10228a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f10229e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10230b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f10231c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f10232d = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f10233f;

    static {
        ec ecVar = new ec();
        f10228a = ecVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ec.class, ecVar);
    }

    private ec() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f10228a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new ec();
        }
        if (i8 == 4) {
            return new eb();
        }
        if (i8 == 5) {
            return f10228a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f10229e;
        if (bcVar == null) {
            synchronized (ec.class) {
                try {
                    bcVar = f10229e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10228a);
                        f10229e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

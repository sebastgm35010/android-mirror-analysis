package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class ec extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ec f13706a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f13707e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13708b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13709c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f13710d;

    static {
        ec ecVar = new ec();
        f13706a = ecVar;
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
            com.google.android.libraries.navigation.internal.adh.bo boVar = com.google.android.libraries.navigation.internal.ace.eu.f11956a;
            return new com.google.android.libraries.navigation.internal.adh.dk(f13706a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"b", com.umeng.analytics.pro.bc.aL, boVar, "d", boVar});
        }
        if (i8 == 3) {
            return new ec();
        }
        if (i8 == 4) {
            return new eb();
        }
        if (i8 == 5) {
            return f13706a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f13707e;
        if (bcVar == null) {
            synchronized (ec.class) {
                try {
                    bcVar = f13707e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13706a);
                        f13707e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

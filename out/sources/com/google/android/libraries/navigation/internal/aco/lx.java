package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class lx extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final lx f14495a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f14496d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14497b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f14498c = "";

    static {
        lx lxVar = new lx();
        f14495a = lxVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(lx.class, lxVar);
    }

    private lx() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f14495a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new lx();
        }
        if (i8 == 4) {
            return new lw();
        }
        if (i8 == 5) {
            return f14495a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f14496d;
        if (bcVar == null) {
            synchronized (lx.class) {
                try {
                    bcVar = f14496d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f14495a);
                        f14496d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

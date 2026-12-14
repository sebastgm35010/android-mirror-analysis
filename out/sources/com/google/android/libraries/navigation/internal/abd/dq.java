package com.google.android.libraries.navigation.internal.abd;

/* JADX INFO: loaded from: classes4.dex */
public final class dq extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final dq f10208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f10209b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f10210c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private dp f10211d;

    static {
        dq dqVar = new dq();
        f10208a = dqVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(dq.class, dqVar);
    }

    private dq() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f10208a, "\u0001\u0001\u0000\u0001\n\n\u0001\u0000\u0000\u0000\nဉ\u000b", new Object[]{com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new dq();
        }
        if (i8 == 4) {
            return new dm();
        }
        if (i8 == 5) {
            return f10208a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f10209b;
        if (bcVar == null) {
            synchronized (dq.class) {
                try {
                    bcVar = f10209b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10208a);
                        f10209b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

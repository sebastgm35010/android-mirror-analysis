package com.google.android.libraries.navigation.internal.abd;

/* JADX INFO: loaded from: classes4.dex */
public final class dg extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final dg f10188a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f10189c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f10190b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f10191d;

    static {
        dg dgVar = new dg();
        f10188a = dgVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(dg.class, dgVar);
    }

    private dg() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f10188a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဇ\u0000", new Object[]{"d", "b"});
        }
        if (i8 == 3) {
            return new dg();
        }
        if (i8 == 4) {
            return new df();
        }
        if (i8 == 5) {
            return f10188a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f10189c;
        if (bcVar == null) {
            synchronized (dg.class) {
                try {
                    bcVar = f10189c;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10188a);
                        f10189c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

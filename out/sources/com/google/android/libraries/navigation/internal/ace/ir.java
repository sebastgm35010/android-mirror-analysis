package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class ir extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ir f12348a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f12349d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12350b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12351c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f12352e;

    static {
        ir irVar = new ir();
        f12348a = irVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ir.class, irVar);
    }

    private ir() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f12348a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"e", "b", jc.f12377a, com.umeng.analytics.pro.bc.aL, je.f12383a});
        }
        if (i8 == 3) {
            return new ir();
        }
        if (i8 == 4) {
            return new iq();
        }
        if (i8 == 5) {
            return f12348a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f12349d;
        if (bcVar == null) {
            synchronized (ir.class) {
                try {
                    bcVar = f12349d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12348a);
                        f12349d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

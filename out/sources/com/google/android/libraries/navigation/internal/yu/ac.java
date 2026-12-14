package com.google.android.libraries.navigation.internal.yu;

/* JADX INFO: loaded from: classes4.dex */
public final class ac extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ac f40948a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f40949b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f40950c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.yw.d f40951d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.yw.d f40952e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.yw.b f40953f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte f40954g = 2;

    static {
        ac acVar = new ac();
        f40948a = acVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ac.class, acVar);
    }

    private ac() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f40954g);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f40948a, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0003\u0001ᐉ\u0000\u0002ᐉ\u0001\u0003ᐉ\u0002", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e", "f"});
        }
        if (i8 == 3) {
            return new ac();
        }
        if (i8 == 4) {
            return new ab();
        }
        if (i8 == 5) {
            return f40948a;
        }
        if (i8 != 6) {
            this.f40954g = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f40949b;
        if (bcVar == null) {
            synchronized (ac.class) {
                try {
                    bcVar = f40949b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f40948a);
                        f40949b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

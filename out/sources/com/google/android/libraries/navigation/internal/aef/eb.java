package com.google.android.libraries.navigation.internal.aef;

/* JADX INFO: loaded from: classes4.dex */
public final class eb extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final eb f16745a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f16746g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f16747b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f16749d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f16750e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16748c = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private byte f16752h = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f16751f = com.google.android.libraries.navigation.internal.adh.dj.f15216a;

    static {
        eb ebVar = new eb();
        f16745a = ebVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(eb.class, ebVar);
    }

    private eb() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f16752h);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f16745a, "\u0001\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0001\u0003\u0001င\u0000\u0002м\u0000\u0003м\u0000\u0004м\u0000\u0005\u001b", new Object[]{"d", com.umeng.analytics.pro.bc.aL, "b", "e", ej.class, dz.class, ed.class, "f", com.google.android.libraries.navigation.internal.ado.h.class});
        }
        if (i8 == 3) {
            return new eb();
        }
        if (i8 == 4) {
            return new ea();
        }
        if (i8 == 5) {
            return f16745a;
        }
        if (i8 != 6) {
            this.f16752h = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f16746g;
        if (bcVar == null) {
            synchronized (eb.class) {
                try {
                    bcVar = f16746g;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f16745a);
                        f16746g = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

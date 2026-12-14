package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class hw extends com.google.android.libraries.navigation.internal.adh.be implements com.google.android.libraries.navigation.internal.adh.bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final hw f12250a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f12251f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12253c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bq f12254d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bq f12255e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f12256g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private byte f12257h = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.x f12252b = com.google.android.libraries.navigation.internal.adh.x.f15339b;

    static {
        hw hwVar = new hw();
        f12250a = hwVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(hw.class, hwVar);
    }

    private hw() {
        com.google.android.libraries.navigation.internal.adh.bj bjVar = com.google.android.libraries.navigation.internal.adh.bj.f15127a;
        this.f12254d = bjVar;
        this.f12255e = bjVar;
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f12257h);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f12250a, "\u0001\u0004\u0000\u0001\u0001\u0006\u0004\u0000\u0002\u0000\u0001ည\u0000\u0003'\u0005'\u0006င\u0001", new Object[]{"g", "b", "d", "e", com.umeng.analytics.pro.bc.aL});
        }
        if (i8 == 3) {
            return new hw();
        }
        if (i8 == 4) {
            return new hv();
        }
        if (i8 == 5) {
            return f12250a;
        }
        if (i8 != 6) {
            this.f12257h = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f12251f;
        if (bcVar == null) {
            synchronized (hw.class) {
                try {
                    bcVar = f12251f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12250a);
                        f12251f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

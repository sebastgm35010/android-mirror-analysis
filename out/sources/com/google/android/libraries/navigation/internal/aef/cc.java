package com.google.android.libraries.navigation.internal.aef;

/* JADX INFO: loaded from: classes4.dex */
public final class cc extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final cc f16561a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f16562g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bq f16563b = com.google.android.libraries.navigation.internal.adh.bj.f15127a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f16564c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f16565d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f16566e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f16567f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f16568h;

    static {
        cc ccVar = new cc();
        f16561a = ccVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(cc.class, ccVar);
    }

    private cc() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f16561a, "\u0001\u0005\u0000\u0001\u0001\u0007\u0005\u0000\u0001\u0000\u0001\u0016\u0002ဇ\u0000\u0005ဇ\u0002\u0006ဇ\u0003\u0007ဇ\u0004", new Object[]{com.umeng.analytics.pro.bc.aM, "b", com.umeng.analytics.pro.bc.aL, "d", "e", "f"});
        }
        if (i8 == 3) {
            return new cc();
        }
        if (i8 == 4) {
            return new cb();
        }
        if (i8 == 5) {
            return f16561a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f16562g;
        if (bcVar == null) {
            synchronized (cc.class) {
                try {
                    bcVar = f16562g;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f16561a);
                        f16562g = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

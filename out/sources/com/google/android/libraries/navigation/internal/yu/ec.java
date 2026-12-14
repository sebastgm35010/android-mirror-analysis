package com.google.android.libraries.navigation.internal.yu;

/* JADX INFO: loaded from: classes4.dex */
public final class ec extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ec f41292a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f41293b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.adh.cs f41294c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.adh.cs f41295d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.adh.cs f41296e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.adh.cs f41297f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.adh.cs f41298g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.adh.cs f41299h;

    static {
        ec ecVar = new ec();
        f41292a = ecVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ec.class, ecVar);
    }

    private ec() {
        com.google.android.libraries.navigation.internal.adh.cs csVar = com.google.android.libraries.navigation.internal.adh.cs.f15184a;
        this.f41294c = csVar;
        this.f41295d = csVar;
        this.f41296e = csVar;
        this.f41297f = csVar;
        this.f41298g = csVar;
        this.f41299h = csVar;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f41292a, "\u0001\u0006\u0000\u0000\u0001\r\u0006\u0006\u0000\u0000\u00012\u00022\u00032\u000b2\f2\r2", new Object[]{com.umeng.analytics.pro.bc.aL, dw.f41286a, "d", dy.f41288a, "e", ea.f41290a, "f", dx.f41287a, "g", dz.f41289a, com.umeng.analytics.pro.bc.aM, eb.f41291a});
        }
        if (i8 == 3) {
            return new ec();
        }
        if (i8 == 4) {
            return new dv();
        }
        if (i8 == 5) {
            return f41292a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f41293b;
        if (bcVar == null) {
            synchronized (ec.class) {
                try {
                    bcVar = f41293b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f41292a);
                        f41293b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

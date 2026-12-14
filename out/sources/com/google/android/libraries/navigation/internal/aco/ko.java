package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class ko extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ko f14379a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f14380h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14381b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public je f14384e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.x f14385f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.x f14386g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private byte f14387i = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14382c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f14383d = 1;

    static {
        ko koVar = new ko();
        f14379a = koVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ko.class, koVar);
    }

    private ko() {
        com.google.android.libraries.navigation.internal.adh.x xVar = com.google.android.libraries.navigation.internal.adh.x.f15339b;
        this.f14385f = xVar;
        this.f14386g = xVar;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f14387i);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f14379a, "\u0001\u0005\u0000\u0001\u0001\u0007\u0005\u0000\u0000\u0001\u0001᠌\u0000\u0002᠌\u0001\u0005ᐉ\u0002\u0006ည\u0003\u0007ည\u0004", new Object[]{"b", com.umeng.analytics.pro.bc.aL, com.google.android.libraries.navigation.internal.acv.ac.f14745a, "d", km.f14374a, "e", "f", "g"});
        }
        if (i8 == 3) {
            return new ko();
        }
        if (i8 == 4) {
            return new kl();
        }
        if (i8 == 5) {
            return f14379a;
        }
        if (i8 != 6) {
            this.f14387i = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f14380h;
        if (bcVar == null) {
            synchronized (ko.class) {
                try {
                    bcVar = f14380h;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f14379a);
                        f14380h = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

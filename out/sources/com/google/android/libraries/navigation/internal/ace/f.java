package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f11996a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f11997d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11998b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private bs f12000e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private bs f12001f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte f12002g = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.x f11999c = com.google.android.libraries.navigation.internal.adh.x.f15339b;

    static {
        f fVar = new f();
        f11996a = fVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(f.class, fVar);
    }

    private f() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f12002g);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f11996a, "\u0001\u0003\u0000\u0001\u0001ϩ\u0003\u0000\u0000\u0002\u0001ည\u0000Ϩᐉ\u0002ϩᐉ\u0003", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "e", "f"});
        }
        if (i8 == 3) {
            return new f();
        }
        if (i8 == 4) {
            return new e();
        }
        if (i8 == 5) {
            return f11996a;
        }
        if (i8 != 6) {
            this.f12002g = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f11997d;
        if (bcVar == null) {
            synchronized (f.class) {
                try {
                    bcVar = f11997d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11996a);
                        f11997d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

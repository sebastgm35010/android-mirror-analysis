package com.google.android.libraries.navigation.internal.yv;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f41846a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f41847f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f41848b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public fp f41849c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f41850d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f41851e;

    static {
        f fVar = new f();
        f41846a = fVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(f.class, fVar);
    }

    private f() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f41846a, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002᠌\u0001\u0003င\u0002", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", d.f41675a, "e"});
        }
        if (i8 == 3) {
            return new f();
        }
        if (i8 == 4) {
            return new c();
        }
        if (i8 == 5) {
            return f41846a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f41847f;
        if (bcVar == null) {
            synchronized (f.class) {
                try {
                    bcVar = f41847f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f41846a);
                        f41847f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

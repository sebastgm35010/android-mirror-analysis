package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f11756a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f11757f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11758b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f f11759c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11761e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ho f11762g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private byte f11763h = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11760d = 1;

    static {
        d dVar = new d();
        f11756a = dVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(d.class, dVar);
    }

    private d() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f11763h);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f11756a, "\u0001\u0004\u0000\u0001\u0001\u0005\u0004\u0000\u0000\u0002\u0001ᐉ\u0000\u0002᠌\u0001\u0004င\u0002\u0005ᐉ\u0003", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", a.f11455a, "e", "g"});
        }
        if (i8 == 3) {
            return new d();
        }
        if (i8 == 4) {
            return new c();
        }
        if (i8 == 5) {
            return f11756a;
        }
        if (i8 != 6) {
            this.f11763h = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f11757f;
        if (bcVar == null) {
            synchronized (d.class) {
                try {
                    bcVar = f11757f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11756a);
                        f11757f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

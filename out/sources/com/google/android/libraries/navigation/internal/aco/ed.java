package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class ed extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ed f13711a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f13712f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13713b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public bm f13714c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ec f13715d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public gl f13716e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte f13717g = 2;

    static {
        ed edVar = new ed();
        f13711a = edVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ed.class, edVar);
    }

    private ed() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f13717g);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f13711a, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0001\u0001ဉ\u0000\u0002ဉ\u0001\u0003ᐉ\u0002", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new ed();
        }
        if (i8 == 4) {
            return new ea();
        }
        if (i8 == 5) {
            return f13711a;
        }
        if (i8 != 6) {
            this.f13717g = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f13712f;
        if (bcVar == null) {
            synchronized (ed.class) {
                try {
                    bcVar = f13712f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13711a);
                        f13712f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

package com.google.android.libraries.navigation.internal.abd;

/* JADX INFO: loaded from: classes4.dex */
public final class eo extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final eo f10266a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f10267g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10268b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10269c = 3;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bt f10270d = com.google.android.libraries.navigation.internal.adh.cm.f15173a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f10271e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f10272f = "";

    static {
        eo eoVar = new eo();
        f10266a = eoVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(eo.class, eoVar);
    }

    private eo() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f10266a, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001င\u0000\u0002\u0014\u0003ဈ\u0001\u0004ဈ\u0002", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e", "f"});
        }
        if (i8 == 3) {
            return new eo();
        }
        if (i8 == 4) {
            return new en();
        }
        if (i8 == 5) {
            return f10266a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f10267g;
        if (bcVar == null) {
            synchronized (eo.class) {
                try {
                    bcVar = f10267g;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10266a);
                        f10267g = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

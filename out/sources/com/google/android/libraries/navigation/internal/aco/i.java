package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class i extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f14127a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f14128e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14129b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14130c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f14131d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f14132f;

    static {
        i iVar = new i();
        f14127a = iVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(i.class, iVar);
    }

    private i() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f14127a, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002", new Object[]{"f", "b", f.f13809a, com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new i();
        }
        if (i8 == 4) {
            return new h();
        }
        if (i8 == 5) {
            return f14127a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f14128e;
        if (bcVar == null) {
            synchronized (i.class) {
                try {
                    bcVar = f14128e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f14127a);
                        f14128e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class dh extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final dh f13625a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f13626f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13627b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f13628c = com.google.android.libraries.navigation.internal.adh.dj.f15216a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f13629d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.x f13630e = com.google.android.libraries.navigation.internal.adh.x.f15339b;

    static {
        dh dhVar = new dh();
        f13625a = dhVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(dh.class, dhVar);
    }

    private dh() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f13625a, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ည\u0001", new Object[]{"b", com.umeng.analytics.pro.bc.aL, v.class, "d", "e"});
        }
        if (i8 == 3) {
            return new dh();
        }
        if (i8 == 4) {
            return new dg();
        }
        if (i8 == 5) {
            return f13625a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f13626f;
        if (bcVar == null) {
            synchronized (dh.class) {
                try {
                    bcVar = f13626f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13625a);
                        f13626f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

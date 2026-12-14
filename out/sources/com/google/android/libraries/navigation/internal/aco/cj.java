package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class cj extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final cj f13560a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f13561f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13562b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13563c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public cg f13565e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte f13566g = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f13564d = "";

    static {
        cj cjVar = new cj();
        f13560a = cjVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(cj.class, cjVar);
    }

    private cj() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f13566g);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f13560a, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0001\u0001᠌\u0000\u0002ဈ\u0001\u0003ᐉ\u0002", new Object[]{"b", com.umeng.analytics.pro.bc.aL, ch.f13552a, "d", "e"});
        }
        if (i8 == 3) {
            return new cj();
        }
        if (i8 == 4) {
            return new cc();
        }
        if (i8 == 5) {
            return f13560a;
        }
        if (i8 != 6) {
            this.f13566g = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f13561f;
        if (bcVar == null) {
            synchronized (cj.class) {
                try {
                    bcVar = f13561f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13560a);
                        f13561f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

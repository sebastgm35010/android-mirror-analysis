package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class fr extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final fr f13888a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f13889g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13890b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13891c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.acr.q f13892d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private byte f13895h = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f13893e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f13894f = "";

    static {
        fr frVar = new fr();
        f13888a = frVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(fr.class, frVar);
    }

    private fr() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f13895h);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f13888a, "\u0001\u0004\u0000\u0001\u0001\u0005\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0003ဈ\u0003\u0005ဈ\u0002", new Object[]{"b", com.umeng.analytics.pro.bc.aL, fp.f13883a, "d", "f", "e"});
        }
        if (i8 == 3) {
            return new fr();
        }
        if (i8 == 4) {
            return new fo();
        }
        if (i8 == 5) {
            return f13888a;
        }
        if (i8 != 6) {
            this.f13895h = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f13889g;
        if (bcVar == null) {
            synchronized (fr.class) {
                try {
                    bcVar = f13889g;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13888a);
                        f13889g = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

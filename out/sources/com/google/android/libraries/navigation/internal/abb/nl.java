package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class nl extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final nl f9481a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9482f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9483b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public lj f9484c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.yv.dh f9485d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.abk.d f9486e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private nx f9487g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private byte f9488h = 2;

    static {
        nl nlVar = new nl();
        f9481a = nlVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(nl.class, nlVar);
    }

    private nl() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f9488h);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9481a, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0002\u0001ဉ\u0000\u0002ᐉ\u0001\u0003ဉ\u0003\u0004ᐉ\u0002", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "g", "e"});
        }
        if (i8 == 3) {
            return new nl();
        }
        if (i8 == 4) {
            return new nk();
        }
        if (i8 == 5) {
            return f9481a;
        }
        if (i8 != 6) {
            this.f9488h = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9482f;
        if (bcVar == null) {
            synchronized (nl.class) {
                try {
                    bcVar = f9482f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9481a);
                        f9482f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

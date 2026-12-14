package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class db extends com.google.android.libraries.navigation.internal.adh.be implements com.google.android.libraries.navigation.internal.adh.bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final db f11764a;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f11765j;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11766b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11767c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ay f11768d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public em f11769e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public fi f11770f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public jl f11771g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ha f11772h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public gg f11773i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private byte f11774k = 2;

    static {
        db dbVar = new db();
        f11764a = dbVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(db.class, dbVar);
    }

    private db() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f11774k);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f11764a, "\u0001\u0007\u0000\u0001\u0001\t\u0007\u0000\u0000\u0001\u0001င\u0000\u0002ဉ\u0001\u0003ᐉ\u0002\u0004ဉ\u0003\u0006ဉ\u0005\bဉ\u0006\tဉ\u0007", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e", "f", "g", com.umeng.analytics.pro.bc.aM, com.umeng.analytics.pro.bc.aI});
        }
        if (i8 == 3) {
            return new db();
        }
        if (i8 == 4) {
            return new da();
        }
        if (i8 == 5) {
            return f11764a;
        }
        if (i8 != 6) {
            this.f11774k = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f11765j;
        if (bcVar == null) {
            synchronized (db.class) {
                try {
                    bcVar = f11765j;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11764a);
                        f11765j = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

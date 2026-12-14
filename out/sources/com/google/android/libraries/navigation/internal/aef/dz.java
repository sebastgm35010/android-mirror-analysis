package com.google.android.libraries.navigation.internal.aef;

/* JADX INFO: loaded from: classes4.dex */
public final class dz extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final dz f16738a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f16739e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f16740b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public id f16741c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ij f16742d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f16743f = 2;

    static {
        dz dzVar = new dz();
        f16738a = dzVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(dz.class, dzVar);
    }

    private dz() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f16743f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f16738a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0002\u0001ᐉ\u0000\u0002ᐉ\u0001", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new dz();
        }
        if (i8 == 4) {
            return new dy();
        }
        if (i8 == 5) {
            return f16738a;
        }
        if (i8 != 6) {
            this.f16743f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f16739e;
        if (bcVar == null) {
            synchronized (dz.class) {
                try {
                    bcVar = f16739e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f16738a);
                        f16739e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

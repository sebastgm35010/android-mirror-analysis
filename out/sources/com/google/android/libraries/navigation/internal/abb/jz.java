package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class jz extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final jz f9200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9201b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9202c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acn.al f9203d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private nx f9204e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f9205f = 2;

    static {
        jz jzVar = new jz();
        f9200a = jzVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(jz.class, jzVar);
    }

    private jz() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f9205f);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9200a, "\u0001\u0002\u0000\u0001\u0002\u0003\u0002\u0000\u0000\u0001\u0002ᐉ\u0000\u0003ဉ\u0001", new Object[]{com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new jz();
        }
        if (i8 == 4) {
            return new jy();
        }
        if (i8 == 5) {
            return f9200a;
        }
        if (i8 != 6) {
            this.f9205f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9201b;
        if (bcVar == null) {
            synchronized (jz.class) {
                try {
                    bcVar = f9201b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9200a);
                        f9201b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

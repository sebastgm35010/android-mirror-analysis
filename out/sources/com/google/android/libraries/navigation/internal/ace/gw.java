package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class gw extends com.google.android.libraries.navigation.internal.adh.be implements com.google.android.libraries.navigation.internal.adh.bf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final gw f12177a;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f12178i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12179b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f12183f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f12184g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public fq f12185h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private byte f12186j = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.x f12180c = com.google.android.libraries.navigation.internal.adh.x.f15339b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f12181d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f12182e = -1;

    static {
        gw gwVar = new gw();
        f12177a = gwVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(gw.class, gwVar);
    }

    private gw() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f12186j);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f12177a, "\u0001\u0006\u0000\u0001\u0001\u0007\u0006\u0000\u0000\u0001\u0001ည\u0000\u0003င\u0001\u0004င\u0003\u0005ဆ\u0004\u0006ဂ\u0002\u0007ᐉ\u0006", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "f", "g", "e", com.umeng.analytics.pro.bc.aM});
        }
        if (i8 == 3) {
            return new gw();
        }
        if (i8 == 4) {
            return new gv();
        }
        if (i8 == 5) {
            return f12177a;
        }
        if (i8 != 6) {
            this.f12186j = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f12178i;
        if (bcVar == null) {
            synchronized (gw.class) {
                try {
                    bcVar = f12178i;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12177a);
                        f12178i = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

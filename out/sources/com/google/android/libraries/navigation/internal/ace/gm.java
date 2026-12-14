package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class gm extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final gm f12156a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f12157g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12159c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f12160d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f12162f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f12163h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private byte f12164i = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.x f12158b = com.google.android.libraries.navigation.internal.adh.x.f15339b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12161e = 1;

    static {
        gm gmVar = new gm();
        f12156a = gmVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(gm.class, gmVar);
    }

    private gm() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f12164i);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f12156a, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ည\u0000\u0002င\u0002\u0003င\u0001\u0004᠌\u0003\u0005င\u0004", new Object[]{com.umeng.analytics.pro.bc.aM, "b", "d", com.umeng.analytics.pro.bc.aL, "e", gj.f12151a, "f"});
        }
        if (i8 == 3) {
            return new gm();
        }
        if (i8 == 4) {
            return new gl();
        }
        if (i8 == 5) {
            return f12156a;
        }
        if (i8 != 6) {
            this.f12164i = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f12157g;
        if (bcVar == null) {
            synchronized (gm.class) {
                try {
                    bcVar = f12157g;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12156a);
                        f12157g = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class dk extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final dk f13639a;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f13640j;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13641b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13642c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f13643d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f13644e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f13645f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f13646g;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private byte f13649k = 2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f13647h = "";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f13648i = com.google.android.libraries.navigation.internal.adh.dj.f15216a;

    static {
        dk dkVar = new dk();
        f13639a = dkVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(dk.class, dkVar);
    }

    private dk() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f13649k);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f13639a, "\u0001\u0007\u0000\u0001\u0001\t\u0007\u0000\u0001\u0001\u0001ᴌ\u0000\u0002ဏ\u0001\u0003င\u0002\u0004င\u0003\u0005ဇ\u0004\u0006ဈ\u0005\t\u001b", new Object[]{"b", com.umeng.analytics.pro.bc.aL, de.f13618a, "d", "e", "f", "g", com.umeng.analytics.pro.bc.aM, com.umeng.analytics.pro.bc.aI, dj.class});
        }
        if (i8 == 3) {
            return new dk();
        }
        if (i8 == 4) {
            return new dd();
        }
        if (i8 == 5) {
            return f13639a;
        }
        if (i8 != 6) {
            this.f13649k = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f13640j;
        if (bcVar == null) {
            synchronized (dk.class) {
                try {
                    bcVar = f13640j;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13639a);
                        f13640j = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

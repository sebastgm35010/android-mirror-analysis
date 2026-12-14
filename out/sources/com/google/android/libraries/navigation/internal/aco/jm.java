package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class jm extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final jm f14271a;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f14272i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14273b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ji f14274c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ji f14275d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public dc f14277f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f14278g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f14279h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private byte f14280j = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f14276e = "";

    static {
        jm jmVar = new jm();
        f14271a = jmVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(jm.class, jmVar);
    }

    private jm() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
        this.f14278g = djVar;
        this.f14279h = djVar;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f14280j);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f14271a, "\u0001\u0006\u0000\u0001\u0001\r\u0006\u0000\u0002\u0004\u0001ᐉ\u0001\u0002ᐉ\u0002\u0004ဈ\u0004\u0006ဉ\u0006\bЛ\rЛ", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e", "f", "g", ji.class, com.umeng.analytics.pro.bc.aM, t.class});
        }
        if (i8 == 3) {
            return new jm();
        }
        if (i8 == 4) {
            return new jl();
        }
        if (i8 == 5) {
            return f14271a;
        }
        if (i8 != 6) {
            this.f14280j = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f14272i;
        if (bcVar == null) {
            synchronized (jm.class) {
                try {
                    bcVar = f14272i;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f14271a);
                        f14272i = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

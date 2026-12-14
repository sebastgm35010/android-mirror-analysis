package com.google.android.libraries.navigation.internal.aco;

/* JADX INFO: loaded from: classes4.dex */
public final class ji extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ji f14259a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f14260f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14261b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.acn.z f14263d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte f14265g = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f14262c = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f14264e = "";

    static {
        ji jiVar = new ji();
        f14259a = jiVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ji.class, jiVar);
    }

    private ji() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f14265g);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f14259a, "\u0001\u0003\u0000\u0001\u0001\u000e\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0005ဉ\u0007\u000eဈ\b", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new ji();
        }
        if (i8 == 4) {
            return new jh();
        }
        if (i8 == 5) {
            return f14259a;
        }
        if (i8 != 6) {
            this.f14265g = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f14260f;
        if (bcVar == null) {
            synchronized (ji.class) {
                try {
                    bcVar = f14260f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f14259a);
                        f14260f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

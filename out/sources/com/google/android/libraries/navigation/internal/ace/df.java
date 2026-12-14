package com.google.android.libraries.navigation.internal.ace;

/* JADX INFO: loaded from: classes4.dex */
public final class df extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final df f11779a;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f11780i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11781b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11782c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public dh f11783d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ak f11784e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public dd f11785f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ac f11787h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private byte f11788j = 2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f11786g = com.google.android.libraries.navigation.internal.adh.dj.f15216a;

    static {
        df dfVar = new df();
        f11779a = dfVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(df.class, dfVar);
    }

    private df() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f11788j);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f11779a, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0002\u0001င\u0000\u0002ᐉ\u0001\u0003ဉ\u0002\u0004ဉ\u0003\u0005\u001b\u0006ᐉ\u0004", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e", "f", "g", by.class, com.umeng.analytics.pro.bc.aM});
        }
        if (i8 == 3) {
            return new df();
        }
        if (i8 == 4) {
            return new de();
        }
        if (i8 == 5) {
            return f11779a;
        }
        if (i8 != 6) {
            this.f11788j = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f11780i;
        if (bcVar == null) {
            synchronized (df.class) {
                try {
                    bcVar = f11780i;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11779a);
                        f11780i = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

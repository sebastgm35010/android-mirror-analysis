package com.google.android.libraries.navigation.internal.aef;

/* JADX INFO: loaded from: classes4.dex */
public final class dn extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final dn f16669a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f16670e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f16671b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16672c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f16673d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f16674f;

    static {
        dn dnVar = new dn();
        f16669a = dnVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(dn.class, dnVar);
    }

    private dn() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
        this.f16672c = 15;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f16669a, "\u0001\u0003\u0000\u0001\u0001\u0005\u0003\u0000\u0000\u0000\u0001ဇ\u0000\u0003င\u0002\u0005ဇ\u0003", new Object[]{"f", "b", com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new dn();
        }
        if (i8 == 4) {
            return new dm();
        }
        if (i8 == 5) {
            return f16669a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f16670e;
        if (bcVar == null) {
            synchronized (dn.class) {
                try {
                    bcVar = f16670e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f16669a);
                        f16670e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

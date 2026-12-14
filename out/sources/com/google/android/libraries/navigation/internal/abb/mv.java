package com.google.android.libraries.navigation.internal.abb;

/* JADX INFO: loaded from: classes4.dex */
public final class mv extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final mv f9434a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f9435b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9436c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private nz f9437d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f9438e = 2;

    static {
        mv mvVar = new mv();
        f9434a = mvVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(mv.class, mvVar);
    }

    private mv() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
        com.google.android.libraries.navigation.internal.adh.x xVar = com.google.android.libraries.navigation.internal.adh.x.f15339b;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f9438e);
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f9434a, "\u0001\u0001\u0000\u0001\u0003\u0003\u0001\u0000\u0000\u0000\u0003ဉ\u0002", new Object[]{com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new mv();
        }
        if (i8 == 4) {
            return new mu();
        }
        if (i8 == 5) {
            return f9434a;
        }
        if (i8 != 6) {
            this.f9438e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f9435b;
        if (bcVar == null) {
            synchronized (mv.class) {
                try {
                    bcVar = f9435b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f9434a);
                        f9435b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

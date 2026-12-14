package com.google.android.libraries.navigation.internal.aco;

import com.blankj.utilcode.constant.CacheConstants;

/* JADX INFO: loaded from: classes4.dex */
public final class iz extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final iz f14214a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f14215d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14216b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14217c = CacheConstants.HOUR;

    static {
        iz izVar = new iz();
        f14214a = izVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(iz.class, izVar);
    }

    private iz() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f14214a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001င\u0000", new Object[]{"b", com.umeng.analytics.pro.bc.aL});
        }
        if (i8 == 3) {
            return new iz();
        }
        if (i8 == 4) {
            return new iy();
        }
        if (i8 == 5) {
            return f14214a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f14215d;
        if (bcVar == null) {
            synchronized (iz.class) {
                try {
                    bcVar = f14215d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f14214a);
                        f14215d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

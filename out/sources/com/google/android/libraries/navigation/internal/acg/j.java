package com.google.android.libraries.navigation.internal.acg;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class j extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f12841a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f12842e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12843b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12844c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f12845d;

    static {
        j jVar = new j();
        f12841a = jVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(j.class, jVar);
    }

    private j() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f12841a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new j();
        }
        if (i8 == 4) {
            return new i();
        }
        if (i8 == 5) {
            return f12841a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f12842e;
        if (bcVar == null) {
            synchronized (j.class) {
                try {
                    bcVar = f12842e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12841a);
                        f12842e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

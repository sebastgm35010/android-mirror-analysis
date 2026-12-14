package com.google.android.libraries.navigation.internal.acw;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f14875a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f14876e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14877b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14878c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f14879d;

    static {
        c cVar = new c();
        f14875a = cVar;
        bi.E(c.class, cVar);
    }

    private c() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f14875a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001", new Object[]{"b", bc.aL, "d"});
        }
        if (i8 == 3) {
            return new c();
        }
        if (i8 == 4) {
            return new b();
        }
        if (i8 == 5) {
            return f14875a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f14876e;
        if (bcVar == null) {
            synchronized (c.class) {
                try {
                    bcVar = f14876e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f14875a);
                        f14876e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

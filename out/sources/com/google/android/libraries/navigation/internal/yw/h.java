package com.google.android.libraries.navigation.internal.yw;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f42072a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile dg f42073d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f42074b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f42075c;

    static {
        h hVar = new h();
        f42072a = hVar;
        bi.E(h.class, hVar);
    }

    private h() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f42072a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001င\u0000", new Object[]{"b", bc.aL});
        }
        if (i8 == 3) {
            return new h();
        }
        if (i8 == 4) {
            return new g();
        }
        if (i8 == 5) {
            return f42072a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f42073d;
        if (bcVar == null) {
            synchronized (h.class) {
                try {
                    bcVar = f42073d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f42072a);
                        f42073d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

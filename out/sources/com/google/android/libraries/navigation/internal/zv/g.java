package com.google.android.libraries.navigation.internal.zv;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cs;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class g extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f42717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f42718b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private cs f42719c = cs.f15184a;

    static {
        g gVar = new g();
        f42717a = gVar;
        bi.E(g.class, gVar);
    }

    private g() {
        dj djVar = dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f42717a, "\u0001\u0001\u0000\u0000\u0004\u0004\u0001\u0001\u0000\u0000\u00042", new Object[]{bc.aL, f.f42716a});
        }
        if (i8 == 3) {
            return new g();
        }
        if (i8 == 4) {
            return new e();
        }
        if (i8 == 5) {
            return f42717a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f42718b;
        if (bcVar == null) {
            synchronized (g.class) {
                try {
                    bcVar = f42718b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f42717a);
                        f42718b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

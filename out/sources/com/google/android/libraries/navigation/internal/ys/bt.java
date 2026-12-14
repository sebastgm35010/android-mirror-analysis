package com.google.android.libraries.navigation.internal.ys;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class bt extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bt f40781a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f40782b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f40783c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private bs f40784d;

    static {
        bt btVar = new bt();
        f40781a = btVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bt.class, btVar);
    }

    private bt() {
        dj djVar = dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f40781a, "\u0001\u0001\u0000\u0001\u0002\u0002\u0001\u0000\u0000\u0000\u0002ဉ\u0001", new Object[]{com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new bt();
        }
        if (i8 == 4) {
            return new bp();
        }
        if (i8 == 5) {
            return f40781a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f40782b;
        if (bcVar == null) {
            synchronized (bt.class) {
                try {
                    bcVar = f40782b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f40781a);
                        f40782b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

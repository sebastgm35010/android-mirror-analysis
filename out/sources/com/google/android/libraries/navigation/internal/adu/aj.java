package com.google.android.libraries.navigation.internal.adu;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.google.android.libraries.navigation.internal.aef.lq;

/* JADX INFO: loaded from: classes4.dex */
public final class aj extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final aj f15580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f15581b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15582c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private lq f15583d;

    static {
        aj ajVar = new aj();
        f15580a = ajVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(aj.class, ajVar);
    }

    private aj() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f15580a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new aj();
        }
        if (i8 == 4) {
            return new ai();
        }
        if (i8 == 5) {
            return f15580a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f15581b;
        if (bcVar == null) {
            synchronized (aj.class) {
                try {
                    bcVar = f15581b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f15580a);
                        f15581b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

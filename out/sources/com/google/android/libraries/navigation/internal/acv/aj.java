package com.google.android.libraries.navigation.internal.acv;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class aj extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final aj f14760a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile dg f14761d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14762b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f14763c;

    static {
        aj ajVar = new aj();
        f14760a = ajVar;
        bi.E(aj.class, ajVar);
    }

    private aj() {
        dj djVar = dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f14760a, "\u0001\u0001\u0000\u0001\u0002\u0002\u0001\u0000\u0000\u0000\u0002ဇ\u0000", new Object[]{"b", bc.aL});
        }
        if (i8 == 3) {
            return new aj();
        }
        if (i8 == 4) {
            return new ai();
        }
        if (i8 == 5) {
            return f14760a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f14761d;
        if (bcVar == null) {
            synchronized (aj.class) {
                try {
                    bcVar = f14761d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f14760a);
                        f14761d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

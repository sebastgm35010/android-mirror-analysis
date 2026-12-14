package com.google.android.libraries.navigation.internal.acg;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class bx extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bx f12789a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile dg f12790d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12791b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f12792c;

    static {
        bx bxVar = new bx();
        f12789a = bxVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bx.class, bxVar);
    }

    private bx() {
        com.google.android.libraries.navigation.internal.adh.bj bjVar = com.google.android.libraries.navigation.internal.adh.bj.f15127a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f12789a, "\u0001\u0001\u0000\u0001\n\n\u0001\u0000\u0000\u0000\nဇ\u001e", new Object[]{"b", com.umeng.analytics.pro.bc.aL});
        }
        if (i8 == 3) {
            return new bx();
        }
        if (i8 == 4) {
            return new bw();
        }
        if (i8 == 5) {
            return f12789a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f12790d;
        if (bcVar == null) {
            synchronized (bx.class) {
                try {
                    bcVar = f12790d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12789a);
                        f12790d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

package com.google.android.libraries.navigation.internal.acg;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class bp extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bp f12745a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f12746e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12747b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12748c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f12749d = "";

    static {
        bp bpVar = new bp();
        f12745a = bpVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bp.class, bpVar);
    }

    private bp() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f12745a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001", new Object[]{"b", com.umeng.analytics.pro.bc.aL, bn.f12718a, "d"});
        }
        if (i8 == 3) {
            return new bp();
        }
        if (i8 == 4) {
            return new bm();
        }
        if (i8 == 5) {
            return f12745a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f12746e;
        if (bcVar == null) {
            synchronized (bp.class) {
                try {
                    bcVar = f12746e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12745a);
                        f12746e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

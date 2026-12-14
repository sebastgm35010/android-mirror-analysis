package com.google.android.libraries.navigation.internal.adu;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class bp extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bp f15697a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f15698b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15699c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.zw.b f15700d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f15701e = 2;

    static {
        bp bpVar = new bp();
        f15697a = bpVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bp.class, bpVar);
    }

    private bp() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f15701e);
        }
        if (i8 == 2) {
            return new dk(f15697a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001ᐉ\u0000", new Object[]{com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new bp();
        }
        if (i8 == 4) {
            return new bo();
        }
        if (i8 == 5) {
            return f15697a;
        }
        if (i8 != 6) {
            this.f15701e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f15698b;
        if (bcVar == null) {
            synchronized (bp.class) {
                try {
                    bcVar = f15698b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f15697a);
                        f15698b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

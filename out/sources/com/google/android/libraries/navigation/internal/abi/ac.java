package com.google.android.libraries.navigation.internal.abi;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bj;
import com.google.android.libraries.navigation.internal.adh.bq;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class ac extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ac f10508a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f10509e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10510b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.aed.b f10511c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public bq f10512d = bj.f15127a;

    static {
        ac acVar = new ac();
        f10508a = acVar;
        bi.E(ac.class, acVar);
    }

    private ac() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f10508a, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဉ\u0000\u0002\u0016", new Object[]{"b", bc.aL, "d"});
        }
        if (i8 == 3) {
            return new ac();
        }
        if (i8 == 4) {
            return new ab();
        }
        if (i8 == 5) {
            return f10508a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f10509e;
        if (bcVar == null) {
            synchronized (ac.class) {
                try {
                    bcVar = f10509e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10508a);
                        f10509e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

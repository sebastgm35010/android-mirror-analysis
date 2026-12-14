package com.google.android.libraries.navigation.internal.aeb;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bj;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class n extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f16049a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile dg f16050d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f16051b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.ado.h f16052c;

    static {
        n nVar = new n();
        f16049a = nVar;
        bi.E(n.class, nVar);
    }

    private n() {
        dj djVar = dj.f15216a;
        bj bjVar = bj.f15127a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f16049a, "\u0001\u0001\u0000\u0001\u0003\u0003\u0001\u0000\u0000\u0000\u0003ဉ\u0000", new Object[]{"b", bc.aL});
        }
        if (i8 == 3) {
            return new n();
        }
        if (i8 == 4) {
            return new m();
        }
        if (i8 == 5) {
            return f16049a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f16050d;
        if (bcVar == null) {
            synchronized (n.class) {
                try {
                    bcVar = f16050d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f16049a);
                        f16050d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

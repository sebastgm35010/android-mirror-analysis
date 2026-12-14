package com.google.android.libraries.navigation.internal.adu;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.google.android.libraries.navigation.internal.aef.hv;

/* JADX INFO: loaded from: classes4.dex */
public final class bn extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bn f15692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f15693b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15694c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private hv f15695d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f15696e = 2;

    static {
        bn bnVar = new bn();
        f15692a = bnVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bn.class, bnVar);
    }

    private bn() {
        dj djVar = dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f15696e);
        }
        if (i8 == 2) {
            return new dk(f15692a, "\u0001\u0001\u0000\u0001\u0002\u0002\u0001\u0000\u0000\u0000\u0002ဉ\u0003", new Object[]{com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new bn();
        }
        if (i8 == 4) {
            return new bm();
        }
        if (i8 == 5) {
            return f15692a;
        }
        if (i8 != 6) {
            this.f15696e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f15693b;
        if (bcVar == null) {
            synchronized (bn.class) {
                try {
                    bcVar = f15693b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f15692a);
                        f15693b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

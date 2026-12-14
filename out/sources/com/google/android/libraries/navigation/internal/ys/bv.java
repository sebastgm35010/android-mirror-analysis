package com.google.android.libraries.navigation.internal.ys;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.google.android.libraries.navigation.internal.adh.es;

/* JADX INFO: loaded from: classes4.dex */
public final class bv extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bv f40785a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.adh.bh f40786b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile dg f40787c;

    static {
        bv bvVar = new bv();
        f40785a = bvVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bv.class, bvVar);
        f40786b = com.google.android.libraries.navigation.internal.adh.bi.t(cb.f40803a, bvVar, bvVar, null, 355, es.f15293k, bv.class);
    }

    private bv() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f40785a, "\u0004\u0000", null);
        }
        if (i8 == 3) {
            return new bv();
        }
        if (i8 == 4) {
            return new bu();
        }
        if (i8 == 5) {
            return f40785a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f40787c;
        if (bcVar == null) {
            synchronized (bv.class) {
                try {
                    bcVar = f40787c;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f40785a);
                        f40787c = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

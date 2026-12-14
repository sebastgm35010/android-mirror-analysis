package com.google.android.libraries.navigation.internal.adu;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.google.android.libraries.navigation.internal.aef.fe;

/* JADX INFO: loaded from: classes4.dex */
public final class ad extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ad f15567a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f15568b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15569c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private fe f15570d;

    static {
        ad adVar = new ad();
        f15567a = adVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ad.class, adVar);
    }

    private ad() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f15567a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new ad();
        }
        if (i8 == 4) {
            return new ac();
        }
        if (i8 == 5) {
            return f15567a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f15568b;
        if (bcVar == null) {
            synchronized (ad.class) {
                try {
                    bcVar = f15568b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f15567a);
                        f15568b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

package com.google.android.libraries.navigation.internal.adu;

import com.google.android.libraries.navigation.internal.abb.sj;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class ah extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ah f15576a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f15577b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15578c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private sj f15579d;

    static {
        ah ahVar = new ah();
        f15576a = ahVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ah.class, ahVar);
    }

    private ah() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f15576a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new ah();
        }
        if (i8 == 4) {
            return new ag();
        }
        if (i8 == 5) {
            return f15576a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f15577b;
        if (bcVar == null) {
            synchronized (ah.class) {
                try {
                    bcVar = f15577b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f15576a);
                        f15577b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

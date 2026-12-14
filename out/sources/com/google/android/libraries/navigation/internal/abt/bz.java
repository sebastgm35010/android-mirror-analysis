package com.google.android.libraries.navigation.internal.abt;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class bz extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bz f11045a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile dg f11046g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11047b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public double f11048c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public double f11049d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public double f11050e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public double f11051f;

    static {
        bz bzVar = new bz();
        f11045a = bzVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bz.class, bzVar);
    }

    private bz() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f11045a, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001က\u0000\u0002က\u0001\u0003က\u0002\u0004က\u0003", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e", "f"});
        }
        if (i8 == 3) {
            return new bz();
        }
        if (i8 == 4) {
            return new by();
        }
        if (i8 == 5) {
            return f11045a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f11046g;
        if (bcVar == null) {
            synchronized (bz.class) {
                try {
                    bcVar = f11046g;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11045a);
                        f11046g = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

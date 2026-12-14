package com.google.android.libraries.navigation.internal.acg;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class bj extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bj f12709a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f12710e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12711b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f12712c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f12713d;

    static {
        bj bjVar = new bj();
        f12709a = bjVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bj.class, bjVar);
    }

    private bj() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f12709a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဇ\u0000", new Object[]{"b", com.umeng.analytics.pro.bc.aL});
        }
        if (i8 == 3) {
            return new bj();
        }
        if (i8 == 4) {
            return new bi();
        }
        if (i8 == 5) {
            return f12709a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f12710e;
        if (bcVar == null) {
            synchronized (bj.class) {
                try {
                    bcVar = f12710e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12709a);
                        f12710e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

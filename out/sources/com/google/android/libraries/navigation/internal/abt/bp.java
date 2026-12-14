package com.google.android.libraries.navigation.internal.abt;

import com.google.android.libraries.navigation.internal.adh.cs;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class bp extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bp f10999a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile dg f11000f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11001b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f11003d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public cs f11004e = cs.f15184a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f11002c = -1;

    static {
        bp bpVar = new bp();
        f10999a = bpVar;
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
            return new dk(f10999a, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0001\u0000\u0000\u0001ဂ\u0000\u00022\u0003င\u0001", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "e", bo.f10998a, "d"});
        }
        if (i8 == 3) {
            return new bp();
        }
        if (i8 == 4) {
            return new bn();
        }
        if (i8 == 5) {
            return f10999a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f11000f;
        if (bcVar == null) {
            synchronized (bp.class) {
                try {
                    bcVar = f11000f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10999a);
                        f11000f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

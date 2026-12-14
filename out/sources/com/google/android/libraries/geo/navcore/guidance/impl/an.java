package com.google.android.libraries.geo.navcore.guidance.impl;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class an extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final an f5254a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile dg f5255d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5256b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5257c;

    static {
        an anVar = new an();
        f5254a = anVar;
        bi.E(an.class, anVar);
    }

    private an() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f5254a, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"b", bc.aL, al.f5248a});
        }
        if (i8 == 3) {
            return new an();
        }
        if (i8 == 4) {
            return new ak();
        }
        if (i8 == 5) {
            return f5254a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f5255d;
        if (bcVar == null) {
            synchronized (an.class) {
                try {
                    bcVar = f5255d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f5254a);
                        f5255d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

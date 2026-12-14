package com.google.android.libraries.navigation.internal.zp;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class ad extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ad f42529a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile dg f42530f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f42531b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f42532c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f42533d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f42534e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f42535g;

    static {
        ad adVar = new ad();
        f42529a = adVar;
        bi.E(ad.class, adVar);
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
            return new dk(f42529a, "\u0001\u0004\u0000\u0001\u0001\u0005\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002ဇ\u0001\u0004᠌\u0002\u0005᠌\u0003", new Object[]{"g", "b", z.f42637a, bc.aL, "d", ab.f42518a, "e", s.f42616a});
        }
        if (i8 == 3) {
            return new ad();
        }
        if (i8 == 4) {
            return new y();
        }
        if (i8 == 5) {
            return f42529a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f42530f;
        if (bcVar == null) {
            synchronized (ad.class) {
                try {
                    bcVar = f42530f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f42529a);
                        f42530f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

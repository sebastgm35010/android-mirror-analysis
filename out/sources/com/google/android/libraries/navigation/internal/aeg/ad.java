package com.google.android.libraries.navigation.internal.aeg;

import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class ad extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ad f17692a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f17693e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17694b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f17695c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f17696d;

    static {
        ad adVar = new ad();
        f17692a = adVar;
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
            return new dk(f17692a, "\u0001\u0002\u0000\u0001\u0001\u0003\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0003ဏ\u0001", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new ad();
        }
        if (i8 == 4) {
            return new ac();
        }
        if (i8 == 5) {
            return f17692a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f17693e;
        if (bcVar == null) {
            synchronized (ad.class) {
                try {
                    bcVar = f17693e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17692a);
                        f17693e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

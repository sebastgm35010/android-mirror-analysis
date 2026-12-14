package com.google.android.libraries.navigation.internal.acb;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class ad extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ad f11229a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f11230e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11231b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public z f11232c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ab f11233d;

    static {
        ad adVar = new ad();
        f11229a = adVar;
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
            return new dk(f11229a, "\u0000\u0000", null);
        }
        if (i8 == 3) {
            return new ad();
        }
        if (i8 == 4) {
            return new ac();
        }
        if (i8 == 5) {
            return f11229a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f11230e;
        if (bcVar == null) {
            synchronized (ad.class) {
                try {
                    bcVar = f11230e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11229a);
                        f11230e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

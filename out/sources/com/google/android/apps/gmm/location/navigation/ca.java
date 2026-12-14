package com.google.android.apps.gmm.location.navigation;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes3.dex */
public final class ca extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ca f2621a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile dg f2622d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f2623b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f2624c;

    static {
        ca caVar = new ca();
        f2621a = caVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ca.class, caVar);
    }

    private ca() {
        dj djVar = dj.f15216a;
        this.f2623b = djVar;
        this.f2624c = djVar;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f2621a, "\u0004\u0000", null);
        }
        if (i8 == 3) {
            return new ca();
        }
        if (i8 == 4) {
            return new bz();
        }
        if (i8 == 5) {
            return f2621a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f2622d;
        if (bcVar == null) {
            synchronized (ca.class) {
                try {
                    bcVar = f2622d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f2621a);
                        f2622d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

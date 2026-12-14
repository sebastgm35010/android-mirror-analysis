package com.google.android.libraries.navigation.internal.abt;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f11058a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile dg f11059d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11060b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public double f11061c;

    static {
        d dVar = new d();
        f11058a = dVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(d.class, dVar);
    }

    private d() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f11058a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001က\u0000", new Object[]{"b", com.umeng.analytics.pro.bc.aL});
        }
        if (i8 == 3) {
            return new d();
        }
        if (i8 == 4) {
            return new c();
        }
        if (i8 == 5) {
            return f11058a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f11059d;
        if (bcVar == null) {
            synchronized (d.class) {
                try {
                    bcVar = f11059d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11058a);
                        f11059d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

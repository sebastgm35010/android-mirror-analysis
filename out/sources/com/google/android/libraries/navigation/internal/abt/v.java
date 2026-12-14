package com.google.android.libraries.navigation.internal.abt;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class v extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final v f11104a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f11105e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11106b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11107c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public double f11108d;

    static {
        v vVar = new v();
        f11104a = vVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(v.class, vVar);
    }

    private v() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f11104a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဍ\u0000\u0002က\u0001", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new v();
        }
        if (i8 == 4) {
            return new u();
        }
        if (i8 == 5) {
            return f11104a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f11105e;
        if (bcVar == null) {
            synchronized (v.class) {
                try {
                    bcVar = f11105e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11104a);
                        f11105e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

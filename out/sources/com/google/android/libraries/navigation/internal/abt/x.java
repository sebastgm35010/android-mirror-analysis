package com.google.android.libraries.navigation.internal.abt;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class x extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x f11109a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f11110e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11111b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public double f11112c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public double f11113d;

    static {
        x xVar = new x();
        f11109a = xVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(x.class, xVar);
    }

    private x() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f11109a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001က\u0000\u0002က\u0001", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new x();
        }
        if (i8 == 4) {
            return new w();
        }
        if (i8 == 5) {
            return f11109a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f11110e;
        if (bcVar == null) {
            synchronized (x.class) {
                try {
                    bcVar = f11110e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f11109a);
                        f11110e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

package com.google.android.libraries.navigation.internal.abt;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class bm extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bm f10993a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f10994e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10995b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public double f10996c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public double f10997d;

    static {
        bm bmVar = new bm();
        f10993a = bmVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bm.class, bmVar);
    }

    private bm() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f10993a, "\u0001\u0000", null);
        }
        if (i8 == 3) {
            return new bm();
        }
        if (i8 == 4) {
            return new bl();
        }
        if (i8 == 5) {
            return f10993a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f10994e;
        if (bcVar == null) {
            synchronized (bm.class) {
                try {
                    bcVar = f10994e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10993a);
                        f10994e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

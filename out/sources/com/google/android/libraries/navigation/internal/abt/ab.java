package com.google.android.libraries.navigation.internal.abt;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class ab extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ab f10837a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f10838e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10839b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f10840c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public double f10841d;

    static {
        ab abVar = new ab();
        f10837a = abVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ab.class, abVar);
    }

    private ab() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f10837a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001စ\u0000\u0002က\u0001", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new ab();
        }
        if (i8 == 4) {
            return new aa();
        }
        if (i8 == 5) {
            return f10837a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f10838e;
        if (bcVar == null) {
            synchronized (ab.class) {
                try {
                    bcVar = f10838e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10837a);
                        f10838e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

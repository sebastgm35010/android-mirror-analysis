package com.google.android.libraries.navigation.internal.acn;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class z extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z f13326a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f13327e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13328b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public double f13329c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public double f13330d;

    static {
        z zVar = new z();
        f13326a = zVar;
        bi.E(z.class, zVar);
    }

    private z() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f13326a, "\u0001\u0002\u0000\u0001\u0003\u0004\u0002\u0000\u0000\u0000\u0003က\u0000\u0004က\u0001", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new z();
        }
        if (i8 == 4) {
            return new y();
        }
        if (i8 == 5) {
            return f13326a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f13327e;
        if (bcVar == null) {
            synchronized (z.class) {
                try {
                    bcVar = f13327e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13326a);
                        f13327e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

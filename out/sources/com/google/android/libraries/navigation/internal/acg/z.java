package com.google.android.libraries.navigation.internal.acg;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.google.android.libraries.navigation.internal.adh.es;

/* JADX INFO: loaded from: classes4.dex */
public final class z extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z f12893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.adh.bh f12894b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile dg f12895d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f12896c = dj.f15216a;

    static {
        z zVar = new z();
        f12893a = zVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(z.class, zVar);
        f12894b = com.google.android.libraries.navigation.internal.adh.bi.t(com.google.android.libraries.navigation.internal.adw.b.f15776a, zVar, zVar, null, 12145669, es.f15293k, z.class);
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
            return new dk(f12893a, "\u0004\u0001\u0000\u0000\u0002\u0002\u0001\u0000\u0001\u0000\u0002\u001b", new Object[]{com.umeng.analytics.pro.bc.aL, r.class});
        }
        if (i8 == 3) {
            return new z();
        }
        if (i8 == 4) {
            return new y();
        }
        if (i8 == 5) {
            return f12893a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f12895d;
        if (bcVar == null) {
            synchronized (z.class) {
                try {
                    bcVar = f12895d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12893a);
                        f12895d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

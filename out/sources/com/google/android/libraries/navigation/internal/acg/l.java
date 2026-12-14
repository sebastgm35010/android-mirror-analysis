package com.google.android.libraries.navigation.internal.acg;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class l extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f12846a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile dg f12847d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bq f12848b = com.google.android.libraries.navigation.internal.adh.bj.f15127a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f12849c = dj.f15216a;

    static {
        l lVar = new l();
        f12846a = lVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(l.class, lVar);
    }

    private l() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f12846a, "\u0001\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0002\u0000\u0001+\u0002\u001b", new Object[]{"b", com.umeng.analytics.pro.bc.aL, j.class});
        }
        if (i8 == 3) {
            return new l();
        }
        if (i8 == 4) {
            return new k();
        }
        if (i8 == 5) {
            return f12846a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f12847d;
        if (bcVar == null) {
            synchronized (l.class) {
                try {
                    bcVar = f12847d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12846a);
                        f12847d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

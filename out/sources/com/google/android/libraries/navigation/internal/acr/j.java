package com.google.android.libraries.navigation.internal.acr;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class j extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f14615a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f14616e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14617b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public double f14618c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public double f14619d;

    static {
        j jVar = new j();
        f14615a = jVar;
        bi.E(j.class, jVar);
    }

    private j() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f14615a, "\u0001\u0002\u0000\u0001\u0003\u0004\u0002\u0000\u0000\u0000\u0003က\u0000\u0004က\u0001", new Object[]{"b", bc.aL, "d"});
        }
        if (i8 == 3) {
            return new j();
        }
        if (i8 == 4) {
            return new i();
        }
        if (i8 == 5) {
            return f14615a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f14616e;
        if (bcVar == null) {
            synchronized (j.class) {
                try {
                    bcVar = f14616e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f14615a);
                        f14616e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

package com.google.android.libraries.navigation.internal.abf;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class l extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f10436a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile dg f10437d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public bz f10438b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public bz f10439c;

    static {
        l lVar = new l();
        f10436a = lVar;
        bi.E(l.class, lVar);
    }

    private l() {
        dj djVar = dj.f15216a;
        this.f10438b = djVar;
        this.f10439c = djVar;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f10436a, "\u0004\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0002\u0000\u0001\u001b\u0002\u001b", new Object[]{"b", com.google.android.libraries.navigation.internal.abg.j.class, bc.aL, h.class});
        }
        if (i8 == 3) {
            return new l();
        }
        if (i8 == 4) {
            return new k();
        }
        if (i8 == 5) {
            return f10436a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f10437d;
        if (bcVar == null) {
            synchronized (l.class) {
                try {
                    bcVar = f10437d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10436a);
                        f10437d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

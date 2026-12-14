package com.google.android.libraries.navigation.internal.abm;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f10793a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile dg f10794d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10795b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f10796c;

    static {
        d dVar = new d();
        f10793a = dVar;
        bi.E(d.class, dVar);
    }

    private d() {
        dj djVar = dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f10793a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"b", bc.aL});
        }
        if (i8 == 3) {
            return new d();
        }
        if (i8 == 4) {
            return new c();
        }
        if (i8 == 5) {
            return f10793a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f10794d;
        if (bcVar == null) {
            synchronized (d.class) {
                try {
                    bcVar = f10794d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10793a);
                        f10794d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

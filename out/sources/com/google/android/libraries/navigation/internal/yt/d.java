package com.google.android.libraries.navigation.internal.yt;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f40903a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile dg f40904d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f40905b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f40906c;

    static {
        d dVar = new d();
        f40903a = dVar;
        bi.E(d.class, dVar);
    }

    private d() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f40903a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"b", bc.aL, q.f40937a});
        }
        if (i8 == 3) {
            return new d();
        }
        if (i8 == 4) {
            return new c();
        }
        if (i8 == 5) {
            return f40903a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f40904d;
        if (bcVar == null) {
            synchronized (d.class) {
                try {
                    bcVar = f40904d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f40903a);
                        f40904d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

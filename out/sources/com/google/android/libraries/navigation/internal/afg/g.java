package com.google.android.libraries.navigation.internal.afg;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.google.android.libraries.navigation.internal.yw.u;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class g extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f20170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f20171b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f20172c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private u f20173d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f20174e = 2;

    static {
        g gVar = new g();
        f20170a = gVar;
        bi.E(g.class, gVar);
    }

    private g() {
        dj djVar = dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f20174e);
        }
        if (i8 == 2) {
            return new dk(f20170a, "\u0001\u0001\u0000\u0001\u0005\u0005\u0001\u0000\u0000\u0001\u0005ᐉ\u0003", new Object[]{bc.aL, "d"});
        }
        if (i8 == 3) {
            return new g();
        }
        if (i8 == 4) {
            return new f();
        }
        if (i8 == 5) {
            return f20170a;
        }
        if (i8 != 6) {
            this.f20174e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f20171b;
        if (bcVar == null) {
            synchronized (g.class) {
                try {
                    bcVar = f20171b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f20170a);
                        f20171b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

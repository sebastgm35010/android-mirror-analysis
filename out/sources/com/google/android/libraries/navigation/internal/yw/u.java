package com.google.android.libraries.navigation.internal.yw;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class u extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u f42130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f42131b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f42132c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private f f42133d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f42135f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private y f42136g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private byte f42137h = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f42134e = "";

    static {
        u uVar = new u();
        f42130a = uVar;
        bi.E(u.class, uVar);
    }

    private u() {
        dj djVar = dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f42137h);
        }
        if (i8 == 2) {
            return new dk(f42130a, "\u0001\u0004\u0000\u0001\u0001\b\u0004\u0000\u0000\u0004\u0001ᔉ\u0000\u0002ᔈ\u0001\u0003ᔄ\u0002\bᐉ\n", new Object[]{bc.aL, "d", "e", "f", "g"});
        }
        if (i8 == 3) {
            return new u();
        }
        if (i8 == 4) {
            return new t();
        }
        if (i8 == 5) {
            return f42130a;
        }
        if (i8 != 6) {
            this.f42137h = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f42131b;
        if (bcVar == null) {
            synchronized (u.class) {
                try {
                    bcVar = f42131b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f42130a);
                        f42131b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

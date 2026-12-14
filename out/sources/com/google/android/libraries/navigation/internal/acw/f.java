package com.google.android.libraries.navigation.internal.acw;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.google.android.libraries.navigation.internal.zq.ar;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f14886a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f14887e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14888b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ar f14889c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public bz f14890d = dj.f15216a;

    static {
        f fVar = new f();
        f14886a = fVar;
        bi.E(f.class, fVar);
    }

    private f() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f14886a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000", new Object[]{"b", "d", d.class, bc.aL});
        }
        if (i8 == 3) {
            return new f();
        }
        if (i8 == 4) {
            return new e();
        }
        if (i8 == 5) {
            return f14886a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f14887e;
        if (bcVar == null) {
            synchronized (f.class) {
                try {
                    bcVar = f14887e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f14886a);
                        f14887e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

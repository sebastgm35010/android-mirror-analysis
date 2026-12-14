package com.google.android.libraries.navigation.internal.ach;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f12907a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f12908e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12909b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public bz f12910c = dj.f15216a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f12911d;

    static {
        h hVar = new h();
        f12907a = hVar;
        bi.E(h.class, hVar);
    }

    private h() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f12907a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002င\u0000", new Object[]{"b", bc.aL, l.class, "d"});
        }
        if (i8 == 3) {
            return new h();
        }
        if (i8 == 4) {
            return new g();
        }
        if (i8 == 5) {
            return f12907a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f12908e;
        if (bcVar == null) {
            synchronized (h.class) {
                try {
                    bcVar = f12908e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12907a);
                        f12908e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

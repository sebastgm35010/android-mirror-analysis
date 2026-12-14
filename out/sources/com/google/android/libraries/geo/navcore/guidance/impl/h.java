package com.google.android.libraries.geo.navcore.guidance.impl;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f5293a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile dg f5294d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5295b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f5296c;

    static {
        h hVar = new h();
        f5293a = hVar;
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
            return new dk(f5293a, "\u0004\t\u0001\u0000\u0001\t\t\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006<\u0000\u0007<\u0000\b<\u0000\t<\u0000", new Object[]{bc.aL, "b", q.class, u.class, an.class, ar.class, at.class, av.class, ax.class, o.class, j.class});
        }
        if (i8 == 3) {
            return new h();
        }
        if (i8 == 4) {
            return new f();
        }
        if (i8 == 5) {
            return f5293a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f5294d;
        if (bcVar == null) {
            synchronized (h.class) {
                try {
                    bcVar = f5294d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f5293a);
                        f5294d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

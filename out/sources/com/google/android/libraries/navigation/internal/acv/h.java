package com.google.android.libraries.navigation.internal.acv;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f14831a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f14832e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14833b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14834c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f14835d;

    static {
        h hVar = new h();
        f14831a = hVar;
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
            return new dk(f14831a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"b", bc.aL, d.f14790a, "d", f.f14804a});
        }
        if (i8 == 3) {
            return new h();
        }
        if (i8 == 4) {
            return new c();
        }
        if (i8 == 5) {
            return f14831a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f14832e;
        if (bcVar == null) {
            synchronized (h.class) {
                try {
                    bcVar = f14832e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f14831a);
                        f14832e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

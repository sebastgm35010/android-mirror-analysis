package com.google.android.libraries.navigation.internal.acj;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f12992a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f12993e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12994b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12995c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f12996d;

    static {
        h hVar = new h();
        f12992a = hVar;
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
            return new dk(f12992a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001", new Object[]{"b", bc.aL, "d"});
        }
        if (i8 == 3) {
            return new h();
        }
        if (i8 == 4) {
            return new g();
        }
        if (i8 == 5) {
            return f12992a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f12993e;
        if (bcVar == null) {
            synchronized (h.class) {
                try {
                    bcVar = f12993e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12992a);
                        f12993e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

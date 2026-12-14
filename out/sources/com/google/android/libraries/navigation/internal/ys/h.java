package com.google.android.libraries.navigation.internal.ys;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f40830a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile dg f40831d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f40832b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public z f40833c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f40834e = 2;

    static {
        h hVar = new h();
        f40830a = hVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(h.class, hVar);
    }

    private h() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f40834e);
        }
        if (i8 == 2) {
            return new dk(f40830a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001ᐉ\u0000", new Object[]{"b", com.umeng.analytics.pro.bc.aL});
        }
        if (i8 == 3) {
            return new h();
        }
        if (i8 == 4) {
            return new g();
        }
        if (i8 == 5) {
            return f40830a;
        }
        if (i8 != 6) {
            this.f40834e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f40831d;
        if (bcVar == null) {
            synchronized (h.class) {
                try {
                    bcVar = f40831d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f40830a);
                        f40831d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

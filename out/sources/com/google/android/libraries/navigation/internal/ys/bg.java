package com.google.android.libraries.navigation.internal.ys;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class bg extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bg f40736a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile dg f40737d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f40738b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f40739c;

    static {
        bg bgVar = new bg();
        f40736a = bgVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bg.class, bgVar);
    }

    private bg() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f40736a, "\u0001\u0001\u0000\u0001\u0004\u0004\u0001\u0000\u0000\u0000\u0004᠌\u0003", new Object[]{"b", com.umeng.analytics.pro.bc.aL, be.f40730a});
        }
        if (i8 == 3) {
            return new bg();
        }
        if (i8 == 4) {
            return new bd();
        }
        if (i8 == 5) {
            return f40736a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f40737d;
        if (bcVar == null) {
            synchronized (bg.class) {
                try {
                    bcVar = f40737d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f40736a);
                        f40737d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

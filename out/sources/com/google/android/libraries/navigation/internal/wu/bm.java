package com.google.android.libraries.navigation.internal.wu;

import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class bm extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bm f39043a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile dg f39044h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f39045b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f39049f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f39046c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.x f39047d = com.google.android.libraries.navigation.internal.adh.x.f15339b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f39048e = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public bz f39050g = dj.f15216a;

    static {
        bm bmVar = new bm();
        f39043a = bmVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bm.class, bmVar);
    }

    private bm() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f39043a, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001ဈ\u0000\u0002ည\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005\u001b", new Object[]{"b", com.umeng.analytics.pro.bc.aL, "d", "e", "f", "g", bp.class});
        }
        if (i8 == 3) {
            return new bm();
        }
        if (i8 == 4) {
            return new bl();
        }
        if (i8 == 5) {
            return f39043a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f39044h;
        if (bcVar == null) {
            synchronized (bm.class) {
                try {
                    bcVar = f39044h;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f39043a);
                        f39044h = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

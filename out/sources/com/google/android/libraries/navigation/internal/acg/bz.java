package com.google.android.libraries.navigation.internal.acg;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class bz extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final bz f12793a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile dg f12794d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f12797e = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bq f12795b = com.google.android.libraries.navigation.internal.adh.bj.f15127a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f12796c = dj.f15216a;

    static {
        bz bzVar = new bz();
        f12793a = bzVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(bz.class, bzVar);
    }

    private bz() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f12797e);
        }
        if (i8 == 2) {
            return new dk(f12793a, "\u0001\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0002\u0001\u0001'\u0002Л", new Object[]{"b", com.umeng.analytics.pro.bc.aL, com.google.android.libraries.navigation.internal.adc.d.class});
        }
        if (i8 == 3) {
            return new bz();
        }
        if (i8 == 4) {
            return new by();
        }
        if (i8 == 5) {
            return f12793a;
        }
        if (i8 != 6) {
            this.f12797e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f12794d;
        if (bcVar == null) {
            synchronized (bz.class) {
                try {
                    bcVar = f12794d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12793a);
                        f12794d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

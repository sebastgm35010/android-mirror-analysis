package com.google.android.libraries.navigation.internal.acn;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class ap extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ap f13192a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f13193b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f13194c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.acr.o f13195d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f13196e = 2;

    static {
        ap apVar = new ap();
        f13192a = apVar;
        bi.E(ap.class, apVar);
    }

    private ap() {
        dj djVar = dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f13196e);
        }
        if (i8 == 2) {
            return new dk(f13192a, "\u0001\u0001\u0000\u0001\u0004\u0004\u0001\u0000\u0000\u0001\u0004ᐉ\u0001", new Object[]{com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new ap();
        }
        if (i8 == 4) {
            return new ao();
        }
        if (i8 == 5) {
            return f13192a;
        }
        if (i8 != 6) {
            this.f13196e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f13193b;
        if (bcVar == null) {
            synchronized (ap.class) {
                try {
                    bcVar = f13193b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13192a);
                        f13193b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

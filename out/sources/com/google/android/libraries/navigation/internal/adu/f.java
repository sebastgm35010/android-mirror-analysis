package com.google.android.libraries.navigation.internal.adu;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f15707a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f15708b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15709c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private h f15710d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f15711e = 2;

    static {
        f fVar = new f();
        f15707a = fVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(f.class, fVar);
    }

    private f() {
        dj djVar = dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f15711e);
        }
        if (i8 == 2) {
            return new dk(f15707a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new f();
        }
        if (i8 == 4) {
            return new e();
        }
        if (i8 == 5) {
            return f15707a;
        }
        if (i8 != 6) {
            this.f15711e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f15708b;
        if (bcVar == null) {
            synchronized (f.class) {
                try {
                    bcVar = f15708b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f15707a);
                        f15708b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

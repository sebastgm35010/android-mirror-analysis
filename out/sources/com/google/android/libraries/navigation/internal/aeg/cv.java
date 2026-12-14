package com.google.android.libraries.navigation.internal.aeg;

import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class cv extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final cv f17955a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile dg f17956d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17957b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public cr f17958c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private db f17959e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte f17960f = 2;

    static {
        cv cvVar = new cv();
        f17955a = cvVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(cv.class, cvVar);
    }

    private cv() {
        com.google.android.libraries.navigation.internal.adh.x xVar = com.google.android.libraries.navigation.internal.adh.x.f15339b;
        dj djVar = dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f17960f);
        }
        if (i8 == 2) {
            return new dk(f17955a, "\u0001\u0002\u0000\u0001\u0001\u0004\u0002\u0000\u0000\u0001\u0001ᐉ\u0000\u0004ဉ\u0002", new Object[]{"b", "e", com.umeng.analytics.pro.bc.aL});
        }
        if (i8 == 3) {
            return new cv();
        }
        if (i8 == 4) {
            return new cu();
        }
        if (i8 == 5) {
            return f17955a;
        }
        if (i8 != 6) {
            this.f17960f = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f17956d;
        if (bcVar == null) {
            synchronized (cv.class) {
                try {
                    bcVar = f17956d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17955a);
                        f17956d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

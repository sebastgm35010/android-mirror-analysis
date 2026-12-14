package com.google.android.libraries.navigation.internal.aeg;

import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class ct extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ct f17950a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f17951b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f17952c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private cx f17953d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f17954e = 2;

    static {
        ct ctVar = new ct();
        f17950a = ctVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ct.class, ctVar);
    }

    private ct() {
        dj djVar = dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f17954e);
        }
        if (i8 == 2) {
            return new dk(f17950a, "\u0001\u0001\u0000\u0001\u0003\u0003\u0001\u0000\u0000\u0001\u0003ᐉ\u0002", new Object[]{com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new ct();
        }
        if (i8 == 4) {
            return new cs();
        }
        if (i8 == 5) {
            return f17950a;
        }
        if (i8 != 6) {
            this.f17954e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f17951b;
        if (bcVar == null) {
            synchronized (ct.class) {
                try {
                    bcVar = f17951b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17950a);
                        f17951b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

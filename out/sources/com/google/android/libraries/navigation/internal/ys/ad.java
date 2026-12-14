package com.google.android.libraries.navigation.internal.ys;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class ad extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ad f40655a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f40656b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f40657c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.adp.b f40658d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f40659e = 2;

    static {
        ad adVar = new ad();
        f40655a = adVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(ad.class, adVar);
    }

    private ad() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f40659e);
        }
        if (i8 == 2) {
            return new dk(f40655a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001ᐉ\u0000", new Object[]{com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new ad();
        }
        if (i8 == 4) {
            return new ac();
        }
        if (i8 == 5) {
            return f40655a;
        }
        if (i8 != 6) {
            this.f40659e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f40656b;
        if (bcVar == null) {
            synchronized (ad.class) {
                try {
                    bcVar = f40656b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f40655a);
                        f40656b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

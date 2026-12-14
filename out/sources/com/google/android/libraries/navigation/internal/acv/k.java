package com.google.android.libraries.navigation.internal.acv;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class k extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f14836a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile dg f14837d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14838b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.acr.h f14839c;

    static {
        k kVar = new k();
        f14836a = kVar;
        bi.E(k.class, kVar);
    }

    private k() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f14836a, "\u0001\u0001\u0000\u0001\u0002\u0002\u0001\u0000\u0000\u0000\u0002ဉ\u0001", new Object[]{"b", bc.aL});
        }
        if (i8 == 3) {
            return new k();
        }
        if (i8 == 4) {
            return new j();
        }
        if (i8 == 5) {
            return f14836a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f14837d;
        if (bcVar == null) {
            synchronized (k.class) {
                try {
                    bcVar = f14837d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f14836a);
                        f14837d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

package com.google.android.libraries.navigation.internal.aeg;

import com.google.android.libraries.navigation.internal.abb.pp;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class cp extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final cp f17939a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f17940b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f17941c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private pp f17942d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte f17943e = 2;

    static {
        cp cpVar = new cp();
        f17939a = cpVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(cp.class, cpVar);
    }

    private cp() {
        dj djVar = dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return Byte.valueOf(this.f17943e);
        }
        if (i8 == 2) {
            return new dk(f17939a, "\u0004\u0001\u0000\u0001\u0003\u0003\u0001\u0000\u0000\u0001\u0003ᐉ\u0001", new Object[]{com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new cp();
        }
        if (i8 == 4) {
            return new co();
        }
        if (i8 == 5) {
            return f17939a;
        }
        if (i8 != 6) {
            this.f17943e = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        dg bcVar = f17940b;
        if (bcVar == null) {
            synchronized (cp.class) {
                try {
                    bcVar = f17940b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f17939a);
                        f17940b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

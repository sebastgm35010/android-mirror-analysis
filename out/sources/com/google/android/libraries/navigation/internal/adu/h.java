package com.google.android.libraries.navigation.internal.adu;

import com.google.android.libraries.navigation.internal.aco.gf;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.google.android.libraries.navigation.internal.aef.hv;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f15712a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f15713b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f15714c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private gf f15715d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private hv f15716e;

    static {
        h hVar = new h();
        f15712a = hVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(h.class, hVar);
    }

    private h() {
        dj djVar = dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f15712a, "\u0001\u0002\u0000\u0001\u0006\b\u0002\u0000\u0000\u0000\u0006ဉ\u0002\bဉ\u0001", new Object[]{com.umeng.analytics.pro.bc.aL, "e", "d"});
        }
        if (i8 == 3) {
            return new h();
        }
        if (i8 == 4) {
            return new g();
        }
        if (i8 == 5) {
            return f15712a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f15713b;
        if (bcVar == null) {
            synchronized (h.class) {
                try {
                    bcVar = f15713b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f15712a);
                        f15713b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

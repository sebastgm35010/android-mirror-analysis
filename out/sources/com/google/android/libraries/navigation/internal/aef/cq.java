package com.google.android.libraries.navigation.internal.aef;

import com.google.android.libraries.navigation.internal.abb.nx;

/* JADX INFO: loaded from: classes4.dex */
public final class cq extends com.google.android.libraries.navigation.internal.adh.bi implements com.google.android.libraries.navigation.internal.adh.cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final cq f16601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.android.libraries.navigation.internal.adh.dg f16602b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f16603c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private nx f16604d;

    static {
        cq cqVar = new cq();
        f16601a = cqVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(cq.class, cqVar);
    }

    private cq() {
        com.google.android.libraries.navigation.internal.adh.dj djVar = com.google.android.libraries.navigation.internal.adh.dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new com.google.android.libraries.navigation.internal.adh.dk(f16601a, "\u0001\u0001\u0000\u0001\u0005\u0005\u0001\u0000\u0000\u0000\u0005ဉ\u0003", new Object[]{com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new cq();
        }
        if (i8 == 4) {
            return new cp();
        }
        if (i8 == 5) {
            return f16601a;
        }
        if (i8 != 6) {
            return null;
        }
        com.google.android.libraries.navigation.internal.adh.dg bcVar = f16602b;
        if (bcVar == null) {
            synchronized (cq.class) {
                try {
                    bcVar = f16602b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f16601a);
                        f16602b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

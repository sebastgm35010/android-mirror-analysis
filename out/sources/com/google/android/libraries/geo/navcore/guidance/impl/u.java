package com.google.android.libraries.geo.navcore.guidance.impl;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class u extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u f5316a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile dg f5317d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5318b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5319c;

    static {
        u uVar = new u();
        f5316a = uVar;
        bi.E(u.class, uVar);
    }

    private u() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f5316a, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"b", bc.aL, s.f5311a});
        }
        if (i8 == 3) {
            return new u();
        }
        if (i8 == 4) {
            return new r();
        }
        if (i8 == 5) {
            return f5316a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f5317d;
        if (bcVar == null) {
            synchronized (u.class) {
                try {
                    bcVar = f5317d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f5316a);
                        f5317d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

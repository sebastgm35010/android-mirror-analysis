package com.google.android.libraries.navigation.internal.abe;

import com.google.android.libraries.navigation.internal.abb.nx;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.google.android.libraries.navigation.internal.adh.x;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f10409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f10410b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f10411c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private nx f10412d;

    static {
        b bVar = new b();
        f10409a = bVar;
        bi.E(b.class, bVar);
    }

    private b() {
        x xVar = x.f15339b;
        dj djVar = dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f10409a, "\u0001\u0001\u0000\u0001\u0003\u0003\u0001\u0000\u0000\u0000\u0003ဉ\u0001", new Object[]{bc.aL, "d"});
        }
        if (i8 == 3) {
            return new b();
        }
        if (i8 == 4) {
            return new a();
        }
        if (i8 == 5) {
            return f10409a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f10410b;
        if (bcVar == null) {
            synchronized (b.class) {
                try {
                    bcVar = f10410b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10409a);
                        f10410b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

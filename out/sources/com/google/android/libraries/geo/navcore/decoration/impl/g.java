package com.google.android.libraries.geo.navcore.decoration.impl;

import com.google.android.libraries.navigation.internal.abf.j;
import com.google.android.libraries.navigation.internal.abf.l;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class g extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f5218a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile dg f5219d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5220b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f5221c;

    static {
        g gVar = new g();
        f5218a = gVar;
        bi.E(g.class, gVar);
    }

    private g() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f5218a, "\u0004\u0002\u0001\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000", new Object[]{bc.aL, "b", l.class, j.class});
        }
        if (i8 == 3) {
            return new g();
        }
        if (i8 == 4) {
            return new e();
        }
        if (i8 == 5) {
            return f5218a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f5219d;
        if (bcVar == null) {
            synchronized (g.class) {
                try {
                    bcVar = f5219d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f5218a);
                        f5219d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

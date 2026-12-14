package com.google.android.libraries.geo.navcore.decoration.impl;

import com.google.android.libraries.navigation.internal.abf.r;
import com.google.android.libraries.navigation.internal.abf.t;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f5210a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile dg f5211d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5212b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f5213c;

    static {
        d dVar = new d();
        f5210a = dVar;
        bi.E(d.class, dVar);
    }

    private d() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f5210a, "\u0004\u0002\u0001\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000", new Object[]{bc.aL, "b", t.class, r.class});
        }
        if (i8 == 3) {
            return new d();
        }
        if (i8 == 4) {
            return new c();
        }
        if (i8 == 5) {
            return f5210a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f5211d;
        if (bcVar == null) {
            synchronized (d.class) {
                try {
                    bcVar = f5211d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f5210a);
                        f5211d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

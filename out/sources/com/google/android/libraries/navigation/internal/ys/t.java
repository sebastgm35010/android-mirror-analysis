package com.google.android.libraries.navigation.internal.ys;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.google.android.libraries.navigation.internal.adh.es;

/* JADX INFO: loaded from: classes4.dex */
public final class t extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t f40878a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.adh.bh f40879b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f40880e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f40881c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public v f40882d;

    static {
        t tVar = new t();
        f40878a = tVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(t.class, tVar);
        f40879b = com.google.android.libraries.navigation.internal.adh.bi.t(cb.f40803a, tVar, tVar, null, 312, es.f15293k, t.class);
    }

    private t() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f40878a, "\u0004\u0001\u0000\u0001\u000e\u000e\u0001\u0000\u0000\u0000\u000eဉ\r", new Object[]{com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new t();
        }
        if (i8 == 4) {
            return new s();
        }
        if (i8 == 5) {
            return f40878a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f40880e;
        if (bcVar == null) {
            synchronized (t.class) {
                try {
                    bcVar = f40880e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f40878a);
                        f40880e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

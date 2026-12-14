package com.google.android.libraries.navigation.internal.abi;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f10601a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f10602e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10603b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public double f10604c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public double f10605d;

    static {
        d dVar = new d();
        f10601a = dVar;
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
            return new dk(f10601a, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001က\u0000\u0002က\u0001", new Object[]{"b", bc.aL, "d"});
        }
        if (i8 == 3) {
            return new d();
        }
        if (i8 == 4) {
            return new c();
        }
        if (i8 == 5) {
            return f10601a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f10602e;
        if (bcVar == null) {
            synchronized (d.class) {
                try {
                    bcVar = f10602e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10601a);
                        f10602e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

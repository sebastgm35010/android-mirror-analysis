package com.google.android.libraries.navigation.internal.aba;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f8428a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile dg f8429f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8430b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public double f8431c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public double f8432d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public double f8433e;

    static {
        d dVar = new d();
        f8428a = dVar;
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
            return new dk(f8428a, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001က\u0002\u0002က\u0000\u0003က\u0001", new Object[]{"b", "e", bc.aL, "d"});
        }
        if (i8 == 3) {
            return new d();
        }
        if (i8 == 4) {
            return new c();
        }
        if (i8 == 5) {
            return f8428a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f8429f;
        if (bcVar == null) {
            synchronized (d.class) {
                try {
                    bcVar = f8429f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f8428a);
                        f8429f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

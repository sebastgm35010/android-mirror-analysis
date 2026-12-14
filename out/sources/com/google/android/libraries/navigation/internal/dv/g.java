package com.google.android.libraries.navigation.internal.dv;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.google.android.libraries.navigation.internal.adh.x;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class g extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f23178a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile dg f23179d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public k f23180b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public x f23181c = x.f15339b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f23182e;

    static {
        g gVar = new g();
        f23178a = gVar;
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
            return new dk(f23178a, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ည\u0001", new Object[]{"e", "b", bc.aL});
        }
        if (i8 == 3) {
            return new g();
        }
        if (i8 == 4) {
            return new f();
        }
        if (i8 == 5) {
            return f23178a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f23179d;
        if (bcVar == null) {
            synchronized (g.class) {
                try {
                    bcVar = f23179d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f23178a);
                        f23179d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

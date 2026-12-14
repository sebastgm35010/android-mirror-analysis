package com.google.android.libraries.navigation.internal.dv;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f23160a;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static volatile dg f23161j;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f23162b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public bz f23163c = dj.f15216a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f23164d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f23165e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f23166f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f23167g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f23168h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f23169i;

    static {
        c cVar = new c();
        f23160a = cVar;
        bi.E(c.class, cVar);
    }

    private c() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f23160a, "\u0004\u0007\u0000\u0001\u0001\n\u0007\u0000\u0001\u0000\u0001\u001b\u0002င\u0000\u0004င\u0002\u0005င\u0003\bဂ\u0006\tဂ\u0007\nဂ\b", new Object[]{"b", bc.aL, e.class, "d", "e", "f", "g", bc.aM, bc.aI});
        }
        if (i8 == 3) {
            return new c();
        }
        if (i8 == 4) {
            return new b();
        }
        if (i8 == 5) {
            return f23160a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f23161j;
        if (bcVar == null) {
            synchronized (c.class) {
                try {
                    bcVar = f23161j;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f23160a);
                        f23161j = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

package com.google.android.libraries.navigation.internal.acg;

import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends com.google.android.libraries.navigation.internal.adh.bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f12803a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile dg f12804g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12805b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f12807d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public l f12809f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f12810h;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.adh.bz f12806c = dj.f15216a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f12808e = "";

    static {
        d dVar = new d();
        f12803a = dVar;
        com.google.android.libraries.navigation.internal.adh.bi.E(d.class, dVar);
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
            return new dk(f12803a, "\u0001\u0005\u0000\u0001\u0001\u0007\u0005\u0000\u0001\u0000\u0001င\u0000\u0002\u001b\u0005᠌\u0002\u0006ဈ\u0003\u0007ဉ\u0004", new Object[]{com.umeng.analytics.pro.bc.aM, "b", com.umeng.analytics.pro.bc.aL, bp.class, "d", b.f12680a, "e", "f"});
        }
        if (i8 == 3) {
            return new d();
        }
        if (i8 == 4) {
            return new a();
        }
        if (i8 == 5) {
            return f12803a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f12804g;
        if (bcVar == null) {
            synchronized (d.class) {
                try {
                    bcVar = f12804g;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12803a);
                        f12804g = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

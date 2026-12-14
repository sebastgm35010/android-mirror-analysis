package com.google.android.libraries.navigation.internal.acw;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.google.android.libraries.navigation.internal.zq.an;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f14880a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile dg f14881f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14882b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14883c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f14884d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public an f14885e;

    static {
        d dVar = new d();
        f14880a = dVar;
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
            return new dk(f14880a, "\u0001\u0002\u0001\u0001\u0001\t\u0002\u0000\u0000\u0000\u0001<\u0000\tဉ\u0001", new Object[]{"d", bc.aL, "b", c.class, "e"});
        }
        if (i8 == 3) {
            return new d();
        }
        if (i8 == 4) {
            return new a();
        }
        if (i8 == 5) {
            return f14880a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f14881f;
        if (bcVar == null) {
            synchronized (d.class) {
                try {
                    bcVar = f14881f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f14880a);
                        f14881f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

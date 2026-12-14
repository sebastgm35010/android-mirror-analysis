package com.google.android.libraries.navigation.internal.zx;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cs;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class g extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f42781a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f42782b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private cs f42783c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private cs f42784d;

    static {
        g gVar = new g();
        f42781a = gVar;
        bi.E(g.class, gVar);
    }

    private g() {
        cs csVar = cs.f15184a;
        this.f42783c = csVar;
        this.f42784d = csVar;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f42781a, "\u0001\u0002\u0000\u0000\u0015\u0016\u0002\u0002\u0000\u0000\u00152\u00162", new Object[]{bc.aL, e.f42779a, "d", f.f42780a});
        }
        if (i8 == 3) {
            return new g();
        }
        if (i8 == 4) {
            return new d();
        }
        if (i8 == 5) {
            return f42781a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f42782b;
        if (bcVar == null) {
            synchronized (g.class) {
                try {
                    bcVar = f42782b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f42781a);
                        f42782b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

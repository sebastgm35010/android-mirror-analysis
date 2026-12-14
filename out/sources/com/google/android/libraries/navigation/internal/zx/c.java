package com.google.android.libraries.navigation.internal.zx;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cs;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f42776a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f42777b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private cs f42778c = cs.f15184a;

    static {
        c cVar = new c();
        f42776a = cVar;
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
            return new dk(f42776a, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{bc.aL, b.f42775a});
        }
        if (i8 == 3) {
            return new c();
        }
        if (i8 == 4) {
            return new a();
        }
        if (i8 == 5) {
            return f42776a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f42777b;
        if (bcVar == null) {
            synchronized (c.class) {
                try {
                    bcVar = f42777b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f42776a);
                        f42777b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

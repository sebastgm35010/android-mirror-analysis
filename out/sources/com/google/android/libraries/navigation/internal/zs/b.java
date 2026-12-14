package com.google.android.libraries.navigation.internal.zs;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f42698a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f42699e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f42700b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public double f42701c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public double f42702d;

    static {
        b bVar = new b();
        f42698a = bVar;
        bi.E(b.class, bVar);
    }

    private b() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f42698a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001က\u0000\u0002က\u0001", new Object[]{"b", bc.aL, "d"});
        }
        if (i8 == 3) {
            return new b();
        }
        if (i8 == 4) {
            return new a();
        }
        if (i8 == 5) {
            return f42698a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f42699e;
        if (bcVar == null) {
            synchronized (b.class) {
                try {
                    bcVar = f42699e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f42698a);
                        f42699e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

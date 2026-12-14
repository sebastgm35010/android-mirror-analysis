package com.google.android.libraries.navigation.internal.aed;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f16060a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile dg f16061d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f16062b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public double f16063c;

    static {
        b bVar = new b();
        f16060a = bVar;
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
            return new dk(f16060a, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0000\u0002\u0000", new Object[]{"b", bc.aL});
        }
        if (i8 == 3) {
            return new b();
        }
        if (i8 == 4) {
            return new a();
        }
        if (i8 == 5) {
            return f16060a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f16061d;
        if (bcVar == null) {
            synchronized (b.class) {
                try {
                    bcVar = f16061d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f16060a);
                        f16061d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

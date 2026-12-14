package com.google.android.libraries.navigation.internal.ado;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f15444a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f15445e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f15446b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f15447c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f15448d;

    static {
        b bVar = new b();
        f15444a = bVar;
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
            return new dk(f15444a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001စ\u0000\u0002စ\u0001", new Object[]{"b", bc.aL, "d"});
        }
        if (i8 == 3) {
            return new b();
        }
        if (i8 == 4) {
            return new a();
        }
        if (i8 == 5) {
            return f15444a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f15445e;
        if (bcVar == null) {
            synchronized (b.class) {
                try {
                    bcVar = f15445e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f15444a);
                        f15445e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

package com.google.android.libraries.navigation.internal.adt;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f15557a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f15558e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f15559b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f15560c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f15561d;

    static {
        b bVar = new b();
        f15557a = bVar;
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
            return new dk(f15557a, "\u0004\u0002\u0000\u0001\u0005\u0006\u0002\u0000\u0000\u0000\u0005စ\u0004\u0006စ\u0005", new Object[]{"b", bc.aL, "d"});
        }
        if (i8 == 3) {
            return new b();
        }
        if (i8 == 4) {
            return new a();
        }
        if (i8 == 5) {
            return f15557a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f15558e;
        if (bcVar == null) {
            synchronized (b.class) {
                try {
                    bcVar = f15558e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f15557a);
                        f15558e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

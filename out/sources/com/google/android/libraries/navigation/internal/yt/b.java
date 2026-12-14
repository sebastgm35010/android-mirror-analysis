package com.google.android.libraries.navigation.internal.yt;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f40899a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile dg f40900d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f40901b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f40902c;

    static {
        b bVar = new b();
        f40899a = bVar;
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
            return new dk(f40899a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"b", bc.aL, q.f40937a});
        }
        if (i8 == 3) {
            return new b();
        }
        if (i8 == 4) {
            return new a();
        }
        if (i8 == 5) {
            return f40899a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f40900d;
        if (bcVar == null) {
            synchronized (b.class) {
                try {
                    bcVar = f40900d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f40899a);
                        f40900d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

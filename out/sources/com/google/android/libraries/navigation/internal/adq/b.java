package com.google.android.libraries.navigation.internal.adq;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f15521a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile dg f15522d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f15523b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f15524c = "";

    static {
        b bVar = new b();
        f15521a = bVar;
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
            return new dk(f15521a, "\u0004\u0001\u0000\u0001\u0002\u0002\u0001\u0000\u0000\u0000\u0002ለ\u0001", new Object[]{"b", bc.aL});
        }
        if (i8 == 3) {
            return new b();
        }
        if (i8 == 4) {
            return new a();
        }
        if (i8 == 5) {
            return f15521a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f15522d;
        if (bcVar == null) {
            synchronized (b.class) {
                try {
                    bcVar = f15522d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f15521a);
                        f15522d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

package com.google.android.libraries.navigation.internal.acu;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f14739a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile dg f14740d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14741b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f14742c = "";

    static {
        b bVar = new b();
        f14739a = bVar;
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
            return new dk(f14739a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"b", bc.aL});
        }
        if (i8 == 3) {
            return new b();
        }
        if (i8 == 4) {
            return new a();
        }
        if (i8 == 5) {
            return f14739a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f14740d;
        if (bcVar == null) {
            synchronized (b.class) {
                try {
                    bcVar = f14740d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f14739a);
                        f14740d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

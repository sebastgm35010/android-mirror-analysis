package com.google.android.libraries.navigation.internal.abo;

import com.google.android.libraries.navigation.internal.abm.d;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f10811a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile dg f10812d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10813b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d f10814c;

    static {
        b bVar = new b();
        f10811a = bVar;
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
            return new dk(f10811a, "\u0004\u0001\u0000\u0001\u0003\u0003\u0001\u0000\u0000\u0000\u0003ဉ\u0000", new Object[]{"b", bc.aL});
        }
        if (i8 == 3) {
            return new b();
        }
        if (i8 == 4) {
            return new a();
        }
        if (i8 == 5) {
            return f10811a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f10812d;
        if (bcVar == null) {
            synchronized (b.class) {
                try {
                    bcVar = f10812d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10811a);
                        f10812d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

package com.google.android.libraries.navigation.internal.acv;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class m extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f14840a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile dg f14841d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14842b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f14843c;

    static {
        m mVar = new m();
        f14840a = mVar;
        bi.E(m.class, mVar);
    }

    private m() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f14840a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဇ\u0000", new Object[]{"b", bc.aL});
        }
        if (i8 == 3) {
            return new m();
        }
        if (i8 == 4) {
            return new l();
        }
        if (i8 == 5) {
            return f14840a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f14841d;
        if (bcVar == null) {
            synchronized (m.class) {
                try {
                    bcVar = f14841d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f14840a);
                        f14841d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

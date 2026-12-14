package com.google.android.libraries.navigation.internal.acn;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class ba extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ba f13224a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile dg f13225b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f13226c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.zx.g f13227d;

    static {
        ba baVar = new ba();
        f13224a = baVar;
        bi.E(ba.class, baVar);
    }

    private ba() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f13224a, "\u0001\u0001\u0000\u0001\u0003\u0003\u0001\u0000\u0000\u0000\u0003ဉ\u0002", new Object[]{com.umeng.analytics.pro.bc.aL, "d"});
        }
        if (i8 == 3) {
            return new ba();
        }
        if (i8 == 4) {
            return new az();
        }
        if (i8 == 5) {
            return f13224a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f13225b;
        if (bcVar == null) {
            synchronized (ba.class) {
                try {
                    bcVar = f13225b;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13224a);
                        f13225b = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

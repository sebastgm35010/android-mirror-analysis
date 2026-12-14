package com.google.android.libraries.navigation.internal.abi;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f10614a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile dg f10615f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10616b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f10617c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f10618d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public double f10619e;

    static {
        h hVar = new h();
        f10614a = hVar;
        bi.E(h.class, hVar);
    }

    private h() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f10614a, "\u0004\u0003\u0000\u0001\u0002\u0004\u0003\u0000\u0000\u0000\u0002ဇ\u0000\u0003ဇ\u0001\u0004က\u0002", new Object[]{"b", bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new h();
        }
        if (i8 == 4) {
            return new g();
        }
        if (i8 == 5) {
            return f10614a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f10615f;
        if (bcVar == null) {
            synchronized (h.class) {
                try {
                    bcVar = f10615f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10614a);
                        f10615f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

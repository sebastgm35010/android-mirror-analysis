package com.google.android.libraries.navigation.internal.abi;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class j extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f10620a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f10621e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10622b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10623c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10624d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f10625f;

    static {
        j jVar = new j();
        f10620a = jVar;
        bi.E(j.class, jVar);
    }

    private j() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f10620a, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002", new Object[]{"f", "b", k.f10626a, bc.aL, "d"});
        }
        if (i8 == 3) {
            return new j();
        }
        if (i8 == 4) {
            return new i();
        }
        if (i8 == 5) {
            return f10620a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f10621e;
        if (bcVar == null) {
            synchronized (j.class) {
                try {
                    bcVar = f10621e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10620a);
                        f10621e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

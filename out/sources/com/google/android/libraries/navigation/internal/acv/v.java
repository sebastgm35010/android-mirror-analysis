package com.google.android.libraries.navigation.internal.acv;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bj;
import com.google.android.libraries.navigation.internal.adh.bq;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class v extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final v f14867a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile dg f14868d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public bq f14869b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public bq f14870c;

    static {
        v vVar = new v();
        f14867a = vVar;
        bi.E(v.class, vVar);
    }

    private v() {
        bj bjVar = bj.f15127a;
        this.f14869b = bjVar;
        this.f14870c = bjVar;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f14867a, "\u0001\u0002\u0000\u0000\u0001\u0003\u0002\u0000\u0002\u0000\u0001ࠞ\u0003ࠞ", new Object[]{"b", t.f14857a, bc.aL, r.f14851a});
        }
        if (i8 == 3) {
            return new v();
        }
        if (i8 == 4) {
            return new q();
        }
        if (i8 == 5) {
            return f14867a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f14868d;
        if (bcVar == null) {
            synchronized (v.class) {
                try {
                    bcVar = f14868d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f14867a);
                        f14868d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

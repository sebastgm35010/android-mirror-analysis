package com.google.android.libraries.navigation.internal.zp;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bj;
import com.google.android.libraries.navigation.internal.adh.bq;
import com.google.android.libraries.navigation.internal.adh.br;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class ag extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final br f42536a = new ae();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ag f42537b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile dg f42538f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ad f42539c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public x f42540d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public bq f42541e = bj.f15127a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f42542g;

    static {
        ag agVar = new ag();
        f42537b = agVar;
        bi.E(ag.class, agVar);
    }

    private ag() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f42537b, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ࠬ", new Object[]{"g", bc.aL, "d", "e", a.f42513a});
        }
        if (i8 == 3) {
            return new ag();
        }
        if (i8 == 4) {
            return new af();
        }
        if (i8 == 5) {
            return f42537b;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f42538f;
        if (bcVar == null) {
            synchronized (ag.class) {
                try {
                    bcVar = f42538f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f42537b);
                        f42538f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

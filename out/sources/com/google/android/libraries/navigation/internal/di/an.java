package com.google.android.libraries.navigation.internal.di;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bj;
import com.google.android.libraries.navigation.internal.adh.bq;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class an extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final an f22623a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile dg f22624f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f22625b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f22626c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f22627d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public bq f22628e = bj.f15127a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f22629g;

    static {
        an anVar = new an();
        f22623a = anVar;
        bi.E(an.class, anVar);
    }

    private an() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f22623a, "\u0001\u0004\u0000\u0001\u0001\t\u0004\u0000\u0001\u0000\u0001ဂ\u0000\u0005ဇ\u0004\u0006\u0016\tဇ\u0005", new Object[]{"g", "b", bc.aL, "e", "d"});
        }
        if (i8 == 3) {
            return new an();
        }
        if (i8 == 4) {
            return new am();
        }
        if (i8 == 5) {
            return f22623a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f22624f;
        if (bcVar == null) {
            synchronized (an.class) {
                try {
                    bcVar = f22624f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f22623a);
                        f22624f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

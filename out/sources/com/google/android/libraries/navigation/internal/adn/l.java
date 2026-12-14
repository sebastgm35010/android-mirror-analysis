package com.google.android.libraries.navigation.internal.adn;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bj;
import com.google.android.libraries.navigation.internal.adh.bq;
import com.google.android.libraries.navigation.internal.adh.br;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class l extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final br f15425a = new j();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l f15426b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile dg f15427f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f15428c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public bq f15429d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f15430e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f15431g;

    static {
        l lVar = new l();
        f15426b = lVar;
        bi.E(l.class, lVar);
    }

    private l() {
        dj djVar = dj.f15216a;
        this.f15429d = bj.f15127a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f15426b, "\u0000\u0003\u0000\u0001\u0002\u0004\u0003\u0000\u0001\u0000\u0002\f\u0003,\u0004ဂ\u0000", new Object[]{"g", bc.aL, "d", "e"});
        }
        if (i8 == 3) {
            return new l();
        }
        if (i8 == 4) {
            return new k();
        }
        if (i8 == 5) {
            return f15426b;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f15427f;
        if (bcVar == null) {
            synchronized (l.class) {
                try {
                    bcVar = f15427f;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f15426b);
                        f15427f = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

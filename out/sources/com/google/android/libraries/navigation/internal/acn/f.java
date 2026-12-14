package com.google.android.libraries.navigation.internal.acn;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f13244a;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile dg f13245g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13246b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13247c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f13248d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f13249e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f13250f;

    static {
        f fVar = new f();
        f13244a = fVar;
        bi.E(f.class, fVar);
    }

    private f() {
        dj djVar = dj.f15216a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f13244a, "\u0001\u0004\u0000\u0001\u0001\u0005\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0003င\u0002\u0004င\u0003\u0005င\u0004", new Object[]{"b", com.umeng.analytics.pro.bc.aL, com.google.android.libraries.navigation.internal.add.a.f14943a, "d", "e", "f"});
        }
        if (i8 == 3) {
            return new f();
        }
        if (i8 == 4) {
            return new e();
        }
        if (i8 == 5) {
            return f13244a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f13245g;
        if (bcVar == null) {
            synchronized (f.class) {
                try {
                    bcVar = f13245g;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f13244a);
                        f13245g = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

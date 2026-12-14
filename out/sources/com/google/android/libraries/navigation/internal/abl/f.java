package com.google.android.libraries.navigation.internal.abl;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bj;
import com.google.android.libraries.navigation.internal.adh.bq;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dj;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f10714a;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static volatile dg f10715i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10716b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f10717c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f10718d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f10719e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f10720f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public bq f10721g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f10722h;

    static {
        f fVar = new f();
        f10714a = fVar;
        bi.E(f.class, fVar);
    }

    private f() {
        dj djVar = dj.f15216a;
        this.f10721g = bj.f15127a;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f10714a, "\u0004\u0006\u0000\u0001\u0001\t\u0006\u0000\u0001\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0005ဇ\u0002\u0006ဉ\u0003\u0007ࠞ\tဇ\u0005", new Object[]{"b", bc.aL, "d", "e", "f", "g", d.f10705a, bc.aM});
        }
        if (i8 == 3) {
            return new f();
        }
        if (i8 == 4) {
            return new a();
        }
        if (i8 == 5) {
            return f10714a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f10715i;
        if (bcVar == null) {
            synchronized (f.class) {
                try {
                    bcVar = f10715i;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10714a);
                        f10715i = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

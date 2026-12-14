package com.google.android.libraries.navigation.internal.abf;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bu;
import com.google.android.libraries.navigation.internal.adh.cs;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f10422a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final bu f10423d = new bu(c.f10418e, c.DECORATION_RELEVANCE_STATE_UNSPECIFIED);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile dg f10424e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10425b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public cs f10426c = cs.f15184a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f10427f;

    static {
        f fVar = new f();
        f10422a = fVar;
        bi.E(f.class, fVar);
    }

    private f() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f10422a, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0001\u0000\u0000\u0001င\u0000\u0002࠲", new Object[]{"f", "b", bc.aL, e.f10421a, b.f10413a});
        }
        if (i8 == 3) {
            return new f();
        }
        if (i8 == 4) {
            return new d();
        }
        if (i8 == 5) {
            return f10422a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f10424e;
        if (bcVar == null) {
            synchronized (f.class) {
                try {
                    bcVar = f10424e;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f10422a);
                        f10424e = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

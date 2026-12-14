package com.google.android.libraries.navigation.internal.zq;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class an extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final an f42659a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile dg f42660d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f42661b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f42662c;

    static {
        an anVar = new an();
        f42659a = anVar;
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
            return new dk(f42659a, "\u0001\u0011\u0001\u0000\u0001\u0011\u0011\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006<\u0000\u0007<\u0000\b<\u0000\t<\u0000\n<\u0000\u000b<\u0000\f<\u0000\r<\u0000\u000e<\u0000\u000f<\u0000\u0010<\u0000\u0011<\u0000", new Object[]{bc.aL, "b", k.class, ak.class, s.class, e.class, aa.class, ag.class, i.class, m.class, ai.class, g.class, q.class, w.class, u.class, ae.class, y.class, o.class, am.class});
        }
        if (i8 == 3) {
            return new an();
        }
        if (i8 == 4) {
            return new c();
        }
        if (i8 == 5) {
            return f42659a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f42660d;
        if (bcVar == null) {
            synchronized (an.class) {
                try {
                    bcVar = f42660d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f42659a);
                        f42660d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}

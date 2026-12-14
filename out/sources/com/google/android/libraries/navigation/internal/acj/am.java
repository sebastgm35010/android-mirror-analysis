package com.google.android.libraries.navigation.internal.acj;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cz;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adh.dk;
import com.umeng.analytics.pro.bc;

/* JADX INFO: loaded from: classes4.dex */
public final class am extends bi implements cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final am f12958a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile dg f12959d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12960b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f12961c;

    static {
        am amVar = new am();
        f12958a = amVar;
        bi.E(am.class, amVar);
    }

    private am() {
    }

    @Override // com.google.android.libraries.navigation.internal.adh.bi
    protected final Object a(int i7, Object obj) {
        int i8 = i7 - 1;
        if (i8 == 0) {
            return (byte) 1;
        }
        if (i8 == 2) {
            return new dk(f12958a, "\u0001\u0005\u0001\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000", new Object[]{bc.aL, "b", b.class, d.class, q.class, as.class, o.class});
        }
        if (i8 == 3) {
            return new am();
        }
        if (i8 == 4) {
            return new ak();
        }
        if (i8 == 5) {
            return f12958a;
        }
        if (i8 != 6) {
            return null;
        }
        dg bcVar = f12959d;
        if (bcVar == null) {
            synchronized (am.class) {
                try {
                    bcVar = f12959d;
                    if (bcVar == null) {
                        bcVar = new com.google.android.libraries.navigation.internal.adh.bc(f12958a);
                        f12959d = bcVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return bcVar;
    }
}
